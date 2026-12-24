package  vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;
import vbonedra.hostiles_are_too_easy.util.visual_util.TextureBaker;

import java.util.List;

import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.maskTWS_BlendByBrightness;
import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.readImage;

public final class GroupShadow extends CelestialGroup {
    private GroupShadow() { super(EntityShadow.class); }
    public static final GroupShadow INSTANCE = new GroupShadow();

    public static final Celestial GLOOM = INSTANCE.newCelestial("entity.shadow.gloom");
    public static final Celestial SPECTRAL = INSTANCE.newCelestial("entity.shadow.spectral");
    // GLOOM - stats and attack effects based on light level, in complete darkness regenerates at high speed
    // SPECTRAL - phases a few path nodes, transparency based on light level with being fully invisible in darkness

    private static final ResourceLocation GLOOM_RL = new ResourceLocation("textures/blocks/coal_block.png");
    private static final ResourceLocation GLOOM_GLOW_COLORS_RL = new ResourceLocation("textures/entity/zombie/revenant_glow.png");
    private static final ResourceLocation GLOOM_GLOW_SHAPE_RL = new ResourceLocation("textures/entity/earth_elemental/earth_elemental_glow.png");
    private static final ResourceLocation SPECTRAL_RL = new ResourceLocation("textures/blocks/wool_colored_yellow.png");

    public static final List<TextureBaker.Layer> LAYERS = List.of(
            new TextureBaker.Layer(GLOOM, "gloom",
                    null,
                    (subtype) -> maskTWS_BlendByBrightness(readImage(GLOOM_GLOW_COLORS_RL), readImage(GLOOM_GLOW_SHAPE_RL),
                            1.0F, 0.0F, true),
                    false
            ),
            new TextureBaker.Layer(SPECTRAL, "spectral",
                    (input, subtype) -> maskTWS_BlendByBrightness(readImage(SPECTRAL_RL), input,
                            1.0F, 7.0F, false),
                    null,
                    false
            )
    );

}
