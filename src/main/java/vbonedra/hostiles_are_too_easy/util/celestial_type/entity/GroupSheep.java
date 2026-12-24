package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntitySheep;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupSheep extends CelestialGroup {
    private GroupSheep() {
        super(EntitySheep.class);
    }

    public static final GroupSheep INSTANCE = new GroupSheep();
    public static final Celestial
            WILD = INSTANCE.newCelestial("entity.sheep.wild"),
            BLOATED = INSTANCE.newCelestial("entity.sheep.bloated"),
            PARASITE = INSTANCE.newCelestial("entity.sheep.parasite");
    // Wild - uses custom texture, always afraid of players, has 50% chance to not grow wool, when attacked would try to head bash attacker
    // Bloated - flies into the sky when has wool
    // Parasite - full of silverfishes under wool, when dies or gets sheared summons silverfishes, could be cured washing in water
}
