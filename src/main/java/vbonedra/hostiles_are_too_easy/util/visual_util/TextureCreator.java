package vbonedra.hostiles_are_too_easy.util.visual_util;

import net.minecraft.*;

import java.awt.image.BufferedImage;

public class TextureCreator {
    // oneBlackTransparentPixel used to remove texture
    public static String oneBlackTransparentPixelName = "oneBlackTransparentPixel";
    public static BufferedImage oneBlackTransparentPixelTexture = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
    public static DynamicTexture oneBlackTransparentPixelDynamicTexture = new DynamicTexture(oneBlackTransparentPixelTexture);
    public static ResourceLocation oneBlackTransparentPixelResourceLocation = new ResourceLocation("oneBlackTransparentPixelName");

    // needs bug test, might call minecraft when it isn't ready
    private TextureCreator() {
        oneBlackTransparentPixelTexture.setRGB(0, 0, 0x00FFFFFF);

        // is it even required?
        // TODO: maybe replace getDynamicTextureLocation with manual linking texture to location
        Minecraft mc = Minecraft.getMinecraft();
        oneBlackTransparentPixelResourceLocation = mc.getTextureManager().getDynamicTextureLocation(oneBlackTransparentPixelName, oneBlackTransparentPixelDynamicTexture);
    }

    public static final ResourceLocation BONE_LORD_GLOW = new ResourceLocation("textures/entity/skeleton/bone_lord_glow.png");
    public static final ResourceLocation LONGDEAD_GUARDIAN_GLOW = new ResourceLocation("textures/entity/skeleton/longdead_guardian_glow.png");
    public static final ResourceLocation REVENANT_GLOW = new ResourceLocation("textures/entity/zombie/revenant_glow.png");
    public static final ResourceLocation PHASE_SPIDER_GLOW = new ResourceLocation("textures/entity/spider/phase_spider_glow.png");

    public static final ResourceLocation SQUID_MASK = new ResourceLocation("textures/blocks/wool_colored_cyan.png");
    public static final ResourceLocation SQUID_BASE = new ResourceLocation("textures/entity/squid.png");
    public static final ResourceLocation GHOUL_SHADOW_MASK = new ResourceLocation("textures/entity/zombie/revenant_glow.png");
    public static final ResourceLocation GHOUL_SHADOW_BASE = new ResourceLocation("textures/entity/earth_elemental/earth_elemental_glow.png");



    // this must take texture data, change it and return
    // each method must do its own thing, no combined functions
    // then in any use case code must be changed to save texture data into dynamic texture and do whatever it did
    // maybe prebake all textures at register and not runtime? some random and environment textures would still be made in runtime



}
