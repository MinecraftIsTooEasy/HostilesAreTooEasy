package vbonedra.hostiles_are_too_easy.mixin.main;

import net.minecraft.*;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vbonedra.hostiles_are_too_easy.util.HATENBT;
import vbonedra.hostiles_are_too_easy.util.celestial_type.ICelestialType;
import vbonedra.hostiles_are_too_easy.util.celestial_type.IGiantHitboxHelper;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.*;

import static vbonedra.hostiles_are_too_easy.util.DifficultyMode.get_difficulty_level;
import static vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData.*;

@Mixin(EntityLivingBase.class)
public abstract class EntityLivingBaseMixinInitializeCelestial extends Entity implements ICelestialType, IGiantHitboxHelper {

    @Unique private int celestialType = celestialTypeUnset;

    @Override public int HATE$getCelestialType() {
        return this.celestialType;
    }
    @Override public void HATE$setCelestialType(int type) {
        this.celestialType = type;
    }
    @Unique private int celestialSubtype = celestialSubtypeUnset;
    @Override public int HATE$getCelestialSubtype() {
        return this.celestialSubtype;
    }
    @Override public void HATE$setCelestialSubtype(int type) {
        this.celestialSubtype = type;
    }

    public EntityLivingBaseMixinInitializeCelestial(World world) {
        super(world);
    }

    @Inject(method = "onEntityUpdate()V", at = @At("HEAD"))
    private void onEntityUpdate_CelestialTypeInit(CallbackInfo ci) {
        if (this.HATE$getCelestialType() != celestialTypeUnset) return;

        this.HATE$setCelestialType(celestialTypeVanilla);

        Object entity = this;
        World world = this.worldObj;

        if (world == null || world.isWorldClient()
                || (Object) this instanceof EntityPlayer
                || (Object) this instanceof EntityDragon
                || (Object) this instanceof EntityWither
        ) return;

        int difficulty = get_difficulty_level(world);
        boolean isLoaded = world.getChunkProvider().chunkExists(this.getChunkPosX(), this.getChunkPosZ());
        double chanceLurkers = isLoaded && world.canBlockSeeTheSky(this.getBlockPosX(), this.getBlockPosY(), this.getBlockPosZ()) ? 0.05 : world.isOverworld() ? 0.1 : 0.2;

        int celestialTypePlanned = this.HATE$getCelestialType();
        int celestialSubtypePlanned = this.HATE$getCelestialSubtype();


        if (entity instanceof EntityArachnid) {
            if (entity instanceof EntityPhaseSpider) {
                if (true || this.rand.nextFloat() < difficulty * chanceLurkers * 0.5) {
                    celestialTypePlanned = addCelestialType(celestialTypePlanned, GroupArachnid.WARP.bit());
                }
            }
        }
        else if (entity instanceof EntityCreeper) {
//                    if (entity.getClass().getSimpleName().equals("EntityCreeper")) {
//                        if (this.rand.nextFloat() < difficulty * 0.2) {
//                            this.HATE$setCelestialType(GroupCreeper_Fire);
//                        }
//                    }
            if (this.rand.nextFloat() < difficulty * 0.2) {
                celestialTypePlanned = addCelestialType(celestialTypePlanned, GroupCreeper.MIMIC.bit());
            }
        }
        else if (entity instanceof EntitySkeleton entitySkeleton) {
            if (this.rand.nextFloat() < (difficulty - (world.isOverworld() ? 1 : 0)) * chanceLurkers) {
                if (entitySkeleton.getSkeletonType() != 1) {
                    celestialTypePlanned = addCelestialType(celestialTypePlanned, GroupSkeleton.WITHERED.bit());
                }
            }
        }
        else if (entity instanceof EntityZombie) {
            if (this.rand.nextFloat() < (difficulty + 1) * chanceLurkers * 0.5) {
                celestialTypePlanned = addCelestialType(celestialTypePlanned, GroupZombie.PHASE.bit());
            }
            if (this.rand.nextFloat() < difficulty * chanceLurkers) {
                celestialTypePlanned = addCelestialType(celestialTypePlanned, GroupZombie.PLAGUE.bit());
                celestialSubtypePlanned = (byte) this.rand.nextInt(256);
            }
        }
        else if (entity instanceof EntityGhoul) {
            if (this.rand.nextFloat() < (difficulty + 1) * chanceLurkers) {
                celestialTypePlanned = addCelestialType(celestialTypePlanned, GroupGhoul.VAMPIRIC.bit());
            }
        }
        else if (entity instanceof EntityShadow) {
            if (this.rand.nextFloat() < (difficulty + 1) * 0.1) {
                celestialTypePlanned = addCelestialType(celestialTypePlanned, GroupShadow.GLOOM.bit());
            }
            if (this.rand.nextFloat() < difficulty * 0.1) {
                celestialTypePlanned = addCelestialType(celestialTypePlanned, GroupShadow.SPECTRAL.bit());
            }
        }
        else if (entity instanceof EntitySquid) {
            if (this.rand.nextFloat() < (difficulty + 1) * 0.1) {
                celestialTypePlanned = addCelestialType(celestialTypePlanned, GroupSquid.GLOW.bit());
            }
        }
        else if (entity instanceof EntityInvisibleStalker) {
            if (entity.getClass().getSimpleName().equals("EntityInvisibleStalker")) {
                if (this.rand.nextFloat() < difficulty * 0.05) {
                    celestialTypePlanned = addCelestialType(celestialTypePlanned, GroupInvisibleStalker.MIRROR.bit());
                }
            }
        }

        HATE$setCelestialType(celestialTypePlanned);
        HATE$setCelestialSubtype(celestialSubtypePlanned);


    }

    @Inject(method = "writeEntityToNBT", at = @At("RETURN"))
    private void writeEntityToNBT(NBTTagCompound par1NBTTagCompound, CallbackInfo ci) {
        par1NBTTagCompound.setInteger(HATENBT.CELESTIAL_TYPE, this.HATE$getCelestialType());
        par1NBTTagCompound.setInteger(HATENBT.CELESTIAL_SUBTYPE, this.celestialSubtype);
    }

    @Inject(method = "readEntityFromNBT", at = @At("RETURN"))
    private void readEntityFromNBT(NBTTagCompound par1NBTTagCompound, CallbackInfo ci) {
        if (par1NBTTagCompound.hasKey(HATENBT.CELESTIAL_TYPE)) {
            this.HATE$setCelestialType(par1NBTTagCompound.getInteger(HATENBT.CELESTIAL_TYPE));
        }
        if (par1NBTTagCompound.hasKey(HATENBT.CELESTIAL_SUBTYPE)) {
            this.HATE$setCelestialSubtype(par1NBTTagCompound.getInteger(HATENBT.CELESTIAL_SUBTYPE));
        }
    }

    // TODO: GroupSquid.KRAKEN
//    @Inject(method = "onEntityUpdate", at = @At("HEAD"))
//    private void onEntityUpdate_UpdateGiantHitbox(CallbackInfo ci) {
//        if (!isChallengeEnabled(Challenge.HOSTILE_CHAMPIONS)) return;
//
//        if (this.worldObj == null || this.worldObj.isWorldServer()) return;
//
//        if (this.celestialType != Celestial.Giant && !CelestialTypeCache.clientCelestialTypeMap.containsKey(this.entityId)) return;
//
//        if (CelestialTracker.getCelestialType(this) != Celestial.Giant) return;
//
//        float naturalWidth = this.HATE$getNaturalWidth();
//
//        if (naturalWidth <= 0) {
//            this.HATE$refreshGiantHitbox();
//            return;
//        }
//
//        float scale = Celestial.championGiantScale;
//        float expectedWidth = naturalWidth * scale;
//        float expectedHeight = this.HATE$getNaturalHeight() * scale;
//
//        if (Math.abs(this.width - expectedWidth) > 1.0E-4F || Math.abs(this.height - expectedHeight) > 1.0E-4F) {
//            this.HATE$refreshGiantHitbox();
//        }
//    }

    @Unique private boolean hasSpaceToSpawnGiant() {
        EntityLivingBase entityLivingBase = this.getAsEntityLivingBase();
        World world = entityLivingBase.worldObj;
        if (world == null) return false;
        int cx = entityLivingBase.getChunkPosX(), cz = entityLivingBase.getChunkPosZ();
        if (!world.getChunkProvider().chunkExists(cx, cz)) return false;
        if (!world.getChunkProvider().chunkExists(cx - 1, cz - 1)) return false;
        if (!world.getChunkProvider().chunkExists(cx + 1, cz + 1)) return false;

        double scale = 2D;
        double halfW = entityLivingBase.width * 0.5 * scale + 0.1;
        double h = entityLivingBase.height * scale + 0.1;
        AxisAlignedBB box = AxisAlignedBB.getAABBPool().getAABB(
                entityLivingBase.posX - halfW, entityLivingBase.posY,
                entityLivingBase.posZ - halfW,
                entityLivingBase.posX + halfW,
                entityLivingBase.posY + h,
                entityLivingBase.posZ + halfW
        );
        return world.getCollidingBoundingBoxes(entityLivingBase, box).isEmpty();
    }

}