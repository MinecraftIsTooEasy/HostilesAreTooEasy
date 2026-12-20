package vbonedra.hostiles_are_too_easy.mixin.client.render.entity;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;
import vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.hasCelestialType;
import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.onCelestialMatchFunction;
import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.cacheResourceLocation;

@Mixin(RenderGhoul.class)
public abstract class RenderGhoulMixin {
    @Unique private static final ResourceLocation VAMPIRIC_RL = new ResourceLocation("textures/blocks/wool_colored_red.png");

    // TODO: rewrite other RenderEntityNAMEMixin classes using this as template
    @Inject(method = "getEntityTexture(Lnet/minecraft/Entity;)Lnet/minecraft/ResourceLocation;", at = @At("RETURN"), cancellable = true)
    private void getEntityTexture(Entity par1Entity, CallbackInfoReturnable<ResourceLocation> cir) {
        if (par1Entity.worldObj == null) return;
        if (!(par1Entity instanceof EntityGhoul ghoul)) return;
        int celestialType = CelestialTracker.getCelestialType(ghoul);
        if (!CelestialData.hasAnyCelestialTypeSet(celestialType)) return;
        int celestialSubtype = CelestialTracker.getCelestialSubtype(ghoul);

        boolean isVampiric = hasCelestialType(celestialType, CelestialData.GroupGhoul.VAMPIRIC.bit());

        String templateTexture = cir.getReturnValue().getResourcePath();

        String cacheKey = templateTexture + " " + onCelestialMatchFunction(
                celestialType,
                celestialSubtype,
                CelestialData.GroupGhoul.INSTANCE,
                CelestialData::getCelestialKey
        ) + celestialSubtype;

        if (cacheResourceLocation.containsKey(cacheKey)) {
            cir.setReturnValue(cacheResourceLocation.get(cacheKey));
            return;
        }

        Minecraft mc = Minecraft.getMinecraft();
        ResourceLocation customRL = TexturePacker.createInMemoryTexture(
                templateTexture,
                cacheKey,
                (baseImg) -> {
                    BufferedImage customTextureImage = baseImg;

                    if (isVampiric) {
                        BufferedImage mask = ImageIO.read(mc.getResourceManager().getResource(VAMPIRIC_RL).getInputStream());
                        customTextureImage = TexturePacker.maskTemplateWithPixelSourceByBrightness(
                                mask, customTextureImage,
                                1.0F, 15.0F,
                                -1, false
                        );
                    }

                    return customTextureImage;
                }
        );

        if (customRL != null) {
            cir.setReturnValue(customRL);
        }
    }
}