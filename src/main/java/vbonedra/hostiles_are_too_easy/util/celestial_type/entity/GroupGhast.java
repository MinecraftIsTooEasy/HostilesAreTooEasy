package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityGhast;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupGhast extends CelestialGroup {
    private GroupGhast() {
        super(EntityGhast.class);
    }

    public static final GroupGhast INSTANCE = new GroupGhast();
    public static final Celestial
            GHOST = INSTANCE.newCelestial("entity.ghast.ghost"),
            CLUSTER = INSTANCE.newCelestial("entity.ghast.cluster"),
            METEOR = INSTANCE.newCelestial("entity.ghast.meteor");
    // Ghost - could enter ghost state making it 75% invisible and immune to ranged attacks beside fireballs
    // Cluster - when dies summons a few ghasts
    // Meteor - shoots rows of fireballs
}
