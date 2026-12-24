package vbonedra.hostiles_are_too_easy.mixin.client.render.entity;

import net.minecraft.EntitySkeleton;
import net.minecraft.Render;
import net.minecraft.RenderSkeleton;
import net.minecraft.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.GroupSkeleton;
import vbonedra.hostiles_are_too_easy.util.visual_util.TextureBaker;

import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker.getCelestialSubtype;
import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker.getCelestialType;

@Mixin(RenderSkeleton.class)
public abstract class RenderSkeletonMixin extends Render {

    @Inject(method = "func_110860_a(Lnet/minecraft/EntitySkeleton;)Lnet/minecraft/ResourceLocation;", at = @At("RETURN"), cancellable = true)
    private void getEntityTexture(EntitySkeleton par1EntitySkeleton, CallbackInfoReturnable<ResourceLocation> cir) {
        if (par1EntitySkeleton.worldObj == null) return;

        cir.setReturnValue(TextureBaker.bake(
                this,
                cir.getReturnValue(),
                getCelestialType(par1EntitySkeleton), getCelestialSubtype(par1EntitySkeleton),
                GroupSkeleton.LAYERS
        ));
    }

}