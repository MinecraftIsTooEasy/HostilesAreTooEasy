package vbonedra.hostiles_are_too_easy.mixin.network;

import moddedmite.rustedironcore.network.Network;
import net.minecraft.Entity;
import net.minecraft.EntityTrackerEntry;
import net.minecraft.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vbonedra.hostiles_are_too_easy.network.S2CSendCelestialType;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;


@Mixin(EntityTrackerEntry.class)
public class EntityTrackerEntryMixin {

    @Shadow public Entity myEntity;

    @Inject(method = "tryStartWachingThis", at = @At(value = "TAIL"))
    private void tryStartWatchingThis_SendChampionType(ServerPlayer player, CallbackInfo ci) {
        if (player == null || player.isDead || player.playerNetServerHandler == null) return;
        if (!(this.myEntity instanceof ICelestialType iCelestialType)) return;

        int celestialType = ((ICelestialType) this.myEntity).HATE$getCelestialType();
        if (celestialType == CelestialData.celestialTypeUnset) return;

        Network.sendToClient(player, new S2CSendCelestialType(this.myEntity.entityId, celestialType));
    }



}
