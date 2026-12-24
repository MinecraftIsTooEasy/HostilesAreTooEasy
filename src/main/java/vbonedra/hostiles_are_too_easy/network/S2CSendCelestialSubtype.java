package  vbonedra.hostiles_are_too_easy.network;

import moddedmite.rustedironcore.network.Packet;
import moddedmite.rustedironcore.network.PacketByteBuf;
import net.minecraft.EntityPlayer;
import net.minecraft.ResourceLocation;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;

public class S2CSendCelestialSubtype implements Packet {
    private final int entityId;
    private final int celestialSubtype;

    public S2CSendCelestialSubtype(int entityId, int celestialSubtype) {
        this.entityId = entityId;
        this.celestialSubtype = celestialSubtype;
    }

    public S2CSendCelestialSubtype(PacketByteBuf buf) {
        this.entityId = buf.readInt();
        this.celestialSubtype = buf.readInt();
    }

    @Override
    public void write(PacketByteBuf buf) {
        buf.writeInt(this.entityId);
        buf.writeInt(this.celestialSubtype);
    }

    @Override
    public void apply(EntityPlayer player) {
        if (player != null && player.worldObj != null && player.worldObj.isRemote) {
            CelestialTracker.receiveCelestialSubtypeFromServer(this.entityId, this.celestialSubtype);
        }
    }

    @Override
    public ResourceLocation getChannel() {
        return HATENetwork.CELESTIAL_SUBTYPE;
    }
}
