package vbonedra.hostiles_are_too_easy.mixin.main.entity;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.IronGolemBlockType;

import static vbonedra.hostiles_are_too_easy.util.celestial_type.entity.GroupIronGolem.BLOCK;

@Mixin(EntityIronGolem.class)
public abstract class EntityIronGolemMixin extends EntityGolem implements ICelestialType {
    public EntityIronGolemMixin(World par1World) {
        super(par1World);
    }

    @Shadow
    private int attackTimer;

    // it's fine to do it like this, since we set celestialType for BLOCK golems before they tick even once
    @Inject(method = "applyEntityAttributes()V", at = @At("RETURN"))
    private void applyEntityAttributes(CallbackInfo ci) {
        int celestialType = CelestialTracker.getCelestialType(this);
        if (CelestialData.hasCelestialType(celestialType, BLOCK.bit())) {
            int celestialSubtype = CelestialTracker.getCelestialSubtype(this);
            double calculatedHealth = IronGolemBlockType.getMaxHealthForBlockId(celestialSubtype);
            this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setAttribute(calculatedHealth);
            this.setHealth((float) calculatedHealth);
        }
    }

    @Inject(method = "attackEntityAsMob(Lnet/minecraft/Entity;)Lnet/minecraft/EntityDamageResult;", at = @At("HEAD"), cancellable = true)
    private void attackEntityAsMob(Entity target, CallbackInfoReturnable<EntityDamageResult> cir) {
        int celestialType = CelestialTracker.getCelestialType(this);
        if (CelestialData.hasCelestialType(celestialType, BLOCK.bit())) {
            int celestialSubtype = CelestialTracker.getCelestialSubtype(this);
            this.attackTimer = 10;
            this.worldObj.setEntityState(this, EnumEntityState.golem_throw);

            DamageSource damageSource = DamageSource.causeMobDamage(this);

            if (IronGolemBlockType.isSilverAspectForBlockId(celestialSubtype)) damageSource.setSilverAspect();
            if (IronGolemBlockType.isMagicAspectForBlockId(celestialSubtype)) damageSource.setMagicAspect();

            Damage damage = new Damage(damageSource, IronGolemBlockType.getBaseDamageForBlockId(celestialSubtype));

            EntityDamageResult result = target.attackEntityFrom(damage);
            if (result == null) {
                cir.setReturnValue(null);
                return;
            }

            if (result.entityWasKnockedBack()) {
                target.motionY += 0.4D;
            }

            this.playSound("mob.irongolem.throw", 1.0F, 1.0F);
            cir.setReturnValue(result);
        }
    }

    @Inject(method = "dropFewItems(ZLnet/minecraft/DamageSource;)V", at = @At("HEAD"), cancellable = true)
    private void dropFewItems(boolean recently_hit_by_player, DamageSource damage_source, CallbackInfo ci) {
        int celestialType = CelestialTracker.getCelestialType(this);
        if (CelestialData.hasCelestialType(celestialType, BLOCK.bit())) {
            ci.cancel();
            int celestialSubtype = CelestialTracker.getCelestialSubtype(this);

            int num_drops = this.rand.nextInt(3);

            for (int i = 0; i < num_drops; ++i) {
                this.dropItem(Block.plantRed.blockID, 1);
            }

            if (recently_hit_by_player && !this.has_taken_massive_fall_damage) {
                num_drops = 3 + this.rand.nextInt(3 + damage_source.getLootingModifier());

                for (int i = 0; i < num_drops; ++i) {
                    this.dropItem(IronGolemBlockType.getItemForBlockId(celestialSubtype), 1);
                }
            }
        }
    }


    @Inject(method = "getExperienceValue()I", at = @At("RETURN"), cancellable = true)
    private void getExperienceValue(CallbackInfoReturnable<Integer> cir) {
        int celestialType = CelestialTracker.getCelestialType(this);
        if (CelestialData.hasCelestialType(celestialType, BLOCK.bit())) {
            int celestialSubtype = CelestialTracker.getCelestialSubtype(this);
            cir.setReturnValue(cir.getReturnValue() + IronGolemBlockType.getExperienceForBlockId(celestialSubtype));
        }
    }

}
