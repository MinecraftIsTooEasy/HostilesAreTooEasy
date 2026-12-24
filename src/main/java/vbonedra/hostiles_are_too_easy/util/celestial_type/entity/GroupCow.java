package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityCow;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;

public final class GroupCow extends CelestialGroup {
    private GroupCow() {
        super(EntityCow.class);
    }

    public static final GroupCow INSTANCE = new GroupCow();
    public static final Celestial
            WILD = INSTANCE.newCelestial("entity.cow.wild"),
            MAD = INSTANCE.newCelestial("entity.cow.mad"),
            SPORE = INSTANCE.newCelestial("entity.cow.spore");
    // Wild - uses custom texture, leg kicks and runs away when attacked or milked
    // Mad - would attack anything that approaches it, drops rotten flesh instead of meat, looks sick
    // Spore - spreads mycelium around slowly turning nearby cows into Spore subtype, drops no more than 1 meat, other meat replaced by mushrooms, at some point would turn into Mooshroom
}
