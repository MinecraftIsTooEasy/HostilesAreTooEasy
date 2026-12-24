package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityMooshroom;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupMooshroom extends CelestialGroup {
    private GroupMooshroom() {
        super(EntityMooshroom.class);
    }

    public static final GroupMooshroom INSTANCE = new GroupMooshroom();
    public static final Celestial
            WILD = INSTANCE.newCelestial("entity.mooshroom.wild");
    // Wild - uses custom texture, leg kicks attacker when attacked or milked, won't stop attacking until has less than 25% health
}
