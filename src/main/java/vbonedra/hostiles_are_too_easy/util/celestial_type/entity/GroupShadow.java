package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.*;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupShadow extends CelestialGroup {
    private GroupShadow() { super(EntityShadow.class); }
    public static final GroupShadow INSTANCE = new GroupShadow();
    public static final Celestial
            GLOOM = INSTANCE.newCelestial("entity.shadow.gloom"),
            SPECTRAL = INSTANCE.newCelestial("entity.shadow.spectral");
    // Gloom - stats and attack effects based on light level
    // Spectral - phases a few path nodes, transparency based on light level with being fully invisible in darkness
}
