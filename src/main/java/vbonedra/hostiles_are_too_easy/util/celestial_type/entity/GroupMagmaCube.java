package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityMagmaCube;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupMagmaCube extends CelestialGroup {
    private GroupMagmaCube() {
        super(EntityMagmaCube.class);
    }

    public static final GroupMagmaCube INSTANCE = new GroupMagmaCube();
    public static final Celestial
            OBSIDIAN = INSTANCE.newCelestial("entity.magma_cube.obsidian"),
            MAGMA = INSTANCE.newCelestial("entity.magma_cube.magma");
    // Obsidian - has high damage resistance in normal state, when touches lava enters heated state, in heated state has no resistance, cools down with time
    // Magma - spreads lava on death, sets close entities on fire
}
