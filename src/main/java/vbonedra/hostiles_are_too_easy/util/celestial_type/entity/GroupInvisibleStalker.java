package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityInvisibleStalker;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupInvisibleStalker extends CelestialGroup {
    private GroupInvisibleStalker() {
        super(EntityInvisibleStalker.class);
    }

    public static final GroupInvisibleStalker INSTANCE = new GroupInvisibleStalker();
    public static final Celestial
            MIRROR = INSTANCE.newCelestial("entity.stalker.mirror");
    // Mirror - mirrors targets equipment, wont drop equipment on death
}
