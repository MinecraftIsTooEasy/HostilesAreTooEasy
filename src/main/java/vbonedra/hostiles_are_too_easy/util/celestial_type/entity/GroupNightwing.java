package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityNightwing;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupNightwing extends CelestialGroup {
    private GroupNightwing() {
        super(EntityNightwing.class);
    }

    public static final GroupNightwing INSTANCE = new GroupNightwing();
    public static final Celestial
            ECHO = INSTANCE.newCelestial("entity.nightwing.echo");
    // Echo - screeches and spreads information about target to nearby monsters
}
