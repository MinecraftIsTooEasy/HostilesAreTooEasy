package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityChicken;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupChicken extends CelestialGroup {
    private GroupChicken() {
        super(EntityChicken.class);
    }

    public static final GroupChicken INSTANCE = new GroupChicken();
    public static final Celestial
            WILD = INSTANCE.newCelestial("entity.chicken.wild"),
            HELLSPAWN = INSTANCE.newCelestial("entity.chicken.hellspawn"),
            RESOURCE = INSTANCE.newCelestial("entity.chicken.resource");
    // Wild - uses custom texture, always afraid of players, halved egg laying speed
    // Hellspawn - instead of laying eggs gives birth to small hostiles like silverfishes
    // Resource - instead laying eggs and dropping feathers drops metal nuggets, each one damages it, cant regenerate health, could be cured by shearing
}
