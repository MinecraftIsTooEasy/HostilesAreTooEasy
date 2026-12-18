package vbonedra.hostiles_are_too_easy.mixin;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;

@Mixin({Entity.class, EntityLiving.class, EntityHorse.class, EntityOcelot.class})
public abstract class EntityMixinNames {

    @Inject(method = "getEntityName()Ljava/lang/String;", at = @At("RETURN"), cancellable = true)
    private void getEntityName(CallbackInfoReturnable<String> cir) {
        String prefixed_name = CelestialData.getNameWithPrefix((Entity) (Object) this, cir.getReturnValue());
        cir.setReturnValue(prefixed_name);
    }


//    @Inject(method = "getEntityName()Ljava/lang/String;", at = @At("RETURN"), cancellable = true)
//    private void getEntityName(CallbackInfoReturnable<String> cir) {
//        Object entity = this;
//
//        if (!(entity instanceof ICelestialType)) {
//            return;
//        }
//
//        int celestialType = ((ICelestialType) entity).HATE$getCelestialType();
//        String name = cir.getReturnValue();
//
//        if (entity instanceof EntityIronGolem) {
//            if (Block.blocksList[celestialType] != null) {
//                cir.setReturnValue(Block.blocksList[celestialType].getLocalizedName() + " " + name);
//            }
//        }
//        if (entity instanceof EntitySilverfish) {
//            if (Block.blocksList[celestialType] != null) {
//                cir.setReturnValue(Block.blocksList[celestialType].getLocalizedName() + " " + name);
//            }
//        }
//
//        if (celestialType <= 0) {
//            return;
//        }
//
//        // TODO: write CelestialData.getPrefixedName(...)
////        cir.setReturnValue(getPrefix(entity, celestialType) + name);
//
//    }

}