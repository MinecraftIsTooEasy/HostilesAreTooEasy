package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityArachnid;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupArachnid extends CelestialGroup {
    private GroupArachnid() {
        super(EntityArachnid.class);
    }

    public static final GroupArachnid INSTANCE = new GroupArachnid();
    public static final Celestial
            BROODMOTHER = INSTANCE.newCelestial("entity.arachnid.broodmother"),
            WARP = INSTANCE.newCelestial("entity.arachnid.warp");
    // Broodmother
    // Warp - teleports nearby entity to its position before teleporting
}
