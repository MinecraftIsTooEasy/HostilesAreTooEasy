package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityWight;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupWight extends CelestialGroup {
    private GroupWight() {
        super(EntityWight.class);
    }

    public static final GroupWight INSTANCE = new GroupWight();
    public static final Celestial
            LIEUTENANT = INSTANCE.newCelestial("entity.wight.lieutenant"),
            HERMIT = INSTANCE.newCelestial("entity.wight.hermit");
    // Lieutenant - buffs nearby undead and gives 80% damage shield to nearby wights, wears plate armor and uses swords
    // Hermit - drains xp faster, wears chain armor and uses clubs
}
