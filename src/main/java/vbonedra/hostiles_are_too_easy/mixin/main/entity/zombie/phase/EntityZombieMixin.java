package vbonedra.hostiles_are_too_easy.mixin.main.entity.zombie.phase;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vbonedra.hostiles_are_too_easy.util.HelperPhaseSpiderLogic;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.GroupZombie;

import static vbonedra.hostiles_are_too_easy.HostilesAreTooEasyMod.MOD_ID_ACRONYM;
import static vbonedra.hostiles_are_too_easy.util.DifficultyMode.get_difficulty_level;
import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.hasCelestialType;

@Mixin(EntityZombie.class)
public abstract class EntityZombieMixin extends EntityMob implements ICelestialType {
    public EntityZombieMixin(World par1World) {
        super(par1World);
    }

    // NOTE: later on this might be rewritten into IEvasionEntity or something like that
    @Unique
    private int num_evasions;
    @Unique
    private int max_num_evasions;
    @Unique
    private boolean evasion_initialized;

    @Inject(method = "isAIEnabled", at = @At("RETURN"), cancellable = true)
    protected void isAIEnabled(CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValue() == false) {
            cir.setReturnValue(hasCelestialType(this.HATE$getCelestialType(), GroupZombie.PHASE.bit()));
        }
    }

    @Inject(method = "onUpdate", at = @At("HEAD"))
    public void onUpdate(CallbackInfo ci) {
        if (this.onServer() && this.getHealth() > 0.0F) {
            if (hasCelestialType(this.HATE$getCelestialType(), GroupZombie.PHASE.bit())) {
                if (!this.evasion_initialized) {
                    int difficulty = get_difficulty_level(this.getWorld());
                    this.max_num_evasions = this.rand.nextInt(3 + difficulty) + 2;
                    this.num_evasions = this.rand.nextInt(this.max_num_evasions);
                }

                if (this.num_evasions < this.max_num_evasions && this.getTicksExistedWithOffset() % 200 == 0) {
                    ++this.num_evasions;
                }
            }
        }
    }

    @Inject(method = "attackEntityFrom", at = @At("HEAD"), cancellable = true)
    public void attackEntityFrom(Damage damage, CallbackInfoReturnable<EntityDamageResult> cir) {
        if (hasCelestialType(this.HATE$getCelestialType(), GroupZombie.PHASE.bit())) {
            boolean can_evade = !damage.isFallDamage() && !damage.isFireDamage() && !damage.isPoison();

            if (can_evade && this.num_evasions > 0) {
                --this.num_evasions;
                Entity entity = damage.getImmediateEntity();
                if (entity == null) {
                    entity = damage.getResponsibleEntity();
                }

                if (HelperPhaseSpiderLogic.tryTeleportAwayFrom(
                        this,
                        entity,
                        3.0F,
                        EnumParticle.runegate,
                        "mob.endermen.portal", 1.0F, 1.0F,
                        "", 0.0F, 0.0F
                )) {
                    cir.setReturnValue(null);
                    cir.cancel();
                }
            }
        }
    }

    @Inject(method = "writeEntityToNBT(Lnet/minecraft/NBTTagCompound;)V", at = @At("RETURN"))
    private void writeEntityToNBT(NBTTagCompound par1NBTTagCompound, CallbackInfo ci) {
        par1NBTTagCompound.setInteger(MOD_ID_ACRONYM + ":PHASE.num_evasions", this.num_evasions);
        par1NBTTagCompound.setInteger(MOD_ID_ACRONYM + ":PHASE.max_num_evasions", this.max_num_evasions);
        par1NBTTagCompound.setBoolean(MOD_ID_ACRONYM + ":PHASE.evasion_initialized", this.evasion_initialized);
    }

    @Inject(method = "readEntityFromNBT(Lnet/minecraft/NBTTagCompound;)V", at = @At("RETURN"))
    private void readEntityFromNBT(NBTTagCompound par1NBTTagCompound, CallbackInfo ci) {
        if (par1NBTTagCompound.hasKey(MOD_ID_ACRONYM + ":PHASE.num_evasions")) {
            this.num_evasions = par1NBTTagCompound.getInteger(MOD_ID_ACRONYM + ":PHASE.num_evasions");
        }
        if (par1NBTTagCompound.hasKey(MOD_ID_ACRONYM + ":PHASE.max_num_evasions")) {
            this.max_num_evasions = par1NBTTagCompound.getInteger(MOD_ID_ACRONYM + ":PHASE.max_num_evasions");
        }
        if (par1NBTTagCompound.hasKey(MOD_ID_ACRONYM + ":PHASE.evasion_initialized")) {
            this.evasion_initialized = par1NBTTagCompound.getBoolean(MOD_ID_ACRONYM + ":PHASE.evasion_initialized");
        }
    }

}
