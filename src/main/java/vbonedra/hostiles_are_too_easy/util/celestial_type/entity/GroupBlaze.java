package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityBlaze;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupBlaze extends CelestialGroup {
    private GroupBlaze() {
        super(EntityBlaze.class);
    }

    public static final GroupBlaze INSTANCE = new GroupBlaze();
    public static final Celestial
            MELTING = INSTANCE.newCelestial("entity.blaze.melting"),
            PYROMANIAC = INSTANCE.newCelestial("entity.blaze.pyromaniac");
    // Melting - instead of shooting it flies towards player and attacks with no delay
    // Pyromaniac - throws rows of small fireballs
}
