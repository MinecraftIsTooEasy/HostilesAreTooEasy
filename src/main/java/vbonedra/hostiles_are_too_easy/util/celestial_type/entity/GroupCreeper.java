package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityCreeper;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupCreeper extends CelestialGroup {
    private GroupCreeper() {
        super(EntityCreeper.class);
    }

    public static final GroupCreeper INSTANCE = new GroupCreeper();
    public static final Celestial
            MIMIC = INSTANCE.newCelestial("entity.creeper.mimic"),
            FIRE = INSTANCE.newCelestial("entity.creeper.fire"),
            ELECTRIC = INSTANCE.newCelestial("entity.creeper.electric"),
            LAVA = INSTANCE.newCelestial("entity.creeper.lava"),
            DOOM = INSTANCE.newCelestial("entity.creeper.doom");
    // MIMIC - mimics blocks with flaws and perfectly, if Infernal Creeper
    // FIRE - spreads fire on explosion in large area
    // ELECTRIC - strikes lightnings at its explosion position and charges nearby creepers
    // LAVA - spreads lava on explosion
    // DOOM - insanely high block explosion
}
