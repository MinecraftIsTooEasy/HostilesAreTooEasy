package vbonedra.hostiles_are_too_easy.mixin.main.network;

import moddedmite.rustedironcore.network.Network;
import net.minecraft.Entity;
import net.minecraft.EntityTrackerEntry;
import net.minecraft.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vbonedra.hostiles_are_too_easy.network.S2CSendCelestialSubtype;
import vbonedra.hostiles_are_too_easy.network.S2CSendCelestialType;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;


@Mixin(EntityTrackerEntry.class)
public class EntityTrackerEntryMixinSendCelestialData {

    @Shadow
    public Entity myEntity;

    @Inject(method = "tryStartWachingThis", at = @At(value = "TAIL"))
    private void tryStartWachingThis_SendCelestialType(ServerPlayer par1EntityPlayerMP, CallbackInfo ci) {
        if (par1EntityPlayerMP == null
                || par1EntityPlayerMP.worldObj == null
                || par1EntityPlayerMP.isDead
                || par1EntityPlayerMP.playerNetServerHandler == null
        ) return;
        if (!(this.myEntity instanceof ICelestialType iCelestialType)) return;

        int celestialType = iCelestialType.HATE$getCelestialType();
        if (celestialType != CelestialData.celestialTypeUnset)
            Network.sendToClient(par1EntityPlayerMP, new S2CSendCelestialType(this.myEntity.entityId, celestialType));
        int celestialSubtype = iCelestialType.HATE$getCelestialSubtype();
        if (celestialSubtype != CelestialData.celestialSubtypeUnset)
            Network.sendToClient(par1EntityPlayerMP, new S2CSendCelestialSubtype(this.myEntity.entityId, celestialSubtype));
    }


}
