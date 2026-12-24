package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntitySnowman;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupSnowman extends CelestialGroup {
    private GroupSnowman() {
        super(EntitySnowman.class);
    }

    public static final GroupSnowman INSTANCE = new GroupSnowman();
    public static final Celestial
            BLOCK = INSTANCE.newCelestial("entity.snowman.block");
    // BlockGolem
}
