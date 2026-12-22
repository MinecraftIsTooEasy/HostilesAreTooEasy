package vbonedra.hostiles_are_too_easy.util.celestial_type;

import net.minecraft.*;
import net.xiaoyu233.fml.FishModLoader;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialGroup.Celestial;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.*;

public class CelestialData {

    public static int celestialTypeUnset = 0;
    public static int celestialTypeVanilla = 1;
    // NOTE: in case 32nd bit is needed move to its own boolean nbt to track initialization
    public static int celestialSubtypeUnset = 0;
    public static int celestialSubtypeVanilla = -1; // -1 because 1 is already stone.blockId

    // TODO: once Enderman attacked it never loses aggro
    // TODO: GelatinousCube cant take more than 6 damage, if damage is greater than 6, it follows: 4 + (rt(8 * (damage - 4) + 1) - 1) / 2
    // TODO: blaze's small fireball could be replaced with normal fireball that cant explode spawner

    // NOTE:
    //  celestialType - 32 bits (0..31) each one specific for each celestialType for entity group or entity,
    //  0th bit used to tell if mob should have any Celestials initialized.
    // NOTE:
    //  celestialSubtype - dynamic type of entity granted based on environment,
    //  represents states like sickness or conversion phase, mainly used to store blockId for mimics.
    //  yea, such states better be their own nbt data instead of global subtype, shared among all Celestials,
    //  but we never need to use more than 1 additional variable.

    /** Call once during mod init so every group registers itself. */
    public static void bootstrapGroups() {
        Object[] groups = {
                GroupSquid.INSTANCE,
                GroupVillager.INSTANCE,
                GroupWolf.INSTANCE,
                GroupHellhound.INSTANCE,
                GroupChicken.INSTANCE,
                GroupSheep.INSTANCE,
                GroupPig.INSTANCE,
                GroupCow.INSTANCE,
                GroupMooshroom.INSTANCE,
                GroupWither.INSTANCE,
                GroupWight.INSTANCE,
                GroupShadow.INSTANCE,
                GroupWitch.INSTANCE,
                GroupBlaze.INSTANCE,
                GroupEnderman.INSTANCE,
                GroupInvisibleStalker.INSTANCE,
                GroupFireElemental.INSTANCE,
                GroupEarthElemental.INSTANCE,
                GroupZombie.INSTANCE,
                GroupCreeper.INSTANCE,
                GroupSkeleton.INSTANCE,
                GroupArachnid.INSTANCE,
                GroupSilverfish.INSTANCE,
                GroupSnowman.INSTANCE,
                GroupIronGolem.INSTANCE,
                GroupMagmaCube.INSTANCE,
                GroupGelatinousCube.INSTANCE,
                GroupNightwing.INSTANCE,
                GroupVampireBat.INSTANCE,
                GroupGiantVampireBat.INSTANCE,
                GroupGhast.INSTANCE,
                GroupGhoul.INSTANCE,
        };
    }

    public static boolean hasCelestialType(int type, byte target) {
        return (type & (1 << target)) != 0;
    }
    public static boolean hasAnyCelestialTypeSet(int type) {
        return (type & ~1) != 0;
    }
    public static boolean hasAnyCelestialSubtypeSet(int celestialSubtype) {
        return celestialSubtype != celestialSubtypeUnset && celestialSubtype != celestialSubtypeVanilla;
    }
    public static int addCelestialType(int type, byte target) {
        return type | (1 << target);
    }

    public static String getCelestialKey(Celestial celestial, int celestialSubtype) {
        return celestial.langKey() + " ";
    }

    // TODO: this must have hardcode HashMap (for all vanilla entities)
    //  (for modded entities) if we cant find entityClass in such HashMap we compute the way it is rn
    //  (for modded entities) we can conditionally add modded entities into HashMap if its public
    public static CelestialGroup getCorrespondingCelestialGroup(Class<? extends EntityLivingBase> entityClass) {
        CelestialGroup best = null;
        for (CelestialGroup group : CelestialGroup.allGroups) {
            if (!group.entityClass.isAssignableFrom(entityClass)) continue;
            // the most specific class wins, whatever the registration order
            if (best == null || best.entityClass.isAssignableFrom(group.entityClass)) best = group;
        }
        return best;
    }

    @FunctionalInterface
    public interface OnMatchFunction {
        String apply(Celestial celestial, int celestialSubtype);
    }
    public static OnMatchFunction getCelestialPrefix = (Celestial celestial, int celestialSubtype) -> {
        if (celestial.equals(GroupIronGolem.BLOCK)) {
            return StatCollector.translateToLocal(IronGolemBlockType.getGolemData(celestialSubtype).langKey());
        }
        return StatCollector.translateToLocal(celestial.langKey());
    };
    public static OnMatchFunction getCelestialPrefixWithSpaces = (Celestial c, int s) -> getCelestialPrefix.apply(c, s) + " ";
    public static OnMatchFunction getCelestialPrefixWithUnderscores = (Celestial c, int s) -> getCelestialPrefix.apply(c, s) + "_";

    /**
     * String sum of all function's returns, calls function(Celestial, celestialSubtype)->String on each Celestial match on celestialType
     */
    public static String onCelestialMatchFunction(int celestialType, int celestialSubtype, CelestialGroup celestialGroup, OnMatchFunction function) {
        StringBuilder sb = new StringBuilder();
        for (Celestial celestial : celestialGroup.all) {
            if (hasCelestialType(celestialType, celestial.bit())) {
                sb.append(function.apply(celestial, celestialSubtype));
            }
        }
        return sb.toString();
    }

    public static String getNameWithCelestialPrefix(Entity entity, String name) {
        if (name == null || !(entity instanceof ICelestialType)) return name;

        int celestialType = CelestialTracker.getCelestialType(entity);
        if (!hasAnyCelestialTypeSet(celestialType)) return name;
        int celestialSubtype = CelestialTracker.getCelestialSubtype(entity);

        String prefix = "";
        if (FishModLoader.isDevelopmentEnvironment()) prefix += "[" + Integer.toBinaryString(celestialType) + " | " + celestialSubtype + "] ";

        CelestialGroup celestialGroup = getCorrespondingCelestialGroup(entity.getAsEntityLivingBase().getClass());
        if (celestialGroup != null) prefix += onCelestialMatchFunction(celestialType, celestialSubtype, celestialGroup, getCelestialPrefixWithSpaces);

        return name.startsWith(prefix) ? name : prefix + name;
    }
}
