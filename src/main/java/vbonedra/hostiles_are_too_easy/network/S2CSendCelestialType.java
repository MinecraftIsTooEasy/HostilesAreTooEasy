package vbonedra.hostiles_are_too_easy.network;

import moddedmite.rustedironcore.network.Packet;
import moddedmite.rustedironcore.network.PacketByteBuf;
import net.minecraft.EntityPlayer;
import net.minecraft.ResourceLocation;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;

public class S2CSendCelestialType implements Packet {
    private final int entityId;
    private final int celestialType;

    public S2CSendCelestialType(int entityId, int celestialType) {
        this.entityId = entityId;
        this.celestialType = celestialType;
    }

    public S2CSendCelestialType(PacketByteBuf buf) {
        this.entityId = buf.readInt();
        this.celestialType = buf.readInt();
    }

    @Override
    public void write(PacketByteBuf buf) {
        buf.writeInt(this.entityId);
        buf.writeInt(this.celestialType);
    }

    @Override
    public void apply(EntityPlayer player) {
        if (player != null && player.worldObj != null && player.worldObj.isRemote) {
            CelestialTracker.receiveCelestialTypeFromServer(this.entityId, this.celestialType);
        }
    }

    @Override
    public ResourceLocation getChannel() {
        return HATENetwork.CELESTIAL_TYPE;
    }
}
