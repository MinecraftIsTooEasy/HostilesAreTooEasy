package vbonedra.hostiles_are_too_easy.util.celestial_type;

import net.minecraft.*;
import net.xiaoyu233.fml.FishModLoader;
import vbonedra.hostiles_are_too_easy.util.celestial_type.entity.IronGolemBlockType;

import java.util.*;
import java.util.function.BiFunction;

public class CelestialData {

    public static int celestialTypeUnset = 0;
    public static int celestialTypeVanilla = 1;
    // NOTE: in case 1 more bit is needed move to its own boolean nbt to track initialization
    public static int celestialSubtypeUnset = 0;
    public static int celestialSubtypeVanilla = -1; // -1 because 1 is already stone.blockId


    // TODO: creepers could sense only nearby players, its too much when 5+ creepers follow player from very depth of caves to the surface caves
    //  + NineChallenges wander-to-position ai task which wont allow creepers to see xray player, but would make them "investigate suspicious location"

    // TODO: once Enderman attacked it never loses aggro

    // TODO: GelatinousCube cant take more than 6 damage, if damage is greater than 6, it follows: 4 + (rt(8 * (damage - 4) + 1) - 1) / 2

    // TODO: blaze's small fireball could be replaced with normal fireball that cant explode spawner


    // NOTE: celestialType - 32 bits each one specific for each celestialType for entity group or entity, 1st bit used to tell if mob has any traits
    // NOTE: celestialSubtype - dynamic type of entity granted based on environment,
    //  represents states like sickness or conversion phase, mainly used to store blockId for mimics.
    //  yea, it better be its own nbt data instead of global subtype for each celestial, but we almost newer need to use more than 1 additional variable

    public record Celestial(byte bit, String langKey) {
        public Celestial(int bit, String langKey) {
            this((byte) bit, langKey);
        }
    }

    public static ArrayList<GroupClass> allGroups = new ArrayList<>();

    public static class GroupClass {
        public List<Celestial> all = new ArrayList<>();
        public Class<? extends EntityLivingBase> entityClass;
        public GroupClass(Class<? extends EntityLivingBase> entityClass) {
            this.entityClass = entityClass;
            allGroups.add(this);
        }
        protected Celestial newCelestial(int bit, String key) {
            Celestial celestial = new Celestial(bit, key);
            all.add(celestial);
            return celestial;
        }
    }

    public static final class GroupSquid extends GroupClass {
        private GroupSquid() { super(EntitySquid.class); }
        public static GroupSquid INSTANCE = new GroupSquid();
        public static Celestial
                GLOW = INSTANCE.newCelestial(1, "entity.squid.glow"),
                KRAKEN = INSTANCE.newCelestial(2, "entity.squid.kraken");
        // Glow - spawns in dark waters, alongside slowness poisons target
        // Kraken - spawns in deep dark waters, large scale, pulls nearby players and animals to itself
    }
    public static final class GroupVillager extends GroupClass {
        private GroupVillager() { super(EntityVillager.class); }
        public static final GroupVillager INSTANCE = new GroupVillager();
        public static final Celestial
                SICK = INSTANCE.newCelestial(1, "entity.villager.sick"),
                BLOOD_CLUMP = INSTANCE.newCelestial(2, "entity.villager.bloodclump");
        // Sick - cant trade or breed, must be cured with golden apple
        // BloodClump - villager turns into blood clump, loses all interactions, scares other villagers which prevents trading, could be cured by enchanted golden apple while has strong regeneration effect
    }
    public static final class GroupWolf extends GroupClass {
        private GroupWolf() { super(EntityWolf.class); }
        public static final GroupWolf INSTANCE = new GroupWolf();
        public static final Celestial
                BEAST = INSTANCE.newCelestial(1, "entity.wolf.beast");
        // Beast
    }
    public static final class GroupHellhound extends GroupClass {
        private GroupHellhound() { super(EntityHellhound.class); }
        public static final GroupHellhound INSTANCE = new GroupHellhound();
        public static final Celestial
                BLOOD_BEAST = INSTANCE.newCelestial(1, "entity.hellhound.bloodbeast");
        // BloodBeast
    }
    public static final class GroupChicken extends GroupClass {
        private GroupChicken() { super(EntityChicken.class); }
        public static final GroupChicken INSTANCE = new GroupChicken();
        public static final Celestial
                WILD = INSTANCE.newCelestial(1, "entity.chicken.wild"),
                HELLSPAWN = INSTANCE.newCelestial(2, "entity.chicken.hellspawn"),
                RESOURCE = INSTANCE.newCelestial(3, "entity.chicken.resource");
        // Wild - uses custom texture, always afraid of players, halved egg laying speed
        // Hellspawn - instead of laying eggs gives birth to small hostiles like silverfishes
        // Resource - instead laying eggs and dropping feathers drops metal nuggets, each one damages it, cant regenerate health, could be cured by shearing
    }
    public static final class GroupSheep extends GroupClass {
        private GroupSheep() { super(EntitySheep.class); }
        public static final GroupSheep INSTANCE = new GroupSheep();
        public static final Celestial
                WILD = INSTANCE.newCelestial(1, "entity.sheep.wild"),
                BLOATED = INSTANCE.newCelestial(2, "entity.sheep.bloated"),
                PARASITE = INSTANCE.newCelestial(3, "entity.sheep.parasite");
        // Wild - uses custom texture, always afraid of players, has 50% chance to not grow wool, when attacked would try to head bash attacker
        // Bloated - flies into the sky when has wool
        // Parasite - full of silverfishes under wool, when dies or gets sheared summons silverfishes, could be cured washing in water
    }
    public static final class GroupPig extends GroupClass {
        private GroupPig() { super(EntityPig.class); }
        public static final GroupPig INSTANCE = new GroupPig();
        public static final Celestial
                WILD = INSTANCE.newCelestial(1, "entity.pig.wild"),
                MAN_PIG = INSTANCE.newCelestial(2, "entity.pig.manpig"),
                GLUTTONY = INSTANCE.newCelestial(3, "entity.pig.gluttony");
        // Wild - uses custom texture, always afraid of players, fights back dealing 1 damage unless has less than 25% health
        // ManPig - turns into player like entity that has pig texture, after some time turns into PigZombie
        // Gluttony - eats small animals, eats all grass, each time it eats entity, it gets bigger, when dies drops additional meat
    }
    public static final class GroupCow extends GroupClass {
        private GroupCow() { super(EntityCow.class); }
        public static final GroupCow INSTANCE = new GroupCow();
        public static final Celestial
                WILD = INSTANCE.newCelestial(1, "entity.cow.wild"),
                MAD = INSTANCE.newCelestial(2, "entity.cow.mad"),
                SPORE = INSTANCE.newCelestial(3, "entity.cow.spore");
        // Wild - uses custom texture, leg kicks and runs away when attacked or milked
        // Mad - would attack anything that approaches it, drops rotten flesh instead of meat, looks sick
        // Spore - spreads mycelium around slowly turning nearby cows into Spore subtype, drops no more than 1 meat, other meat replaced by mushrooms, at some point would turn into Mooshroom
    }
    public static final class GroupMooshroom extends GroupClass {
        private GroupMooshroom() { super(EntityMooshroom.class); }
        public static final GroupMooshroom INSTANCE = new GroupMooshroom();
        public static final Celestial
                WILD = INSTANCE.newCelestial(1, "entity.mooshroom.wild");
        // Wild - uses custom texture, leg kicks attacker when attacked or milked, won't stop attacking until has less than 25% health
    }
    public static final class GroupWither extends GroupClass {
        private GroupWither() { super(EntityWither.class); }
        public static final GroupWither INSTANCE = new GroupWither();
        public static final Celestial
                BLOOD_MOON = INSTANCE.newCelestial(1, "entity.wither.bloodmoon");
        // BloodMoon - wither built in overworld on surface during blood moon, must be killed to enter end and use diamond enchanting table
    }
    public static final class GroupWight extends GroupClass {
        private GroupWight() { super(EntityWight.class); }
        public static final GroupWight INSTANCE = new GroupWight();
        public static final Celestial
                LIEUTENANT = INSTANCE.newCelestial(1, "entity.wight.lieutenant"),
                HERMIT = INSTANCE.newCelestial(2, "entity.wight.hermit");
        // Lieutenant - buffs nearby undead and gives 80% damage shield to nearby wights, wears plate armor and uses swords
        // Hermit - drains xp faster, wears chain armor and uses clubs
    }
    public static final class GroupShadow extends GroupClass {
        private GroupShadow() { super(EntityShadow.class); }
        public static final GroupShadow INSTANCE = new GroupShadow();
        public static final Celestial
                GLOOM = INSTANCE.newCelestial(1, "entity.shadow.gloom"),
                SPECTRAL = INSTANCE.newCelestial(2, "entity.shadow.spectral");
        // Gloom - stats and attack effects based on light level
        // Spectral - phases a few path nodes, transparency based on light level with being fully invisible in darkness
    }
    public static final class GroupWitch extends GroupClass {
        private GroupWitch() { super(EntityWitch.class); }
        public static final GroupWitch INSTANCE = new GroupWitch();
        public static final Celestial
                CRAZY = INSTANCE.newCelestial(1, "entity.witch.crazy"),
                ZOMBIE = INSTANCE.newCelestial(2, "entity.witch.zombie");
        // Crazy - throws potions faster, when dies turns into big vampire bat that flies away, drops potion of disenchanting, summons stronger foes, when summons foes could turn into one of them to blend in
        // Zombie - summons zombies
    }
    public static final class GroupBlaze extends GroupClass {
        private GroupBlaze() { super(EntityBlaze.class); }
        public static final GroupBlaze INSTANCE = new GroupBlaze();
        public static final Celestial
                MELTING = INSTANCE.newCelestial(1, "entity.blaze.melting"),
                PYROMANIAC = INSTANCE.newCelestial(2, "entity.blaze.pyromaniac");
        // Melting - instead of shooting it flies towards player and attacks with no delay
        // Pyromaniac - throws rows of small fireballs
    }
    public static final class GroupEnderman extends GroupClass {
        private GroupEnderman() { super(EntityEnderman.class); }
        public static final GroupEnderman INSTANCE = new GroupEnderman();
        public static final Celestial
                ALBINO = INSTANCE.newCelestial(1, "entity.enderman.albino"),
                VOID = INSTANCE.newCelestial(2, "entity.enderman.void"),
                DELIRIUM = INSTANCE.newCelestial(3, "entity.enderman.delirium");
        // Albino - water doesn't affect it, has higher stats
        // Void - teleports target when attacks or gets attacked
        // Delirium - applies visual debuffs to target and nearby entities
    }
    public static final class GroupInvisibleStalker extends GroupClass {
        private GroupInvisibleStalker() { super(EntityInvisibleStalker.class); }
        public static final GroupInvisibleStalker INSTANCE = new GroupInvisibleStalker();
        public static final Celestial
                MIRROR = INSTANCE.newCelestial(1, "entity.stalker.mirror");
        // Mirror - mirrors targets equipment, wont drop equipment on death
    }
    public static final class GroupFireElemental extends GroupClass {
        private GroupFireElemental() { super(EntityFireElemental.class); }
        public static final GroupFireElemental INSTANCE = new GroupFireElemental();
        public static final Celestial
                STOKED = INSTANCE.newCelestial(1, "entity.fire_elemental.stoked");
        // Stoked - heat spreads fire and evaporates water, could shoot small fireball if target is too far
    }
    public static final class GroupGhoul extends GroupClass {
        private GroupGhoul() { super(EntityGhoul.class); }
        public static final GroupGhoul INSTANCE = new GroupGhoul();
        public static final Celestial
                VAMPIRIC = INSTANCE.newCelestial(1, "entity.ghoul.vampire");
        // Vampire - when attacks heals dealt damage
    }
    public static final class GroupEarthElemental extends GroupClass {
        private GroupEarthElemental() { super(EntityEarthElemental.class); }
        public static final GroupEarthElemental INSTANCE = new GroupEarthElemental();
        public static final Celestial
                MIMIC = INSTANCE.newCelestial(1, "entity.earth_elemental.mimic"),
                SHUFFLE = INSTANCE.newCelestial(2, "entity.earth_elemental.shuffle");
        // Mimic - mimics surrounding blocks
        // Shuffle - when attacked switches type to random block that could be mined with iron tools
    }
    public static final class GroupZombie extends GroupClass {
        private GroupZombie() { super(EntityZombie.class); }
        public static final GroupZombie INSTANCE = new GroupZombie();
        public static final Celestial
                PHASE = INSTANCE.newCelestial(1, "entity.zombie.phase"),
                PLAGUE = INSTANCE.newCelestial(2, "entity.zombie.plague"),
                RIPPER = INSTANCE.newCelestial(3, "entity.zombie.ripper"),
                BRUTE = INSTANCE.newCelestial(4, "entity.zombie.brute"),
                PIGLIN = INSTANCE.newCelestial(5, "entity.zombie.piglin");
        // Phase - dodges attacks; phase spider colored
        // Plague - attacks apply strong poison; has red pimples
        // Ripper - lunges at target with increased damage when airborne; bloody arms and red eyes?
        // Brute - when dies heals back 60% max health and loses 3% max health each second; slightly more saturated Revenant in better armor
        // Piglin - attacks players without golden armor; ZombiePig with fewer wounds
    }
    public static final class GroupCreeper extends GroupClass {
        private GroupCreeper() { super(EntityCreeper.class); }
        public static final GroupCreeper INSTANCE = new GroupCreeper();
        public static final Celestial
                MIMIC = INSTANCE.newCelestial(1, "entity.creeper.mimic"),
                FIRE = INSTANCE.newCelestial(2, "entity.creeper.fire"),
                ELECTRIC = INSTANCE.newCelestial(3, "entity.creeper.electric"),
                LAVA = INSTANCE.newCelestial(4, "entity.creeper.lava"),
                DOOM = INSTANCE.newCelestial(5, "entity.creeper.doom");
        // FlawedMimic - mimics blocks with flaws
        // Fire - spreads fire on explosion
        // Electric - strikes lightnings at nearby target and at nearby creepers
        // Lava - spreads lava on explosion
        // Doom - insanely high blocks explosion
    }
    public static final class GroupSkeleton extends GroupClass {
        private GroupSkeleton() { super(EntitySkeleton.class); }
        public static final GroupSkeleton INSTANCE = new GroupSkeleton();
        public static final Celestial
                WITHERED = INSTANCE.newCelestial(1, "entity.skeleton.withered"),
                BLOATED = INSTANCE.newCelestial(2, "entity.skeleton.bloated");
        // Withered - has wither skeletons traits, drops wither skull rarely
        // Bloated - explodes with bones when killed with hammer-like weapon
    }
    public static final class GroupArachnid extends GroupClass {
        private GroupArachnid() { super(EntityArachnid.class); }
        public static final GroupArachnid INSTANCE = new GroupArachnid();
        public static final Celestial
                BROODMOTHER = INSTANCE.newCelestial(1, "entity.arachnid.broodmother"),
                WARP = INSTANCE.newCelestial(2, "entity.arachnid.warp");
        // Broodmother
        // Warp - teleports nearby entity to its position before teleporting
    }
    public static final class GroupSilverfish extends GroupClass {
        private GroupSilverfish() { super(EntitySilverfish.class); }
        public static final GroupSilverfish INSTANCE = new GroupSilverfish();
        public static final Celestial
                BLOCKFISH = INSTANCE.newCelestial(1, "entity.silverfish.blockfish"),
                FACEHUGGER = INSTANCE.newCelestial(2, "entity.silverfish.facehugger");
        // Blockfish - spawns from broken blocks, usually from ores
        // Facehugger - jumps like spider
    }
    public static final class GroupSnowman extends GroupClass {
        private GroupSnowman() { super(EntitySnowman.class); }
        public static final GroupSnowman INSTANCE = new GroupSnowman();
        public static final Celestial
                BLOCK = INSTANCE.newCelestial(1, "entity.snowman.block");
        // BlockGolem
    }
    public static final class GroupIronGolem extends GroupClass {
        private GroupIronGolem() { super(EntityIronGolem.class); }
        public static final GroupIronGolem INSTANCE = new GroupIronGolem();
        public static final Celestial
                BLOCK = INSTANCE.newCelestial(1, "entity.iron_golem.block");
        // MetalGolem - golems for each metal and some other blocks
    }
    public static final class GroupMagmaCube extends GroupClass {
        private GroupMagmaCube() { super(EntityMagmaCube.class); }
        public static final GroupMagmaCube INSTANCE = new GroupMagmaCube();
        public static final Celestial
                OBSIDIAN = INSTANCE.newCelestial(1, "entity.magma_cube.obsidian"),
                MAGMA = INSTANCE.newCelestial(2, "entity.magma_cube.magma");
        // Obsidian - has high damage resistance in normal state, when touches lava enters heated state, in heated state has no resistance, cools down with time
        // Magma - spreads lava on death, sets close entities on fire
    }
    public static final class GroupGelatinousCube extends GroupClass {
        private GroupGelatinousCube() { super(EntityGelatinousCube.class); }
        public static final GroupGelatinousCube INSTANCE = new GroupGelatinousCube();
        public static final Celestial
                SLUDGE = INSTANCE.newCelestial(1, "entity.gelatinous_cube.sludge");
        // Sludge - looks dirty, large and medium cubes could throw small cubes at target
    }
    public static final class GroupNightwing extends GroupClass {
        private GroupNightwing() { super(EntityNightwing.class); }
        public static final GroupNightwing INSTANCE = new GroupNightwing();
        public static final Celestial
                ECHO = INSTANCE.newCelestial(1, "entity.nightwing.echo");
        // Echo - screeches and spreads information about target to nearby monsters
    }
    public static final class GroupVampireBat extends GroupClass {
        private GroupVampireBat() { super(EntityVampireBat.class); }
        public static final GroupVampireBat INSTANCE = new GroupVampireBat();
        public static final Celestial
                VENOMOUS = INSTANCE.newCelestial(1, "entity.vampire_bat.venomous");
        // Venomous - poison attacks
    }
    public static final class GroupGiantVampireBat extends GroupClass {
        private GroupGiantVampireBat() { super(EntityGiantVampireBat.class); }
        public static final GroupGiantVampireBat INSTANCE = new GroupGiantVampireBat();
        public static final Celestial
                STEALER = INSTANCE.newCelestial(1, "entity.giant_vampire_bat.stealer");
        // Stealer - when attacks steals 1 item from inventory and flies away
    }
    public static final class GroupGhast extends GroupClass {
        private GroupGhast() { super(EntityGhast.class); }
        public static final GroupGhast INSTANCE = new GroupGhast();
        public static final Celestial
                GHOST = INSTANCE.newCelestial(1, "entity.ghast.ghost"),
                CLUSTER = INSTANCE.newCelestial(2, "entity.ghast.cluster"),
                METEOR = INSTANCE.newCelestial(3, "entity.ghast.meteor");
        // Ghost - could enter ghost state making it 75% invisible and immune to ranged attacks beside fireballs
        // Cluster - when dies summons a few ghasts
        // Meteor - shoots rows of fireballs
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
        return celestial.langKey + " ";
    }

    // TODO: this must have hardcode HashMap (for all vanilla entities)
    //  (for modded entities) if we cant find entityClass in such HashMap we compute the way it is rn
    //  (for modded entities) we can conditionally add modded entities into HashMap if its public
    public static GroupClass getCorrespondingGroupClass(Class<? extends EntityLivingBase> entityClass) {
        GroupClass groupClass = null;
        for (GroupClass groupEntity : allGroups) {
            if (groupEntity.entityClass.isAssignableFrom(entityClass)) {
                groupClass = groupEntity;
                break;
            }
        }
        return groupClass;
    }

    /**
     * String sum of all function's returns, calls function(Celestial, celestialSubtype)->String on each Celestial match on celestialType
     */
    public static String onCelestialMatchFunction(int celestialType, int celestialSubtype, GroupClass groupClass,
                                                  BiFunction<Celestial, Integer, String> function
    ) {
        StringBuilder sb = new StringBuilder();
        for (Celestial celestial : groupClass.all) {
            if (hasCelestialType(celestialType, celestial.bit())) {
                sb.append(function.apply(celestial, celestialSubtype));
            }
        }
        return sb.toString();
    }

    public static String getCelestialPrefix(Celestial celestial, int celestialSubtype) {
        if (celestial.equals(GroupIronGolem.BLOCK)) {
            return StatCollector.translateToLocal(IronGolemBlockType.getGolemData(celestialSubtype).langKey());
        }
        return StatCollector.translateToLocal(celestial.langKey);
    }
    public static String getCelestialPrefixWithSpaces(Celestial celestial, int celestialSubtype) {
        return getCelestialPrefix(celestial, celestialSubtype) + " ";
    }

    public static String getNameWithCelestialPrefix(Entity entity, String name) {
        if (name == null || !(entity instanceof ICelestialType)) return name;

        int celestialType = CelestialTracker.getCelestialType(entity);
        if (!hasAnyCelestialTypeSet(celestialType)) return name;
        int celestialSubtype = CelestialTracker.getCelestialSubtype(entity);

        String prefix = "";
        if (FishModLoader.isDevelopmentEnvironment()) prefix += "[" + Integer.toBinaryString(celestialType) + " | " + celestialSubtype + "] ";

        GroupClass groupClass = getCorrespondingGroupClass(entity.getAsEntityLivingBase().getClass());
        if (groupClass != null) prefix += onCelestialMatchFunction(celestialType, celestialSubtype, groupClass, CelestialData::getCelestialPrefixWithSpaces);

        return name.startsWith(prefix) ? name : prefix + name;
    }

}
