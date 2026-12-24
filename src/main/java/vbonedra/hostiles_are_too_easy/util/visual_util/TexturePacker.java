package vbonedra.hostiles_are_too_easy.util.visual_util;

import net.minecraft.*;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

import static vbonedra.hostiles_are_too_easy.HostilesAreTooEasyMod.HATE_LOGGER;

/**
 * Rules:
 * - maskTWS functions should not have aliases with modified arguments, they must take BufferedImage and give BufferedImage, not ResourceLocation
 * - single pixel related functions must be in Pixel class
 * - images pulled from cache must be copied using createImage()
 */
public class TexturePacker {
    public static final Map<String, ResourceLocation> cacheResourceLocation = new HashMap<>();
    public static final Map<String, BufferedImage> cacheBufferedImage = new HashMap<>();
    public static final Map<ResourceLocation, ResourceLocation> customGlowingTextures = new HashMap<>(); // for custom glow, overrides vanilla glow
    public static final Map<ResourceLocation, ResourceLocation> vanillaGlowingTextures = new HashMap<>(); // for preserving vanilla glow

    public static final int NO_BIOME_TINT = -1;
    public static final ThreadLocal<Integer> BIOME_TINT = ThreadLocal.withInitial(() -> NO_BIOME_TINT); // used in rare cases, e.g. creeper block mimicking

    public static class Pixel {
        public static int alpha(int pixel) {
            return pixel >>> 24;
        }

        public static double brightness(int pixel) {
            return 0.2126 * ((pixel >> 16) & 0xFF) + 0.7152 * ((pixel >> 8) & 0xFF) + 0.0722 * (pixel & 0xFF);
        }

        public static int applyBiomeTint(int pixel) {
            int tint = BIOME_TINT.get();
            if (tint == NO_BIOME_TINT) return pixel;
            int r = (int) (((pixel >> 16) & 0xFF) * ((tint >> 16) & 0xFF) / 255.0F);
            int g = (int) (((pixel >> 8) & 0xFF) * ((tint >> 8) & 0xFF) / 255.0F);
            int b = (int) ((pixel & 0xFF) * (tint & 0xFF) / 255.0F);
            return (pixel & 0xFF000000) | (r << 16) | (g << 8) | b;
        }

        public static int mixChannel(int first, int second, int shift, float firstFactor, float secondFactor) {
            float sum = firstFactor + secondFactor;
            if (sum <= 0.0F) sum = 1.0F;
            int value = (int) ((
                    ((first >> shift) & 0xFF) * firstFactor +
                            ((second >> shift) & 0xFF) * secondFactor
            ) / sum);
            return Math.min(255, Math.max(0, value)) << shift;
        }

        public static int mixAll(int first, int second, float firstFactor, float secondFactor, int alpha) {
            return (alpha << 24)
                    | mixChannel(first, second, 16, firstFactor, secondFactor)
                    | mixChannel(first, second, 8, firstFactor, secondFactor)
                    | mixChannel(first, second, 0, firstFactor, secondFactor);
        }
    }

    @FunctionalInterface
    public interface PixelOperator {
        int apply(int x, int y, int pixel);
    }

    public static BufferedImage readImage(ResourceLocation resourceLocation) throws IOException {
        String key = resourceLocation.toString();
        BufferedImage bufferedImage = cacheBufferedImage.get(key);
        if (bufferedImage == null) {
            try (InputStream stream = Minecraft.getMinecraft().getResourceManager().getResource(resourceLocation).getInputStream()) {
                bufferedImage = ImageIO.read(stream);
            }
            cacheBufferedImage.put(key, bufferedImage);
        }
        return bufferedImage;
    }

    public static int[] getPixels(BufferedImage bufferedImage) {
        int width = bufferedImage.getWidth();
        return bufferedImage.getRGB(0, 0, width, bufferedImage.getHeight(), null, 0, width);
    }

    public static BufferedImage createImage(int[] pixels, int width, int height) {
        BufferedImage bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        bufferedImage.setRGB(0, 0, width, height, pixels, 0, width);
        return bufferedImage;
    }

    public static BufferedImage mapOpaquePixels(BufferedImage bufferedImage, PixelOperator operator) {
        int width = bufferedImage.getWidth();
        int[] pixels = getPixels(bufferedImage);
        for (int i = 0; i < pixels.length; i++) {
            pixels[i] = Pixel.alpha(pixels[i]) == 0 ? 0 : operator.apply(i % width, i / width, pixels[i]);
        }
        return createImage(pixels, width, bufferedImage.getHeight());
    }

    public static int[] getOpaquePixels(BufferedImage bufferedImage) {
        int[] palette = Arrays.stream(getPixels(bufferedImage)).filter(pixel -> Pixel.alpha(pixel) != 0).toArray();
        return palette.length > 0 ? palette : new int[]{0xFFFFFFFF};
    }

    /**
     * Returns templateImg with no pixels at position when ones appear in sourceImg.
     * Use case: cut glowing texture from custom texture to prevent z-fighting.
     */
    public static BufferedImage maskTWS_CutSourceInTemplate(BufferedImage sourceImg, BufferedImage templateImg) {
        int width = templateImg.getWidth();
        int[] pixels = getPixels(templateImg);
        for (int i = 0; i < pixels.length; i++) {
            int x = i % width, y = i / width;
            if (x < sourceImg.getWidth() && y < sourceImg.getHeight() && Pixel.alpha(sourceImg.getRGB(x, y)) != 0)
                pixels[i] = 0;
        }
        return createImage(pixels, width, templateImg.getHeight());
    }


    /**
     * Returns templateImg with pixels blended with ones that appear in sourceImg.
     * Use case: Wither Skeleton source + Longdead Guardian template = Withered Longdead Guardian template blended in source colors.
     * TODO: many edge-cases unsupported, right now works wel only with textures of same type, like ones in "Use case"
     */
    public static BufferedImage maskTWS_Blend(BufferedImage sourceImg, BufferedImage templateImg, float sourceFactor, float templatePixel) {
        int width = templateImg.getWidth();
        int[] pixels = getPixels(templateImg);
        for (int i = 0; i < pixels.length; i++) {
            int x = i % width;
            int y = i / width;
            int sourcePixel = x < sourceImg.getWidth() && y < sourceImg.getHeight() ? sourceImg.getRGB(x, y) : 0;
            pixels[i] = Pixel.mixAll(pixels[i], sourcePixel, templatePixel, sourceFactor, Pixel.alpha(sourcePixel));
        }
        return createImage(pixels, width, templateImg.getHeight());
    }

    /**
     * Blends templateImg pixels with corresponding by relative brightness pixels from sourceImg.
     * Use case: Zombie template + Phase Spider source = Phase Zombie template with source colors.
     */
    public static BufferedImage maskTWS_BlendByBrightness(
            BufferedImage sourceImg, BufferedImage templateImg,
            float sourceFactor, float templateFactor, boolean reverseBrightness) {
        try {
            int[] sourcePixelsByBrightness = Arrays.stream(getOpaquePixels(sourceImg))  // get int[], int[] -> IntStream
                    .map(Pixel::applyBiomeTint)                                         // apply BIOME_TINT, for cases when source is biome-tinted block
                    .boxed()                                                            // int[] -> Stream<Integer>
                    .sorted(Comparator.comparingDouble(Pixel::brightness))              // sort by brightness
                    .mapToInt(Integer::intValue)                                        // Stream<Integer> -> IntStream
                    .toArray();                                                         // IntStream -> int[]
            double[] templatePixelsByBrightness = Arrays.stream(getPixels(templateImg)) // get int[], int[] -> IntStream
                    .filter(pixel -> Pixel.alpha(pixel) != 0)                       // leave only opaque
                    .mapToDouble(Pixel::brightness)                                     // IntStream -> DoubleStream, apply brightness to all
                    .sorted()                                                           // sort
                    .toArray();                                                         // DoubleStream -> double[]

            return mapOpaquePixels(templateImg, (x, y, pixel) -> {                                               // for all opaque template pixels
                double rel_brightness = (double) Arrays.binarySearch(templatePixelsByBrightness, Pixel.brightness(pixel))   // find corresponding brightness-index
                        / Math.max(1, templatePixelsByBrightness.length - 1);                                               // calculate abstract brightness position
                if (reverseBrightness)
                    rel_brightness = 1.0 - rel_brightness;                                               // reverse rel_brightness if required
                int sourcePixel = sourcePixelsByBrightness[(int) (rel_brightness * (sourcePixelsByBrightness.length - 1))]; // get source pixel corresponding to rel_brightness
                return Pixel.mixAll(sourcePixel, pixel, sourceFactor, templateFactor, Pixel.alpha(pixel));                  // mix source and template pixels
            });
        } catch (Exception e) {
            HATE_LOGGER.error("maskTWS_ColorByBrightness failed masking", e);
            return templateImg;
        }
    }

    /**
     * Returns sourceImg repeated infinitely blended over templateImg.
     * Use case: Silverfish + Iron Ore = Iron Ore Blockfish, aka Iron Ore pattern-colored Silverfish
     */
    public static BufferedImage maskTWS_RepeatedPasting(
            BufferedImage sourceImg, BufferedImage templateImg,
            float sourceFactor, float templateFactor) {
        try {
            return mapOpaquePixels(templateImg, (x, y, pixel) -> {
                int sourcePixel = sourceImg.getRGB(x % sourceImg.getWidth(), y % sourceImg.getHeight());
                if (Pixel.alpha(sourcePixel) == 0) return pixel;
                return Pixel.mixAll(Pixel.applyBiomeTint(sourcePixel), pixel, sourceFactor, templateFactor, Pixel.alpha(pixel));
            });
        } catch (Exception e) {
            HATE_LOGGER.error("maskTWS_RepeatedPasting failed masking", e);
            return templateImg;
        }
    }

    /**
     * Returns templateImg with randomly placed and blended pixels from sourceImg.
     * Use case: Zombie + Fermented Spider Eye = Plague Zombie
     */
    public static BufferedImage maskTWS_RandomDots(
            BufferedImage sourceImg, BufferedImage templateImg,
            float sourceFactor, float templateFactor, byte patternId, float amountFactor) {
        try {
            int[] palette = getOpaquePixels(sourceImg);
            Random random = new Random(patternId);
            return mapOpaquePixels(templateImg, (x, y, pixel) -> {
                if (random.nextFloat() >= amountFactor) return pixel;
                return Pixel.mixAll(palette[random.nextInt(palette.length)], pixel, sourceFactor, templateFactor, Pixel.alpha(pixel));
            });
        } catch (Exception e) {
            HATE_LOGGER.error("maskTemplateWithPixelSourceRandomDots failed masking", e);
            return templateImg;
        }
    }

    // TODO: modded blocks might save block textures differently, maybe its better to change how it gets texture path
    // takes block and its metadata to generate its block path
    public static String getBlockTexturePath(Block block, int metadata, String nameForError) {
        if (block == null) return "textures/blocks/dirt.png";
        try {
            Icon blockIcon = block.getIcon(1, metadata);
            if (blockIcon != null && blockIcon.getIconName() != null) {
                String name = blockIcon.getIconName();
                int colon = name.indexOf(':');
                return name.substring(0, colon + 1) + "textures/blocks/" + name.substring(colon + 1) + ".png";
            }
        } catch (Exception e) {
            HATE_LOGGER.error("{} has hard time getting blockIcon / texture path", nameForError, e);
        }
        return "textures/blocks/dirt.png";
    }

    public static void saveToCache(BufferedImage bufferedImage, String cacheKey) {
        DynamicTexture dynamicTexture = new DynamicTexture(bufferedImage);
        ResourceLocation dynamicLocation = Minecraft.getMinecraft().getTextureManager().getDynamicTextureLocation(cacheKey, dynamicTexture);
        cacheResourceLocation.put(cacheKey, dynamicLocation);
    }

}