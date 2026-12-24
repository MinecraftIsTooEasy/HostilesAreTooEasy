package vbonedra.hostiles_are_too_easy.mixin.main.entity.zombie.plague;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.GroupZombie;

import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.hasCelestialType;

@Mixin(EntityLivingBase.class)
public abstract class EntityLivingBaseMixinPlagueZombieAttack extends Entity implements ICelestialType {
    public EntityLivingBaseMixinPlagueZombieAttack(World par1World) {
        super(par1World);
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

}
