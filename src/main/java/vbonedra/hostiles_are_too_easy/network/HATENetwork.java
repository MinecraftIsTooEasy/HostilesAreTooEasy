package  vbonedra.hostiles_are_too_easy.network;

import net.minecraft.ResourceLocation;
import net.xiaoyu233.fml.FishModLoader;
import moddedmite.rustedironcore.network.PacketReader;

import static vbonedra.hostiles_are_too_easy.HostilesAreTooEasyMod.MOD_ID;

public class HATENetwork {
    public static final ResourceLocation CELESTIAL_TYPE = new ResourceLocation(MOD_ID + ":celestialType");
    public static final ResourceLocation CELESTIAL_SUBTYPE = new ResourceLocation(MOD_ID + ":celestialSubtype");

    public static void init() {
        PacketReader.registerServerPacketReader(CELESTIAL_TYPE, S2CSendCelestialType::new);
        PacketReader.registerServerPacketReader(CELESTIAL_SUBTYPE, S2CSendCelestialSubtype::new);

        if (!FishModLoader.isServer()) {
            PacketReader.registerClientPacketReader(CELESTIAL_TYPE, S2CSendCelestialType::new);
            PacketReader.registerClientPacketReader(CELESTIAL_SUBTYPE, S2CSendCelestialSubtype::new);
        }
    }
}
