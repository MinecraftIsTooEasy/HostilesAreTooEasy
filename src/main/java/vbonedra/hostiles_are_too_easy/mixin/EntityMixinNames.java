package vbonedra.hostiles_are_too_easy.mixin;

import net.minecraft.Entity;
import net.minecraft.EntityHorse;
import net.minecraft.EntityLiving;
import net.minecraft.EntityOcelot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;

@Mixin({Entity.class, EntityLiving.class, EntityHorse.class, EntityOcelot.class})
public abstract class EntityMixinNames {

    @Inject(method = "getEntityName()Ljava/lang/String;", at = @At("RETURN"), cancellable = true)
    private void getEntityName_Prefix(CallbackInfoReturnable<String> cir) {
        cir.setReturnValue(CelestialData.getNameWithPrefix((Entity) (Object) this, cir.getReturnValue()));
    }

}