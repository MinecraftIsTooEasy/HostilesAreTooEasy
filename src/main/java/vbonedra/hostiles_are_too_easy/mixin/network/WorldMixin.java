package vbonedra.hostiles_are_too_easy.mixin.network;

import net.minecraft.Entity;
import net.minecraft.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;

@Mixin(World.class)
public abstract class WorldMixin {
    @Inject(method = "removeEntity(Lnet/minecraft/Entity;)V", at = @At("HEAD"))
    private void removeEntity_ClearCelestialCached(Entity par1Entity, CallbackInfo ci) {
        if (par1Entity != null && par1Entity.worldObj != null && par1Entity.worldObj.isRemote) {
            // TODO: add config toggle
//            CelestialTracker.remove(par1Entity.entityId);
        }
    }
}