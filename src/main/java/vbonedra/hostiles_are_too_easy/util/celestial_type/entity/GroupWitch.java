package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityWitch;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupWitch extends CelestialGroup {
    private GroupWitch() {
        super(EntityWitch.class);
    }

    public static final GroupWitch INSTANCE = new GroupWitch();
    public static final Celestial
            CRAZY = INSTANCE.newCelestial("entity.witch.crazy"),
            ZOMBIE = INSTANCE.newCelestial("entity.witch.zombie");
    // Crazy - throws potions faster, when dies turns into big vampire bat that flies away, drops potion of disenchanting, summons stronger foes, when summons foes could turn into one of them to blend in
    // Zombie - summons zombies
}
