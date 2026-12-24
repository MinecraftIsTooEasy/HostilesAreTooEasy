package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityArachnid;
import net.minecraft.ResourceLocation;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;
import vbonedra.hostiles_are_too_easy.util.visual_util.TextureBaker;

import java.util.List;

import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.maskTWS_BlendByBrightness;
import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.readImage;

public final class GroupArachnid extends CelestialGroup {
    private GroupArachnid() {
        super(EntityArachnid.class);
    }

    public static final GroupArachnid INSTANCE = new GroupArachnid();
    public static final Celestial WARP = INSTANCE.newCelestial("entity.arachnid.warp");
    public static final Celestial BROODMOTHER = INSTANCE.newCelestial("entity.arachnid.broodmother");
    // Warp - teleports nearby entity to its position before teleporting
    // Broodmother

    private static final ResourceLocation WARP_RL = new ResourceLocation("textures/blocks/wool_colored_lime.png");

    public static final List<TextureBaker.Layer> LAYERS = List.of(
            new TextureBaker.Layer(WARP, "gloom",
                    (input, subtype) -> maskTWS_BlendByBrightness(readImage(WARP_RL), input,
                            1.0F, 0.0F, true),
                    null,
                    false
            )
    );

}
