//package  vbonedra.hostiles_are_too_easy.mixin.client.render.entity;
//
//import net.minecraft.*;
//import org.spongepowered.asm.mixin.Mixin;
//import org.spongepowered.asm.mixin.injection.At;
//import org.spongepowered.asm.mixin.injection.Inject;
//import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;
//import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;
//import vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker;
//
//import javax.imageio.ImageIO;
//import java.awt.image.BufferedImage;
//import java.io.IOException;
//
//import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.getBlockTexturePath;
//import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.hasCelestialType;
//import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.cacheResourceLocation;
//
//@Mixin(RenderIronGolem.class)
//public abstract class RenderIronGolemMixin {
//
//    @Inject(method = "getIronGolemTextures(Lnet/minecraft/EntityIronGolem;)Lnet/minecraft/ResourceLocation;", at = @At("RETURN"), cancellable = true)
//    private void getCustomMetalGolemTextures(EntityIronGolem par1EntityIronGolem, CallbackInfoReturnable<ResourceLocation> cir) {
//        if (par1EntityIronGolem.worldObj == null) return;
//
//        int celestialType = CelestialTracker.getCelestialType(par1EntityIronGolem);
//        if (!CelestialData.hasAnyCelestialTypeSet(celestialType)) return;
//        int celestialSubtype = CelestialTracker.getCelestialSubtype(par1EntityIronGolem);
//        if (!CelestialData.hasAnyCelestialSubtypeSet(celestialSubtype)) return;
//
//        boolean isMetal = hasCelestialType(celestialType, CelestialData.GroupIronGolem.BLOCK.bit());
//
//        if (isMetal) {
//            if (celestialSubtype <= 0 || celestialSubtype >= Block.blocksList.length) return;
//            Block block = Block.blocksList[celestialSubtype];
//            if (block == null) return;
//
//            String templateTexture = cir.getReturnValue().getResourcePath();
//
//            String cacheKeyFinal = celestialSubtype
//                    + "_" + templateTexture;
//
//            if (cacheResourceLocation.containsKey(cacheKeyFinal)) {
//                cir.setReturnValue(cacheResourceLocation.get(cacheKeyFinal));
//                return;
//            }
//
//            Minecraft mc = Minecraft.getMinecraft();
//            ResourceLocation dynamicResource;
//            try {
//                dynamicResource = TexturePacker.createCustomTexture(
//                        templateTexture,
//                        cacheKeyFinal,
//                        (baseImg) -> {
//                            String blockTexPath = getBlockTexturePath(block, 0, "GroupIronGolem.METAL_GOLEM");
//                            try {
//                                BufferedImage maskImg = ImageIO.read(
//                                        mc.getResourceManager()
//                                                .getResource(new ResourceLocation(blockTexPath))
//                                                .getInputStream());
//                                BufferedImage patterns = TexturePacker.maskTemplateWithPixelSourceByBrightness(
//                                        maskImg,
//                                        baseImg,
//                                        1,
//                                        0,
//                                        -1,
//                                        true
//                                );
//                                return TexturePacker.maskTemplateWithPixelSource(
//                                        maskImg,
//                                        patterns,
//                                        1,
//                                        1,
//                                        -1
//                                );
//                            } catch (IOException e) {
//                                return baseImg;
//                            }
//                        }
//                );
//            } catch (Exception e) {
//                return;
//            }
//
//            if (dynamicResource != null) {
//                cir.setReturnValue(dynamicResource);
//            }
//        }
//    }
//}