package vbonedra.hostiles_are_too_easy.util.visual_util;

import net.minecraft.Render;
import net.minecraft.ResourceLocation;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup.Celestial;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;

import static vbonedra.hostiles_are_too_easy.HostilesAreTooEasyMod.HATE_LOGGER;
import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.hasCelestialType;
import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.*;

public final class TextureBaker {

    @FunctionalInterface
    public interface MainStep {
        BufferedImage apply(BufferedImage input, int subtype) throws IOException;
    }

    @FunctionalInterface
    public interface GlowStep {
        BufferedImage create(int subtype) throws IOException;
    }

    /**
     * Main or Glow may be null. id must be unique within a list, since it represents the step
     */
    public record Layer(Celestial celestial, String id, MainStep main, GlowStep glow, boolean subtypeDependant) {
    }

    /**
     * Bakes custom texture and custom glowing texture in order of listing.
     */
    public static ResourceLocation bake(Render render, ResourceLocation original_texture, int celestialType, int celestialSubtype, List<Layer> layersAll) {
        List<Layer> layersActive = layersAll.stream().filter(layer -> hasCelestialType(celestialType, layer.celestial().bit())).toList();
        if (layersActive.isEmpty()) return original_texture;

        // key construction later on must match this one
        StringBuilder tempKey = new StringBuilder(original_texture.toString());
        StringBuilder tempKeyGlow = new StringBuilder(tempKey.toString()).append("_glow");
        for (Layer layer : layersActive) {
            tempKey.append('_').append(layer.id());
            tempKeyGlow.append('_').append(layer.celestial().bit());
            if (layer.subtypeDependant) {
                tempKey.append('-').append(celestialSubtype);
                tempKeyGlow.append('_').append(celestialSubtype);
            }
        }
        String finalKey = tempKey.toString();
        String finalKeyGlow = tempKeyGlow.toString();

        ResourceLocation cached = cacheResourceLocation.get(finalKey);
        if (cached != null) return cached;

        try {
            BIOME_TINT.set(NO_BIOME_TINT); // TODO: unsupported BIOME_TINT at the moment
            BufferedImage main = readImage(original_texture);
            BufferedImage glow = null;
            String mainKey = original_texture.toString();
            String glowKey = mainKey + "_glow";

            for (Layer layer : layersActive) {
                String step = "_" + layer.id();
                if (layer.subtypeDependant) step += '_' + celestialSubtype;

                if (layer.main() != null) {
                    mainKey += step;
                    BufferedImage next = cacheBufferedImage.get(mainKey);
                    if (next == null) {
                        next = layer.main().apply(main, celestialSubtype);
                        cacheBufferedImage.put(mainKey, next);
                    }
                    main = next;
                }

                if (layer.glow() != null) {
                    glowKey += step;
                    BufferedImage next = cacheBufferedImage.get(glowKey);
                    if (next == null) {
                        next = overlay(glow, layer.glow().create(celestialSubtype), 1, 1, main.getWidth(), main.getHeight());
                        cacheBufferedImage.put(glowKey, next);
                    }
                    glow = next;
                }
            }

            // cut the combined glow out of a copy, for the sake of caching
            BufferedImage result = overlay(null, main, 0, 1, main.getWidth(), main.getHeight());
            if (glow != null) result = maskTWS_CutSourceInTemplate(glow, result);

            saveToCache(result, finalKey);
            if (glow != null) {
                saveToCache(glow, finalKeyGlow);
                customGlowingTextures.put(cacheResourceLocation.get(finalKey), cacheResourceLocation.get(finalKeyGlow));
            }

            ResourceLocation custom_texture = cacheResourceLocation.get(finalKey);

            if (!TexturePacker.vanillaGlowingTextures.containsKey(custom_texture)) {
                TexturePacker.vanillaGlowingTextures.put(custom_texture, render.getGlowingTextureCounterpart(original_texture));
            }

            return custom_texture;

        } catch (Exception e) {
            HATE_LOGGER.error("Error when trying to bake {} (switched to vanilla texture, please report this bug): {}", finalKey, e);
            cacheResourceLocation.put(finalKey, original_texture);
            return original_texture;
        }
    }

    /**
     * Combines two images using weighted pixel blending.
     * Top is blended over bottom using the specified factors.
     */
    private static BufferedImage overlay(BufferedImage bottom, BufferedImage top, float bottomFactor, float topFactor, int width, int height) {
        int[] bottomPixels = bottom != null ? getPixels(bottom) : null;
        int[] topPixels = getPixels(top);

        int[] resultPixels = new int[width * height];

        for (int i = 0; i < resultPixels.length; i++) {

            int bottomPixel = bottomPixels != null ? bottomPixels[i] : 0;
            int topPixel = topPixels[i];

            resultPixels[i] = Pixel.mixAll(bottomPixel, topPixel, bottomFactor, topFactor, Pixel.alpha(topPixel));
        }

        return createImage(resultPixels, width, height);
    }
}
