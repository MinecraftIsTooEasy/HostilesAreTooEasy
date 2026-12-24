//package  vbonedra.hostiles_are_too_easy.mixin.client.render.entity;
//
//import net.minecraft.*;
//import org.spongepowered.asm.mixin.Mixin;
//import org.spongepowered.asm.mixin.injection.At;
//import org.spongepowered.asm.mixin.injection.Inject;
//import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
//import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;
//import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;
//import vbonedra.hostiles_are_too_easy.util.visual_util.TextureCreator;
//
//import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.hasCelestialType;
//import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.cacheResourceLocation;
//
//@Mixin(RenderSquid.class)
//public abstract class RenderSquidMixin {
//
//    @Inject(method = "getEntityTexture(Lnet/minecraft/Entity;)Lnet/minecraft/ResourceLocation;", at = @At("RETURN"), cancellable = true)
//    private void getEntityTexture(Entity par1Entity, CallbackInfoReturnable<ResourceLocation> cir) {
//        if (!(par1Entity instanceof EntitySquid squid)) {
//            return;
//        }
//
//        if (squid.worldObj == null) {
//            return;
//        }
//
//        int entityId = squid.entityId;
//
//        if (!CelestialTracker.clientCelestialTypeMap.containsKey(entityId)) {
//            return;
//        }
//
//        Integer typeObject = CelestialTracker.clientCelestialTypeMap.get(entityId);
//        if (typeObject == null) {
//            return;
//        }
//
//        int celestialType = CelestialTracker.getCelestialType(squid);
//
//        if (hasCelestialType(celestialType, CelestialData.GroupShadow.GLOOM.bit())) {
//            String templateTexture = cir.getReturnValue().getResourcePath();
//
//            String cacheKeyFinal = new StringBuilder("squid_")
//                    .append(templateTexture)
//                    .toString();
//
//            if (cacheResourceLocation.containsKey(cacheKeyFinal)) {
//                cir.setReturnValue(cacheResourceLocation.get(cacheKeyFinal));
//                return;
//            }
//
//            ResourceLocation finalBlendedTexture = TextureCreator.oneBlackTransparentPixelResourceLocation;
//            cacheResourceLocation.put(cacheKeyFinal, finalBlendedTexture);
//            cir.setReturnValue(finalBlendedTexture);
//        }
//    }
//}
