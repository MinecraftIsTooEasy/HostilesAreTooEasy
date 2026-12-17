package vbonedra.hostiles_are_too_easy.mixin;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.AchievementExtend;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.IronGolemBlockType;

import java.util.List;

import static vbonedra.hostiles_are_too_easy.util.DifficultyMode.get_difficulty_level;
import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.*;

@Mixin(EntityLivingBase.class)
public abstract class EntityLivingBaseMixin extends Entity implements ICelestialType {
    
    public EntityLivingBaseMixin(World par1World) {
        super(par1World);
    }

    // TODO: NineChallenges max health buff implementation
//    @ModifyVariable(method = "setEntityAttribute(Lnet/minecraft/Attribute;D)Lnet/minecraft/AttributeInstance;", at = @At("HEAD"), ordinal = 0, argsOnly = true)
//    private double setEntityAttribute(double value, Attribute attribute) {
//        Object entity = this;
//        int celestialType = this.HATE$getCelestialType();
//
//        if (attribute == SharedMonsterAttributes.maxHealth) {
//            if (entity instanceof EntitySkeleton) {
//                if (hasCelestialType(celestialType, GroupSkeleton.WITHERED.bit())) return value * 2.0D;
//            }
//        }
//
//        return value;
//    }

    // TODO: this must be dynamic aka there must be constructor for Celestial.class which also sets xp multiplier
    @Inject(method = "getExperienceValue()I", at = @At("RETURN"), cancellable = true, remap = false)
    private void getExperienceValue(CallbackInfoReturnable<Integer> cir) {
        Object entity = this;
        int celestialType = this.HATE$getCelestialType();

        if (entity instanceof EntitySkeleton) {
            if (celestialType != celestialTypeVanilla) cir.setReturnValue(cir.getReturnValue() * 2);
        }
        else if (entity instanceof EntityZombie) {
            if (hasCelestialType(celestialType, GroupZombie.PHASE.bit())) cir.setReturnValue(cir.getReturnValue() * 2);
            if (hasCelestialType(celestialType, GroupZombie.PLAGUE.bit())) cir.setReturnValue(cir.getReturnValue() * 2);
        }
        else if (entity instanceof EntityCreeper) {
            if (hasCelestialType(celestialType, GroupCreeper.MIMIC.bit())) cir.setReturnValue(cir.getReturnValue() * 2);
        }
        else if (entity instanceof EntityGhoul) {
            if (hasCelestialType(celestialType, GroupGhoul.VAMPIRIC.bit())) cir.setReturnValue(cir.getReturnValue() * 2);
        }
        else if (entity instanceof EntityShadow) {
            if (hasCelestialType(celestialType, GroupShadow.GLOOM.bit())) cir.setReturnValue(cir.getReturnValue() * 2);
            if (hasCelestialType(celestialType, GroupShadow.SPECTRAL.bit())) cir.setReturnValue(cir.getReturnValue() * 2);
        }
        else if (entity instanceof EntitySquid) {
            if (hasCelestialType(celestialType, GroupSquid.GLOW.bit())) cir.setReturnValue(cir.getReturnValue() * 2);
        }
        else if (entity instanceof EntityInvisibleStalker) {
            if (hasCelestialType(celestialType, GroupInvisibleStalker.MIRROR.bit())) cir.setReturnValue(cir.getReturnValue() * 2);
        }

    }

    @Inject(method = "getNaturalDefense(Lnet/minecraft/DamageSource;)F", at = @At("RETURN"), cancellable = true, remap = false)
    private void getNaturalDefense(DamageSource damage_source, CallbackInfoReturnable<Float> cir) {
        Object entity = this;
        int celestialType = this.HATE$getCelestialType();

        if (entity instanceof EntityIronGolem) {
            if (celestialType >= 0) {
                if (damage_source.bypassesMundaneArmor()) {
                    cir.setReturnValue(cir.getReturnValue() + IronGolemBlockType.getNaturalDefenseForBlockId(celestialType));
                }
            }
        }
        if (entity instanceof EntityGhoul) {
            if (hasCelestialType(celestialType, GroupGhoul.VAMPIRIC.bit())) cir.setReturnValue(cir.getReturnValue() + 4);
        }
        else if (entity instanceof EntitySilverfish) {
            if (celestialType > 0) {
                Block block = Block.getBlock(celestialType);
                if (block != null) {
                    cir.setReturnValue(cir.getReturnValue() + Math.min(0f, block.getBlockHardness(0)));
                }
            }
        }
    }

    @ModifyConstant(method = "onLivingUpdate()V", constant = @Constant(floatValue = 0.1F))
    private float modifyRegenPercentage(float original) {
        Object entity = this;
        int celestialType = this.HATE$getCelestialType();

        if (entity instanceof EntityIronGolem) {
            if (celestialType >= 0) {
                if (IronGolemBlockType.isValidGolemBlock(celestialType)) {
                    return IronGolemBlockType.getRegenPercentageForBlockId(celestialType);
                }
            }
        }

        return original;
    }

    @Inject(method = "attackEntityFrom(Lnet/minecraft/Damage;)Lnet/minecraft/EntityDamageResult;", at = @At("RETURN"))
    private void attackEntityFrom(Damage damage, CallbackInfoReturnable<EntityDamageResult> cir) {
        EntityDamageResult result = cir.getReturnValue();
        if (result != null && result.entityLostHealth() && !result.entityWasDestroyed()) {
            Entity attacker = damage.getResponsibleEntity();
            if (attacker instanceof EntityZombie && attacker instanceof ICelestialType) {
                int celestialType = ((ICelestialType) attacker).HATE$getCelestialType();
                if (hasCelestialType(celestialType, GroupZombie.PLAGUE.bit())) {
                    EntityLivingBase victim = (EntityLivingBase) (Object) this;
                    victim.addPotionEffect(new PotionEffect(Potion.poison.id, 480, 0));
                }
            }
        }
    }

    @Inject(method = "onDeath(Lnet/minecraft/DamageSource;)V", at = @At("HEAD"))
    private void onDeath(DamageSource damageSource, CallbackInfo ci) {
        if (!this.worldObj.isRemote) {
            if ((Object) this instanceof EntityWither) {
                double sqRadius = 16384D;
                List<?> playersNearby = this.worldObj.playerEntities;
                for (Object obj : playersNearby) {
                    if (obj instanceof EntityPlayer player) {
                        double dX = player.posX - this.posX;
                        double dY = player.posY - this.posY;
                        double dZ = player.posZ - this.posZ;
                        if ((dX * dX + dY * dY + dZ * dZ) <= sqRadius) {
                            if (AchievementExtend.killWither != null) {
                                player.addStat(AchievementExtend.killWither, 1);
                            }
                            if (AchievementExtend.legendaryMode != null) {
                                player.addStat(AchievementExtend.legendaryMode, 1);
                            }
                        }
                    }
                }
            }
            if ((Object) this instanceof EntityDragon) {
                double sqRadius = 16384D;
                List<?> playersNearby = this.worldObj.playerEntities;
                for (Object obj : playersNearby) {
                    if (obj instanceof EntityPlayer player) {
                        double dX = player.posX - this.posX;
                        double dY = player.posY - this.posY;
                        double dZ = player.posZ - this.posZ;
                        if ((dX * dX + dY * dY + dZ * dZ) <= sqRadius) {
                            if (AchievementExtend.endgameMode != null) {
                                player.addStat(AchievementExtend.endgameMode, 1);
                            }
                        }
                    }
                }
            }
            if ((Object) this instanceof EntityInvisibleStalker) {
                if (this.HATE$getCelestialType() == GroupInvisibleStalker.MIRROR.bit()) {
                    for (int slot = 0; slot <= 4; slot++) {
                        this.setCurrentItemOrArmor(slot, null);
                    }
                }
            }
        }
    }


}
