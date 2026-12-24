package vbonedra.hostiles_are_too_easy.mixin.main;

import net.minecraft.Entity;
import net.minecraft.EntityHorse;
import net.minecraft.EntityLiving;
import net.minecraft.EntityOcelot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;

@Mixin({EntityLiving.class, EntityHorse.class, EntityOcelot.class})
public abstract class EntityMixinNames {

    @Inject(method = "getEntityName()Ljava/lang/String;", at = @At("RETURN"), cancellable = true)
    private void getEntityName(CallbackInfoReturnable<String> cir) {
        Entity entity = (Entity) (Object) this;
        String prefixed_name = CelestialData.getNameWithCelestialPrefix(entity, cir.getReturnValue());
        cir.setReturnValue(prefixed_name);
    }

}