package vbonedra.hostiles_are_too_easy.mixin.main.entity.skeleton.withered;

import net.minecraft.EntityArrow;
import net.minecraft.EntitySkeleton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.GroupSkeleton;

import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.hasCelestialType;

@Mixin(EntityArrow.class)
public abstract class EntityArrowMixinFireArrow {

    @Inject(method = "setThrowableHeading", at = @At("RETURN"))
    private void setThrowableHeading(CallbackInfo ci) {
        EntityArrow arrow = (EntityArrow) (Object) this;
        if (arrow.shootingEntity instanceof EntitySkeleton entitySkeleton) {
            if (hasCelestialType(((ICelestialType) entitySkeleton).HATE$getCelestialType(), GroupSkeleton.WITHERED.bit())) {
                arrow.setFire(100);
            }
        }
    }
}