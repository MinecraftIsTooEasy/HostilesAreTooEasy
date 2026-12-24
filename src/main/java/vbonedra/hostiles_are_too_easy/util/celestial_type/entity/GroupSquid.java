package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntitySquid;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupSquid extends CelestialGroup {
    private GroupSquid() {
        super(EntitySquid.class);
    }

    public static final GroupSquid INSTANCE = new GroupSquid();
    public static final Celestial
            GLOW = INSTANCE.newCelestial("entity.squid.glow"),
            KRAKEN = INSTANCE.newCelestial("entity.squid.kraken");
    // Glow - spawns in dark waters, alongside slowness poisons target
    // Kraken - spawns in deep dark waters, large scale, pulls nearby players and animals to itself
}
