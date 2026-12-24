package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityGiantVampireBat;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupGiantVampireBat extends CelestialGroup {
    private GroupGiantVampireBat() {
        super(EntityGiantVampireBat.class);
    }

    public static final GroupGiantVampireBat INSTANCE = new GroupGiantVampireBat();
    public static final Celestial
            STEALER = INSTANCE.newCelestial("entity.giant_vampire_bat.stealer");
    // Stealer - when attacks steals 1 item from inventory and flies away
}
