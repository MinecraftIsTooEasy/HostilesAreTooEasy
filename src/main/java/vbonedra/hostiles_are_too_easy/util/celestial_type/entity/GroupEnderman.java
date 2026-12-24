package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityEnderman;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupEnderman extends CelestialGroup {
    private GroupEnderman() {
        super(EntityEnderman.class);
    }

    public static final GroupEnderman INSTANCE = new GroupEnderman();
    public static final Celestial
            ALBINO = INSTANCE.newCelestial("entity.enderman.albino"),
            VOID = INSTANCE.newCelestial("entity.enderman.void"),
            DELIRIUM = INSTANCE.newCelestial("entity.enderman.delirium");
    // Albino - water doesn't affect it, has higher stats
    // Void - teleports target when attacks or gets attacked
    // Delirium - applies visual debuffs to target and nearby entities
}
