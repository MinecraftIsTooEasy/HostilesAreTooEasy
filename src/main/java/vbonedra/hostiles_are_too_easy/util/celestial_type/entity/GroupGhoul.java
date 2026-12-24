package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityGhoul;
import net.minecraft.ResourceLocation;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;
import vbonedra.hostiles_are_too_easy.util.visual_util.TextureBaker.Layer;

import java.util.List;

import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.maskTWS_BlendByBrightness;
import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.readImage;

public final class GroupGhoul extends CelestialGroup {
    private GroupGhoul() {
        super(EntityGhoul.class);
    }

    public static final GroupGhoul INSTANCE = new GroupGhoul();

    public static final Celestial VAMPIRIC = INSTANCE.newCelestial("entity.ghoul.vampire");
    // VAMPIRIC - when attacks heals dealt damage

    private static final ResourceLocation VAMPIRIC_RL = new ResourceLocation("textures/blocks/wool_colored_red.png");
    private static final ResourceLocation GLOW_COLORS_RL = new ResourceLocation("textures/entity/zombie/revenant_glow.png");
    private static final ResourceLocation GLOW_SHAPE_RL = new ResourceLocation("textures/entity/earth_elemental/earth_elemental_glow.png");

    public static final List<Layer> LAYERS = List.of(
            new Layer(VAMPIRIC, "vampiric",
                    (input, subtype) -> maskTWS_BlendByBrightness(readImage(VAMPIRIC_RL), input,
                            1.0F, 15.0F, false),
                    (subtype) -> maskTWS_BlendByBrightness(readImage(GLOW_COLORS_RL), readImage(GLOW_SHAPE_RL),
                            1.0F, 0.0F, true),
                    false
            )
    );
}
