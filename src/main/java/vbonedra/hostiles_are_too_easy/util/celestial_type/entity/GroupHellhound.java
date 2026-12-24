package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityHellhound;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupHellhound extends CelestialGroup {
    private GroupHellhound() {
        super(EntityHellhound.class);
    }

    public static final GroupHellhound INSTANCE = new GroupHellhound();
    public static final Celestial
            BLOOD_BEAST = INSTANCE.newCelestial("entity.hellhound.bloodbeast");
    // BloodBeast
}
