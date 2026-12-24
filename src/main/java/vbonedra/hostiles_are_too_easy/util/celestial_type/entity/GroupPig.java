package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityPig;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupPig extends CelestialGroup {
    private GroupPig() {
        super(EntityPig.class);
    }

    public static final GroupPig INSTANCE = new GroupPig();
    public static final Celestial
            WILD = INSTANCE.newCelestial("entity.pig.wild"),
            MAN_PIG = INSTANCE.newCelestial("entity.pig.manpig"),
            GLUTTONY = INSTANCE.newCelestial("entity.pig.gluttony");
    // Wild - uses custom texture, always afraid of players, fights back dealing 1 damage unless has less than 25% health
    // ManPig - turns into player like entity that has pig texture, after some time turns into PigZombie
    // Gluttony - eats small animals, eats all grass, each time it eats entity, it gets bigger, when dies drops additional meat
}
