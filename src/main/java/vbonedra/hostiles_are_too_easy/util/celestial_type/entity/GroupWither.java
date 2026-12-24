package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityWither;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupWither extends CelestialGroup {
    private GroupWither() {
        super(EntityWither.class);
    }

    public static final GroupWither INSTANCE = new GroupWither();
    public static final Celestial
            BLOOD_MOON = INSTANCE.newCelestial("entity.wither.bloodmoon");
    // BloodMoon - wither built in overworld on surface during blood moon, must be killed to enter end and use diamond enchanting table
}
