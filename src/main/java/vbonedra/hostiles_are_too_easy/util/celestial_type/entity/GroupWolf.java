package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityWolf;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupWolf extends CelestialGroup {
    private GroupWolf() {
        super(EntityWolf.class);
    }

    public static final GroupWolf INSTANCE = new GroupWolf();
    public static final Celestial
            BEAST = INSTANCE.newCelestial("entity.wolf.beast");
    // Beast
}
