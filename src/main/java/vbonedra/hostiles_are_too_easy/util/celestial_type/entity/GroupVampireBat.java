package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityVampireBat;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupVampireBat extends CelestialGroup {
    private GroupVampireBat() {
        super(EntityVampireBat.class);
    }

    public static final GroupVampireBat INSTANCE = new GroupVampireBat();
    public static final Celestial
            VENOMOUS = INSTANCE.newCelestial("entity.vampire_bat.venomous");
    // Venomous - poison attacks
}
