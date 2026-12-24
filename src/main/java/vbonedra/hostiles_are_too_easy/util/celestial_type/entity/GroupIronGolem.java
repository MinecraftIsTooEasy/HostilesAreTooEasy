package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityIronGolem;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupIronGolem extends CelestialGroup {
    private GroupIronGolem() {
        super(EntityIronGolem.class);
    }

    public static final GroupIronGolem INSTANCE = new GroupIronGolem();
    public static final Celestial
            BLOCK = INSTANCE.newCelestial("entity.iron_golem.block");
    // MetalGolem - golems for each metal and some other blocks
}
