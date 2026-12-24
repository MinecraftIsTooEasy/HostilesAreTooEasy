package vbonedra.hostiles_are_too_easy.mixin.client.render.entity;

import net.minecraft.EntityZombie;
import net.minecraft.Render;
import net.minecraft.RenderZombie;
import net.minecraft.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.GroupZombie;
import vbonedra.hostiles_are_too_easy.util.visual_util.TextureBaker;

import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker.getCelestialSubtype;
import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker.getCelestialType;

@Mixin(RenderZombie.class)
public abstract class RenderZombieMixin extends Render {

    @Inject(method = "func_110863_a(Lnet/minecraft/EntityZombie;)Lnet/minecraft/ResourceLocation;", at = @At("RETURN"), cancellable = true)
    private void getEntityTexture(EntityZombie par1EntityZombie, CallbackInfoReturnable<ResourceLocation> cir) {
        if (par1EntityZombie.worldObj == null) return;

        cir.setReturnValue(TextureBaker.bake(
                this,
                cir.getReturnValue(),
                getCelestialType(par1EntityZombie), getCelestialSubtype(par1EntityZombie),
                GroupZombie.LAYERS
        ));
    }

}