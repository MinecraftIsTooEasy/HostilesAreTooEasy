package vbonedra.hostiles_are_too_easy.mixin.client.render;

import net.minecraft.Render;
import net.minecraft.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.customGlowingTextures;
import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.vanillaGlowingTextures;

@Mixin(Render.class)
public abstract class RenderMixinCustomGlowingTexture {

    @Inject(method = "getGlowingTextureCounterpart", at = @At("HEAD"), cancellable = true)
    public void getGlowingTextureCounterpart(ResourceLocation texture, CallbackInfoReturnable<ResourceLocation> cir) {
        if (customGlowingTextures.containsKey(texture)) {
            cir.setReturnValue(customGlowingTextures.get(texture));
        } else if (vanillaGlowingTextures.containsKey(texture)) {
            cir.setReturnValue(vanillaGlowingTextures.get(texture));
        }
    }

}
