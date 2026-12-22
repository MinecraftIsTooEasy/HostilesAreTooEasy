package vbonedra.hostiles_are_too_easy.mixin.entity;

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
            // prevents log false-spam when SPECTRAL teleports around
            cir.setReturnValue(hasCelestialType(this.HATE$getCelestialType(), GroupShadow.SPECTRAL.bit()));
        }
    }

    @Inject(method = "attackEntityAsMob", at = @At("RETURN"))
    public void attackEntityAsMob(Entity target, CallbackInfoReturnable<EntityDamageResult> cir) {
        EntityDamageResult result = cir.getReturnValue();
        if (result == null) return;

        int celestialType = this.HATE$getCelestialType();
        if (hasCelestialType(celestialType, GroupShadow.GLOOM.bit())) {
            // attacked entity gets wither, nausea and blindness based on brightness
            if (result.entityLostHealth() && target instanceof EntityLivingBase livingTarget) {
                int lightLevel = this.worldObj.getBlockLightValue(
                        MathHelper.floor_double(this.posX),
                        MathHelper.floor_double(this.posY),
                        MathHelper.floor_double(this.posZ)
                );

                livingTarget.addPotionEffect(new PotionEffect(Potion.wither.id, (int) (((9 - lightLevel) / 9.0F) * 200.0F), 0));

                if (lightLevel < 7) {
                    livingTarget.addPotionEffect(new PotionEffect(Potion.confusion.id, 200, 0));
                    if (lightLevel == 0) {
                        livingTarget.addPotionEffect(new PotionEffect(Potion.blindness.id, 100, 0));
                    }
                }
            }
        }
    }

    @Inject(method = "onLivingUpdate", at = @At("HEAD"))
    public void onLivingUpdate(CallbackInfo ci) {
        if (this.onServer()) {
            int celestialType = this.HATE$getCelestialType();
            if (hasCelestialType(celestialType, GroupShadow.GLOOM.bit())) {
                // faster and stronger in darkness
                int lightLevel = this.worldObj.getBlockLightValue(
                        MathHelper.floor_double(this.posX),
                        MathHelper.floor_double(this.posY),
                        MathHelper.floor_double(this.posZ)
                );

                float lightFactor = (9 - lightLevel) / 9.0F;

                float speedModifier = 0.23F + (lightFactor * 0.12F);
                float damageModifier = 5.0F + (lightFactor * 5.0F);

                this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setAttribute(speedModifier);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setAttribute(damageModifier);
            }
            if (hasCelestialType(celestialType, GroupShadow.SPECTRAL.bit())) {
                // skips a few path nodes to target entity
                if (this.onServer() && this.getHealth() > 0.0F) {
                    int ticks_existed_with_offset = this.getTicksExistedWithOffset();
                    if ((this.getTarget() != null) && ticks_existed_with_offset % 10 == 0 && this.rand.nextInt(3) == 0) {
                        PathEntity path = this.worldObj.getPathEntityToEntity(this, this.getTarget(),
                                32.0F,
                                true,
                                false,
                                this.avoidsPathingThroughWater(),
                                true
                        );
                        if (path != null && !path.isFinished()) {
                            int n = path.getNumRemainingPathPoints();
                            if (n > 1) {
                                int path_index_advancement = MathHelper.clamp_int(this.rand.nextInt(n), 1, 4);
                                PathPoint path_point = path.getPathPointFromCurrentIndex(path_index_advancement);
                                // TODO: scan path points from furthest to nearest and teleport to 1st one with 0 light
                                if (path_point.distanceSqTo(this) > 3.0F &&
                                        HelperPhaseSpiderLogic.tryTeleportTo(
                                                this,
                                                path_point.xCoord + 0.5D,
                                                path_point.yCoord + 0.0D,
                                                path_point.zCoord + 0.5D,
                                                EnumParticle.smoke,
                                                "random.fizz", 0.65F, 0.8F,
                                                "mob.ghast.fireball", 0.55F, 0.8F
                                        )
                                ) {
                                    path.setCurrentPathIndex(path.getCurrentPathIndex() + path_index_advancement - 1);
                                }
                            }
                        }
                    }
                }
            }
        }
    }


}
