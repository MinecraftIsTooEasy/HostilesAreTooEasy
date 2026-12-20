package vbonedra.hostiles_are_too_easy.mixin.client.render;

import net.minecraft.*;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;
import vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.*;
import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.cacheResourceLocation;

@Mixin(RendererLivingEntity.class)
public abstract class RendererLivingEntityMixin {
    @Unique private static final ResourceLocation BONE_LORD_GLOW = new ResourceLocation("textures/entity/skeleton/bone_lord_glow.png");
    @Unique private static final ResourceLocation LONGDEAD_GUARDIAN_GLOW = new ResourceLocation("textures/entity/skeleton/longdead_guardian_glow.png");
    @Unique private static final ResourceLocation REVENANT_GLOW = new ResourceLocation("textures/entity/zombie/revenant_glow.png");
    @Unique private static final ResourceLocation PHASE_SPIDER_GLOW = new ResourceLocation("textures/entity/spider/phase_spider_glow.png");

    @Unique private static final ResourceLocation SQUID_MASK = new ResourceLocation("textures/blocks/wool_colored_cyan.png");
    @Unique private static final ResourceLocation SQUID_BASE = new ResourceLocation("textures/entity/squid.png");
    @Unique private static final ResourceLocation GHOUL_SHADOW_MASK = new ResourceLocation("textures/entity/zombie/revenant_glow.png");
    @Unique private static final ResourceLocation GHOUL_SHADOW_BASE = new ResourceLocation("textures/entity/earth_elemental/earth_elemental_glow.png");

    @Unique private static final String SQUID_CACHE_KEY = "squid_glow";
    @Unique private static final String GHOUL_CACHE_KEY = "ghoul_vampire_glow";

    // TODO: instead of replacing glowing_texture its better to create separate HashMap with custom_texture-custom_glowing_texture pairs
    //  then in head injection to Render.class getGlowingTextureCounterpart() texture would be checked for custom_texture being in HashMap,
    //  and return would be replaced with custom_glowing_texture;
    //  this way we can stop bothering with modifying this method, instead we would just dynamically add glowing textures
    @ModifyVariable(method = "renderModelGlowing(Lnet/minecraft/EntityLivingBase;FFFFFF)V", at = @At(value = "STORE"), name = "glowing_texture")
    private ResourceLocation renderModelGlowing_replaceForCustomTextures(ResourceLocation glowing_texture, EntityLivingBase par1EntityLivingBase) {
        int celestialType = CelestialTracker.getCelestialType(par1EntityLivingBase);

        if (par1EntityLivingBase instanceof EntitySkeleton skeleton) {
            if (skeleton.isBoneLord()) {
                return BONE_LORD_GLOW;
            }
            if (skeleton.isLongdeadGuardian()) {
                return LONGDEAD_GUARDIAN_GLOW;
            }
        }
        if (par1EntityLivingBase instanceof EntityZombie zombie) {
            if (zombie.isRevenant()) {
                return REVENANT_GLOW;
            }
        }
        if (par1EntityLivingBase instanceof EntityArachnid) {
            if (par1EntityLivingBase.getClass() == EntityPhaseSpider.class) {
                return PHASE_SPIDER_GLOW;
            }
        }
        if (par1EntityLivingBase instanceof EntitySquid) {
            if (hasCelestialType(celestialType, GroupSquid.GLOW.bit())) {
                if (cacheResourceLocation.containsKey(SQUID_CACHE_KEY)) {
                    return cacheResourceLocation.get(SQUID_CACHE_KEY);
                }

                Minecraft mc = Minecraft.getMinecraft();
                ResourceLocation dynamicResource = TexturePacker.getOrCreateInMemoryTexture(
                        SQUID_BASE.getResourcePath(),
                        SQUID_CACHE_KEY,
                        (baseImg) -> {
                            BufferedImage maskImg = ImageIO.read(mc.getResourceManager().getResource(SQUID_MASK).getInputStream());
                            return TexturePacker.maskTemplateWithPixelSourceByBrightness(
                                    maskImg,
                                    baseImg,
                                    1.0F,
                                    1.0F,
                                    -1,
                                    false
                            );
                        }
                );

                if (dynamicResource != null) return dynamicResource;
            }
        }
        if (par1EntityLivingBase instanceof EntityGhoul) {
            if (hasCelestialType(celestialType, GroupGhoul.VAMPIRIC.bit())) {
                if (cacheResourceLocation.containsKey(GHOUL_CACHE_KEY)) {
                    return cacheResourceLocation.get(GHOUL_CACHE_KEY);
                }

                Minecraft mc = Minecraft.getMinecraft();
                ResourceLocation dynamicResource = TexturePacker.getOrCreateInMemoryTexture(
                        GHOUL_SHADOW_BASE.getResourcePath(),
                        GHOUL_CACHE_KEY,
                        (baseImg) -> {
                            BufferedImage maskImg = ImageIO.read(mc.getResourceManager().getResource(GHOUL_SHADOW_MASK).getInputStream());
                            return TexturePacker.maskTemplateWithPixelSourceByBrightness(
                                    maskImg,
                                    baseImg,
                                    1.0F,
                                    0.0F,
                                    -1,
                                    true
                            );
                        }
                );

                if (dynamicResource != null) return dynamicResource;
            }
        }

        return glowing_texture;
    }

    @Inject(method = "preRenderCallback", at = @At("HEAD"))
    protected void preRenderCallback(EntityLivingBase par1EntityLivingBase, float par2, CallbackInfo ci) {
        int celestialType = CelestialTracker.getCelestialType(par1EntityLivingBase);
        if (par1EntityLivingBase instanceof EntityShadow entityShadow) {
            if (CelestialData.hasCelestialType(celestialType, GroupShadow.SPECTRAL.bit())) {
                World world = entityShadow.worldObj;
                if (world != null) {
                    int lightLevel = world.getBlockLightValue(
                            MathHelper.floor_double(entityShadow.posX),
                            MathHelper.floor_double(entityShadow.posY),
                            MathHelper.floor_double(entityShadow.posZ)
                    );
                    GL11.glColor4f(1, 1, 1, lightLevel / 15f);
                }
            }
        }

    }


}
