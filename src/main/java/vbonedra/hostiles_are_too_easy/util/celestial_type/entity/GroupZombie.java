package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.EntityZombie;
import net.minecraft.ResourceLocation;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;
import vbonedra.hostiles_are_too_easy.util.visual_util.TextureBaker.Layer;

import java.util.List;

import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.*;

public final class GroupZombie extends CelestialGroup {
    private GroupZombie() {
        super(EntityZombie.class);
    }

    public static final GroupZombie INSTANCE = new GroupZombie();

    public static final Celestial PHASE = INSTANCE.newCelestial("entity.zombie.phase");
    public static final Celestial PLAGUE = INSTANCE.newCelestial("entity.zombie.plague");
    public static final Celestial RIPPER = INSTANCE.newCelestial("entity.zombie.ripper");
    public static final Celestial BRUTE = INSTANCE.newCelestial("entity.zombie.brute");
    public static final Celestial PIGLIN = INSTANCE.newCelestial("entity.zombie.piglin");
    // PHASE - dodges attacks
    // PLAGUE - attacks apply strong poison
    // RIPPER - lunges at target with increased damage when airborne; bloody arms and red eyes?
    // BRUTE - when dies heals back 60% max health and loses 3% max health each second; slightly more saturated?
    // PIGLIN - attacks players without golden armor; ZombiePig with fewer wounds?

    private static final ResourceLocation PHASE_RL = new ResourceLocation("textures/entity/spider/phase_spider.png");
    private static final ResourceLocation PLAGUE_RL = new ResourceLocation("textures/items/spider_eye_fermented.png");

    public static final List<Layer> LAYERS = List.of(
            new Layer(PHASE, "phase",
                    (input, subtype) -> maskTWS_BlendByBrightness(readImage(PHASE_RL), input,
                            1.0F, 0.0F, false),
                    null,
                    false
            ),
            new Layer(PLAGUE, "plague",
                    (input, subtype) -> maskTWS_RandomDots(readImage(PLAGUE_RL), input,
                            2.0F, 1.0F, (byte) subtype, 0.15F),
                    null,
                    true
            )
    );
}
