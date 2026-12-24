package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityFireElemental;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupFireElemental extends CelestialGroup {
    private GroupFireElemental() {
        super(EntityFireElemental.class);
    }

    public static final GroupFireElemental INSTANCE = new GroupFireElemental();
    public static final Celestial
            STOKED = INSTANCE.newCelestial("entity.fire_elemental.stoked");
    // Stoked - heat spreads fire and evaporates water, could shoot small fireball if target is too far
}
