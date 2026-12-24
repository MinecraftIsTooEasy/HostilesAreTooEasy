package vbonedra.hostiles_are_too_easy.mixin.main.entity.zombie.plague;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.GroupZombie;

import java.util.UUID;

import static vbonedra.hostiles_are_too_easy.HostilesAreTooEasyMod.MOD_ID_ACRONYM;
import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.hasCelestialType;

@Mixin(EntityZombie.class)
public abstract class EntityZombieMixin extends EntityMob implements ICelestialType {
    public EntityZombieMixin(World par1World) {
        super(par1World);
    }

    @Unique
    private static final UUID PLAGUE_SPEED_BOOST_UUID = UUID.nameUUIDFromBytes((MOD_ID_ACRONYM + ":plague_zombie_speed").getBytes());
    @Unique
    private static final AttributeModifier PLAGUE_SPEED_BOOST =
            (new AttributeModifier(PLAGUE_SPEED_BOOST_UUID, MOD_ID_ACRONYM + ":plague_zombie_speed", 0.3D, 1)).setSaved(false);
    @Unique
    private Entity previousEntityToAttack;

    @Inject(method = "onUpdate", at = @At("HEAD"))
    public void onUpdate(CallbackInfo ci) {
        if (this.onServer() && this.getHealth() > 0.0F) {
            if (hasCelestialType(this.HATE$getCelestialType(), GroupZombie.PLAGUE.bit())) {
                EntityLivingBase currentTarget = this.getTarget();
                if (this.previousEntityToAttack != currentTarget) {
                    AttributeInstance speedAttribute = this.getEntityAttribute(SharedMonsterAttributes.movementSpeed);
                    if (speedAttribute != null) {
                        speedAttribute.removeModifier(PLAGUE_SPEED_BOOST);
                        if (currentTarget != null && currentTarget.isEntityAlive()) {
                            speedAttribute.applyModifier(PLAGUE_SPEED_BOOST);
                        }
                    }
                }
                this.previousEntityToAttack = currentTarget;
            }
        }
    }

}
