package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.*;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupSkeleton extends CelestialGroup {
    private GroupSkeleton() { super(EntitySkeleton.class); }
    public static final GroupSkeleton INSTANCE = new GroupSkeleton();
    public static final Celestial
            WITHERED = INSTANCE.newCelestial("entity.skeleton.withered"),
            BLOATED = INSTANCE.newCelestial("entity.skeleton.bloated");
    // WITHERED - has wither skeletons traits, drops wither skull rarely
    // BLOATED - explodes with bones when killed with hammer-like weapon
}
