package vbonedra.hostiles_are_too_easy.mixin.achievement;

import net.minecraft.ServerPlayer;
import net.minecraft.ServerConfigurationManager;
import vbonedra.hostiles_are_too_easy.achievement_lib.HATEAchievementList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerConfigurationManager.class)
public class ServerConfigurationManagerMixin {

    @Inject(method = "playerLoggedIn(Lnet/minecraft/ServerPlayer;)V", at = @At("RETURN"))
    private void playerLoggedIn_grantAchievement(ServerPlayer par1EntityPlayerMP, CallbackInfo ci) {
        if (par1EntityPlayerMP != null && HATEAchievementList.normalMode != null) {
            par1EntityPlayerMP.addStat(HATEAchievementList.normalMode, 1);
        }
    }
}
