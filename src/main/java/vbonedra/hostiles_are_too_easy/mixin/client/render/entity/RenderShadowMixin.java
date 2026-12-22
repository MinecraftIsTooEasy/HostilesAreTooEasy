//package vbonedra.hostiles_are_too_easy.mixin.client.render.entity;
//
//import net.minecraft.*;
//import org.spongepowered.asm.mixin.Mixin;
//import org.spongepowered.asm.mixin.Unique;
//import org.spongepowered.asm.mixin.injection.At;
//import org.spongepowered.asm.mixin.injection.Inject;
//import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;
//import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;
//import vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker;
//
//import javax.imageio.ImageIO;
//import java.awt.image.BufferedImage;
//
//import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.hasCelestialType;
//import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.cacheResourceLocation;
//
//@Mixin(RenderShadow.class)
//public abstract class RenderShadowMixin {
//    @Unique private static final ResourceLocation GLOOM_RL = new ResourceLocation("textures/blocks/wool_colored_magenta.png");
//    @Unique private static final ResourceLocation SPECTRAL_RL = new ResourceLocation("textures/blocks/wool_colored_yellow.png");
//
//    @Inject(method = "getEntityTexture(Lnet/minecraft/Entity;)Lnet/minecraft/ResourceLocation;", at = @At("RETURN"), cancellable = true)
//    private void getEntityTexture(Entity par1Entity, CallbackInfoReturnable<ResourceLocation> cir) {
//        if (par1Entity.worldObj == null) return;
//        if (!(par1Entity instanceof EntityShadow shadow)) return;
//
//        int celestialType = CelestialTracker.getCelestialType(shadow);
//        if (!CelestialData.hasAnyCelestialTypeSet(celestialType)) return;
//
//        boolean isGloom = hasCelestialType(celestialType, CelestialData.GroupShadow.GLOOM.bit());
//        boolean isSpectral = hasCelestialType(celestialType, CelestialData.GroupShadow.SPECTRAL.bit());
//        if (!isGloom && !isSpectral) return;
//
//        String templateTexture = cir.getReturnValue().getResourcePath();
//
//        StringBuilder sb = new StringBuilder(templateTexture);
//        if (isGloom) sb.append("_").append(GLOOM_RL.getResourcePath());
//        if (isSpectral) sb.append("_").append(SPECTRAL_RL.getResourcePath());
//        String cacheKeyFinal = sb.toString();
//
//        if (cacheResourceLocation.containsKey(cacheKeyFinal)) {
//            cir.setReturnValue(cacheResourceLocation.get(cacheKeyFinal));
//            return;
//        }
//
//        Minecraft mc = Minecraft.getMinecraft();
//        ResourceLocation dynamicResource = TexturePacker.createCustomTexture(
//                templateTexture,
//                cacheKeyFinal,
//                (baseImg) -> {
//                    BufferedImage customTextureImage = baseImg;
//
//                    if (isGloom) {
//                        BufferedImage mask = ImageIO.read(mc.getResourceManager().getResource(GLOOM_RL).getInputStream());
//                        customTextureImage = TexturePacker.maskTemplateWithPixelSourceByBrightness(
//                                mask, customTextureImage,
//                                1.0F, 15.0F,
//                                -1, false
//                        );
//                    }
//
//                    if (isSpectral) {
//                        BufferedImage mask = ImageIO.read(mc.getResourceManager().getResource(SPECTRAL_RL).getInputStream());
//                        customTextureImage = TexturePacker.maskTemplateWithPixelSourceByBrightness(
//                                mask, customTextureImage,
//                                1.0F, 7.0F,
//                                -1, false
//                        );
//                    }
//
//                    return customTextureImage;
//                }
//        );
//
//        if (dynamicResource != null) {
//            cir.setReturnValue(dynamicResource);
//        }
//    }
//}