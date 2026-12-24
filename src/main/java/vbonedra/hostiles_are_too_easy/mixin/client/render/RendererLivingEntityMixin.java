package vbonedra.hostiles_are_too_easy.mixin.client.render;

import net.minecraft.*;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.GroupShadow;

@Mixin(RendererLivingEntity.class)
public abstract class RendererLivingEntityMixin {

    @Inject(method = "preRenderCallback", at = @At("HEAD"))
    protected void preRenderCallback(EntityLivingBase par1EntityLivingBase, float par2, CallbackInfo ci) {
        int celestialType = CelestialTracker.getCelestialType(par1EntityLivingBase);
        if (par1EntityLivingBase instanceof EntityShadow entityShadow) {
            if (CelestialData.hasCelestialType(celestialType, GroupShadow.SPECTRAL.bit())) {
                World world = entityShadow.worldObj;
                if (world != null) {
                    int lightLevel = world.getBlockLightValue(
                            MathHelper.floor_double(entityShadow.posX),
                            MathHelper.floor_double(entityShadow.posY),
                            MathHelper.floor_double(entityShadow.posZ)
                    );
                    // NOTE: only issue it provides is Gloom Spectral not rendering Gloom's glowing eyes when entity is facing away from camera
                    GL11.glPushMatrix();
                    GL11.glColor4f(1f, 1f, 1f, Math.min(lightLevel, 14) / 14.0f);
                    GL11.glEnable(GL11.GL_BLEND);
                    GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
                    GL11.glAlphaFunc(GL11.GL_GREATER, 1 / 255f);
                    GL11.glPopMatrix();
                }
            }
        }

    }


}
