package  vbonedra.hostiles_are_too_easy.mixin.main.entity.skeleton.withered;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.GroupSkeleton;

import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.hasCelestialType;

@Mixin(EntitySkeleton.class)
public abstract class EntitySkeletonMixin extends EntityMob implements ICelestialType {
    public EntitySkeletonMixin(World par1World) {
        super(par1World);
    }

    @Inject(method = "dropFewItems", at = @At("RETURN"))
    private void dropFewItems(boolean recently_hit_by_player, DamageSource damage_source, CallbackInfo ci) {
        if (hasCelestialType(this.HATE$getCelestialType(), GroupSkeleton.WITHERED.bit())) {
            int looting = damage_source.getLootingModifier();
            int num_drops = this.rand.nextInt(3 + looting) - 1;
            if (num_drops > 0 && !recently_hit_by_player) {
                num_drops -= this.rand.nextInt(num_drops + 1);
            }

            for(int i = 0; i < num_drops; ++i) {
                this.dropItem(Item.coal.itemID, 1);
            }

            if (recently_hit_by_player &&
                    !this.has_taken_massive_fall_damage &&
                    this.rand.nextInt(this.getBaseChanceOfRareDrop()) < 5 + looting * 2 &&
                    this.rand.nextFloat() <= 0.25 // difference to Wither Skeleton drop
            ) {
                this.dropItemStack(new ItemStack(Item.skull.itemID, 1, 1), 0.0F);
            }

        }
    }

    @Inject(method = "isHarmedByFire", at = @At("RETURN"), cancellable = true)
    private void isHarmedByFire(CallbackInfoReturnable<Boolean> cir) {
        if (hasCelestialType(this.HATE$getCelestialType(), GroupSkeleton.WITHERED.bit())) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "isHarmedByLava", at = @At("RETURN"), cancellable = true)
    private void isHarmedByLava(CallbackInfoReturnable<Boolean> cir) {
        if (hasCelestialType(this.HATE$getCelestialType(), GroupSkeleton.WITHERED.bit())) {
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "attackEntityAsMob", at = @At("RETURN"))
    private void attackEntityAsMob(Entity target, CallbackInfoReturnable<EntityDamageResult> cir) {
        EntityDamageResult result = cir.getReturnValue();
        if (result != null && !result.entityWasDestroyed()) {
            if (hasCelestialType(this.HATE$getCelestialType(), GroupSkeleton.WITHERED.bit())) {
                if (result.entityLostHealth() && target instanceof EntityLivingBase targetLivingBase) {
                    targetLivingBase.addPotionEffect(new PotionEffect(Potion.wither.id, 200));
                }
            }
        }
    }

}
