package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityVillager;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupVillager extends CelestialGroup {
    private GroupVillager() {
        super(EntityVillager.class);
    }

    public static final GroupVillager INSTANCE = new GroupVillager();
    public static final Celestial
            SICK = INSTANCE.newCelestial("entity.villager.sick"),
            BLOOD_CLUMP = INSTANCE.newCelestial("entity.villager.bloodclump");
    // Sick - cant trade or breed, must be cured with golden apple
    // BloodClump - villager turns into blood clump, loses all interactions, scares other villagers which prevents trading, could be cured by enchanted golden apple while has strong regeneration effect
}
