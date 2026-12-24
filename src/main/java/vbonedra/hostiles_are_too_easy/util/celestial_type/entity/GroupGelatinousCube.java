package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityGelatinousCube;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupGelatinousCube extends CelestialGroup {
    private GroupGelatinousCube() {
        super(EntityGelatinousCube.class);
    }

    public static final GroupGelatinousCube INSTANCE = new GroupGelatinousCube();
    public static final Celestial
            SLUDGE = INSTANCE.newCelestial("entity.gelatinous_cube.sludge");
    // Sludge - looks dirty, large and medium cubes could throw small cubes at target
}
