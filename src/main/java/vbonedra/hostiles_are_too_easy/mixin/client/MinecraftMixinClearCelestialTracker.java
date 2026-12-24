package  vbonedra.hostiles_are_too_easy.mixin.client;

import net.minecraft.Minecraft;
import net.minecraft.WorldClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;

@Mixin(Minecraft.class)
public class MinecraftMixinClearCelestialTracker {

    @Inject(method = "loadWorld(Lnet/minecraft/WorldClient;Ljava/lang/String;)V", at = @At("HEAD"))
    private void loadWorld_ClearCacheBeforeLoading(WorldClient par1WorldClient, String par2Str, CallbackInfo ci) {
        CelestialTracker.clear();
    }

}
