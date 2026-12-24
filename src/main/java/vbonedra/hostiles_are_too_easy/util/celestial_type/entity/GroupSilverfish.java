package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntitySilverfish;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupSilverfish extends CelestialGroup {
    private GroupSilverfish() {
        super(EntitySilverfish.class);
    }

    public static final GroupSilverfish INSTANCE = new GroupSilverfish();
    public static final Celestial
            BLOCKFISH = INSTANCE.newCelestial("entity.silverfish.blockfish"),
            FACEHUGGER = INSTANCE.newCelestial("entity.silverfish.facehugger");
    // Blockfish - spawns from broken blocks, usually from ores
    // Facehugger - jumps like spider
}
