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
//@Mixin(RenderSilverfish.class)
//public abstract class RenderSilverfishMixin {
//
//    @Inject(method = "getSilverfishTextures(Lnet/minecraft/EntitySilverfish;)Lnet/minecraft/ResourceLocation;", at = @At("RETURN"), cancellable = true)
//    private void getSilverfishTextures(EntitySilverfish par1EntitySilverfish, CallbackInfoReturnable<ResourceLocation> cir) throws IOException {
//        if (par1EntitySilverfish.worldObj == null) return;
//
//        int celestialType = CelestialTracker.getCelestialType(par1EntitySilverfish);
//        int celestialSubtype = CelestialTracker.getCelestialSubtype(par1EntitySilverfish);
//
//        if (hasCelestialType(celestialType, CelestialData.GroupSilverfish.BLOCKFISH.bit())) {
//            int metadata = 0;
//            int biomeTint = -1;
//            Block block = Block.blocksList[celestialSubtype];
//
//            String templateTexture = cir.getReturnValue().getResourcePath();
//
//            String cacheKeyFinal = new StringBuilder()
//                    .append(celestialSubtype)
//                    .append("_")
//                    .append(metadata)
//                    .append("_")
//                    .append(biomeTint)
//                    .append("_")
//                    .append(templateTexture)
//                    .toString();
//
//            if (cacheResourceLocation.containsKey(cacheKeyFinal)) {
//                cir.setReturnValue(cacheResourceLocation.get(cacheKeyFinal));
//                return;
//            }
//
//            Minecraft mc = Minecraft.getMinecraft();
//            ResourceLocation dynamicResource = TexturePacker.createCustomTexture(
//                    templateTexture,
//                    cacheKeyFinal,
//                    (baseImg) -> {
//                        String blockTexPath = getBlockTexturePath(block, metadata, "GroupSilverfish.BLOCKFISH");
//                        BufferedImage maskImg = ImageIO.read(mc.getResourceManager().getResource(new ResourceLocation(blockTexPath)).getInputStream());
//                        return TexturePacker.maskTemplateWithPixelSource(
//                                maskImg,
//                                baseImg,
//                                1.0F,
//                                0.0f,
//                                biomeTint
//                        );
//                    }
//            );
//
//            if (dynamicResource != null) {
//                cir.setReturnValue(dynamicResource);
//            }
//        }
//    }
//}
