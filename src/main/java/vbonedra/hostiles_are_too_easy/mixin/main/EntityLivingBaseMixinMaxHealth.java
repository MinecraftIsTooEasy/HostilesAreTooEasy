package vbonedra.hostiles_are_too_easy.mixin.main;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.HATENBT;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTracker;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;

@Mixin(EntityLivingBase.class)
public abstract class EntityLivingBaseMixinMaxHealth extends Entity implements ICelestialType {
    public EntityLivingBaseMixinMaxHealth(World par1World) {
        super(par1World);
    }

    @Unique
    private boolean loadedFromNbt = false;
    @Unique
    private boolean spawnHealApplied = false;

    @Inject(method = "getMaxHealth", at = @At("RETURN"), cancellable = true)
    private void getMaxHealth(CallbackInfoReturnable<Float> cir) {
        int celestialType = CelestialTracker.getCelestialType(this);
        if (!CelestialData.hasAnyCelestialTypeSet(celestialType)) return;

        EntityLivingBase entityLivingBase = (EntityLivingBase) (Object) this;
        CelestialGroup celestialGroup = CelestialData.getCorrespondingCelestialGroup(entityLivingBase.getClass());
        if (celestialGroup == null) return;

        int celestialSubtype = CelestialTracker.getCelestialSubtype(this);

        float multiplier = CelestialData.getSummedMaxHealthMultiplier(celestialType, celestialSubtype, celestialGroup);

        cir.setReturnValue(cir.getReturnValueF() * multiplier);
    }

    @Inject(method = "writeEntityToNBT", at = @At("RETURN"))
    private void writeEntityToNBT(NBTTagCompound par1NBTTagCompound, CallbackInfo ci) {
        int celestialType = CelestialTracker.getCelestialType(this);
        if (!CelestialData.hasAnyCelestialTypeSet(celestialType)) return;
        EntityLivingBase entityLivingBase = (EntityLivingBase) (Object) this;
        par1NBTTagCompound.setFloat(HATENBT.MAX_HEALTH_MULTIPLIED, entityLivingBase.getMaxHealth());
    }

    @Inject(method = "readEntityFromNBT", at = @At("HEAD"))
    private void readEntityFromNBT(NBTTagCompound par1NBTTagCompound, CallbackInfo ci) {
        this.loadedFromNbt = true;
    }

    @Inject(method = "readEntityFromNBT", at = @At("RETURN"))
    private void readEntityFromNBT_RestoreHealth(NBTTagCompound par1NBTTagCompound, CallbackInfo ci) {
        if (!par1NBTTagCompound.hasKey("HealF") || !par1NBTTagCompound.hasKey(HATENBT.MAX_HEALTH_MULTIPLIED)) return;

        float savedMaxHealth = par1NBTTagCompound.getFloat(HATENBT.MAX_HEALTH_MULTIPLIED);
        if (savedMaxHealth <= 0.0F) return;

        EntityLivingBase self = (EntityLivingBase) (Object) this;
        float healthRatio = Math.max(0.0F, Math.min(1.0F, par1NBTTagCompound.getFloat("HealF") / savedMaxHealth));
        self.setHealth(healthRatio * self.getMaxHealth(), false, null);
    }

    @Inject(method = "onEntityUpdate", at = @At("HEAD"))
    private void onEntityUpdate_SpawnHeal(CallbackInfo ci) {
        if (this.spawnHealApplied) return;
        if (this.worldObj == null || this.worldObj.isRemote) return;

        int celestialType = CelestialTracker.getCelestialType(this);
        EntityLivingBase entityLivingBase = (EntityLivingBase) (Object) this;

        if (!CelestialData.hasAnyCelestialTypeSet(celestialType)) return;
        this.spawnHealApplied = true;
        if (this.loadedFromNbt) return;

        float maxHealth = entityLivingBase.getMaxHealth();
        float baseMaxHealth = (float) entityLivingBase.getEntityAttribute(SharedMonsterAttributes.maxHealth).getAttributeValue();

        if (maxHealth > baseMaxHealth && entityLivingBase.getHealth() < maxHealth) {
            entityLivingBase.setHealth(maxHealth, false, null);
        }
    }

}