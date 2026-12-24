package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityEarthElemental;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupEarthElemental extends CelestialGroup {
    private GroupEarthElemental() {
        super(EntityEarthElemental.class);
    }

    public static final GroupEarthElemental INSTANCE = new GroupEarthElemental();
    public static final Celestial
            MIMIC = INSTANCE.newCelestial("entity.earth_elemental.mimic"),
            SHUFFLE = INSTANCE.newCelestial("entity.earth_elemental.shuffle");
    // Mimic - mimics surrounding blocks
    // Shuffle - when attacked switches type to random block that could be mined with iron tools
}
