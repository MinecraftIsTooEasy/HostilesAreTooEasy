package  vbonedra.hostiles_are_too_easy.mixin.client.render.entity;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.GroupShadow;
import vbonedra.hostiles_are_too_easy.util.visual_util.TextureBaker;

import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker.*;

@Mixin(RenderShadow.class)
public abstract class RenderShadowMixin extends Render {

    @Inject(method = "getEntityTexture(Lnet/minecraft/Entity;)Lnet/minecraft/ResourceLocation;", at = @At("RETURN"), cancellable = true)
    private void getEntityTexture(Entity par1Entity, CallbackInfoReturnable<ResourceLocation> cir) {
        if (par1Entity.worldObj == null) return;

        cir.setReturnValue(TextureBaker.bake(
                this,
                cir.getReturnValue(),
                getCelestialType(par1Entity), getCelestialSubtype(par1Entity),
                GroupShadow.LAYERS
        ));
    }

}
