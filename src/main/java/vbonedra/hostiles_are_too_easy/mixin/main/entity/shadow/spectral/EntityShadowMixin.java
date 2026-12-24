package vbonedra.hostiles_are_too_easy.mixin.main.entity.shadow.spectral;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.HelperPhaseSpiderLogic;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.GroupShadow;

import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.hasCelestialType;

@Mixin(EntityShadow.class)
public abstract class EntityShadowMixin extends EntityMob implements ICelestialType {
    public EntityShadowMixin(World world) {
        super(world);
    }

    @Inject(method = "isAIEnabled", at = @At("RETURN"), cancellable = true)
    protected void isAIEnabled(CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValue() == false) {
            cir.setReturnValue(hasCelestialType(this.HATE$getCelestialType(), GroupShadow.SPECTRAL.bit()));
        }
    }

    @Inject(method = "onLivingUpdate", at = @At("HEAD"))
    public void onLivingUpdate(CallbackInfo ci) {
        if (this.onServer()) {
            int celestialType = this.HATE$getCelestialType();
            if (hasCelestialType(celestialType, GroupShadow.SPECTRAL.bit())) {
                // skips a few path nodes to target entity
                if (this.onServer()
                        && this.getHealth() > 0.0F
                        && (this.hasPath() || this.getTarget() != null)
                        && this.getTicksExistedWithOffset() % 10 == 0
                        && this.rand.nextInt(3) == 0) {
                    PathEntity path = this.hasPath()
                            ? this.getPathToEntity()
                            : this.worldObj.getPathEntityToEntity(
                            this,
                            this.getTarget(),
                            32.0F,
                            true,
                            false,
                            this.avoidsPathingThroughWater(),
                            true
                    );
                    if (path != null && !path.isFinished()) {
                        int remainingPathPoints = path.getNumRemainingPathPoints();
                        if (remainingPathPoints > 1) {
                            int maxPathIndex = Math.min(remainingPathPoints - 1, 4);
                            int teleportationPathIndex = -1;
                            // search for furthest point in darkness not too close to target
                            for (int i = maxPathIndex; i >= 1; i--) {
                                PathPoint pathPoint = path.getPathPointFromCurrentIndex(i);
                                if (this.worldObj.getBlockLightValue(pathPoint.xCoord, pathPoint.yCoord, pathPoint.zCoord) == 0) {
                                    if (this.getTarget() != null &&
                                            this.getTarget().getDistance(pathPoint.xCoord, pathPoint.yCoord, pathPoint.zCoord) > 3) {
                                        teleportationPathIndex = i;
                                        break;
                                    }
                                }
                            }
                            if (teleportationPathIndex != -1) {
                                PathPoint pathPoint = path.getPathPointFromCurrentIndex(teleportationPathIndex);
                                if (pathPoint.distanceSqTo(this) > 3
                                        && HelperPhaseSpiderLogic.tryTeleportTo(
                                        this,
                                        pathPoint.xCoord + 0.5D,
                                        pathPoint.yCoord + 0.0D,
                                        pathPoint.zCoord + 0.5D,
                                        EnumParticle.largesmoke,
                                        "random.fizz", 0.65F, 0.8F,
                                        "mob.ghast.fireball", 0.55F, 0.8F
                                )) {
                                    if (this.hasPath())
                                        path.setCurrentPathIndex(path.getCurrentPathIndex() + teleportationPathIndex - 1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }


}
