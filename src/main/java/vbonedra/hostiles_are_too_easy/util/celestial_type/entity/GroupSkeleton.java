package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntitySkeleton;
import net.minecraft.ResourceLocation;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;
import vbonedra.hostiles_are_too_easy.util.visual_util.TextureBaker;

import java.util.List;

import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.maskTWS_Blend;
import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.readImage;

public final class GroupSkeleton extends CelestialGroup {
    private GroupSkeleton() {
        super(EntitySkeleton.class);
    }

    public static final GroupSkeleton INSTANCE = new GroupSkeleton();
    public static final Celestial WITHERED = INSTANCE.newCelestial("entity.skeleton.withered").setMaxHealthMultiplier(2.0f);
    public static final Celestial BLOATED = INSTANCE.newCelestial("entity.skeleton.bloated");
    // WITHERED - has wither skeletons traits, drops wither skull rarely
    // BLOATED - explodes with bones when killed with hammer-like weapon

    private static final ResourceLocation WITHERED_RL = new ResourceLocation("textures/entity/skeleton/wither_skeleton.png");

    public static final List<TextureBaker.Layer> LAYERS = List.of(
            new TextureBaker.Layer(WITHERED, "phase",
                    (input, subtype) -> maskTWS_Blend(readImage(WITHERED_RL), input,
                            3.0F, 2.0F),
                    null,
                    false
            )
    );

}
