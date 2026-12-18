package vbonedra.hostiles_are_too_easy.mixin.client.render.entity;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;
import vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.getBlockTexturePath;
import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.hasCelestialType;
import static vbonedra.hostiles_are_too_easy.util.visual_util.TexturePacker.cacheResourceLocation;

@Mixin(RenderIronGolem.class)
public abstract class RenderIronGolemMixin {

    @Inject(method = "getIronGolemTextures(Lnet/minecraft/EntityIronGolem;)Lnet/minecraft/ResourceLocation;",
            at = @At("RETURN"), cancellable = true)
    private void getCustomMetalGolemTextures(EntityIronGolem golem, CallbackInfoReturnable<ResourceLocation> cir) {
        if (golem.worldObj == null) return;

        int entityId = golem.entityId;

        // 1. Same guard as the zombie renderer — bail if the client has no synced data
        if (!CelestialTracker.clientCelestialTypeMap.containsKey(entityId)) return;
        if (CelestialTracker.clientCelestialTypeMap.get(entityId) == 0) return;

        int celestialType = CelestialTracker.getCelestialType(golem);
        int celestialSubtype = CelestialTracker.getCelestialSubtype(golem);

        if (!hasCelestialType(celestialType, CelestialData.GroupIronGolem.METAL_GOLEM.bit())) return;

        // 2. Validate subtype before using it as a block ID
        if (celestialSubtype <= 0 || celestialSubtype >= Block.blocksList.length) return;
        Block block = Block.blocksList[celestialSubtype];
        if (block == null) return;

        int metadata = 0;
        int biomeTint = -1;

        String templateTexture = cir.getReturnValue().getResourcePath();

        String cacheKeyFinal = celestialSubtype
                + "_" + metadata
                + "_" + biomeTint
                + "_" + templateTexture;

        if (cacheResourceLocation.containsKey(cacheKeyFinal)) {
            cir.setReturnValue(cacheResourceLocation.get(cacheKeyFinal));
            return;
        }

        Minecraft mc = Minecraft.getMinecraft();

        // 3. Wrap the I/O in try/catch — a missing texture should not crash the render thread
        ResourceLocation dynamicResource;
        try {
            dynamicResource = TexturePacker.getOrCreateInMemoryTexture(
                    templateTexture,
                    cacheKeyFinal,
                    (baseImg) -> {
                        String blockTexPath = getBlockTexturePath(block, metadata, "GroupIronGolem.METAL_GOLEM");
                        try {
                            BufferedImage maskImg = ImageIO.read(
                                    mc.getResourceManager()
                                            .getResource(new ResourceLocation(blockTexPath))
                                            .getInputStream());
                            return TexturePacker.maskTemplateWithPixelSource(
                                    maskImg, baseImg, 9.0F, 1.0f, biomeTint);
                        } catch (IOException e) {
                            // fall back to the template unchanged
                            return baseImg;
                        }
                    }
            );
        } catch (Exception e) {
            // texture pipeline failed — leave the vanilla return value in place
            return;
        }

        if (dynamicResource != null) {
            cir.setReturnValue(dynamicResource);
        }
    }
}