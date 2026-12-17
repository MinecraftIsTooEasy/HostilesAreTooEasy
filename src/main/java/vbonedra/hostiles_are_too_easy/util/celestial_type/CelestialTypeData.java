package vbonedra.hostiles_are_too_easy.util.celestial_type;

import net.minecraft.Entity;
import net.minecraft.EntityLivingBase;
import net.minecraft.StatCollector;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class CelestialTypeData {

    public static final Map<Byte, String> langKeyMap = new HashMap<>();
    public static final Map<Byte, Integer> colorMap = new HashMap<>();

    private static byte initCelestialType(int id, String langKey, int color, String prefixColor) {
        return initCelestialType((byte) id, langKey, color, prefixColor);
    }
    private static byte initCelestialType(byte id, String langKey, int color, String prefixColor) {
        langKeyMap.put(id, langKey);
        colorMap.put(id, color);
        return id;
    }

    public static final float spawnChance = 0.1F;

    public static int celestialTypeUnset = 0;
    public static int celestialTypeVanilla = 1;
    // NOTE: in case 1 more bit is needed move to its own boolean nbt to track initialization
    public static int celestialSubtypeUnset = 0;
    public static int celestialSubtypeVanilla = -1;


    // TODO: maybe add celestialTypeData which stores bit position as byte and prefix used, would remove hardcoding on getPrefix, though would make it harder to write celestialTypes

    // TODO: creepers could sense only nearby players, its too much when 5+ creepers follow player from very depth of caves to the surface caves

    // TODO: once Enderman attacked it never loses aggro

    // TODO: GelatinousCube cant take more than 6 damage, if damage is greater than 6, it follows: 4 + (rt(8 * (damage - 4) + 1) - 1) / 2

    // TODO: blaze's small fireball could be replaced with fireball that cant explode spawner


    // NOTE: celestialType - 32 bits each one specific for each celestialType for entity group or entity, 1st bit used to tell if mob has any traits
    // NOTE: celestialType written as - celestialType_GROUPNAME_ENTITYNAME_TYPE for entity specific or celestialType_GROUPNAME_TYPE for whole group
    // NOTE: celestialSubtype - dynamic type of entity granted based on environment, represents states like sickness or conversion phase, mainly used to store blockId for mimics

    private record Celestial(byte bit, String langKey) {

        public Celestial(int bit, String langKey) {
            this((byte) bit, langKey);
        }

        public int mask() {
            return 1 << bit;
        }

    }

    public static final class Squid {
        static final Celestial
                GLOW = new Celestial(1, "entity.squid.glow"),
                KRAKEN = new Celestial(2, "entity.squid.kraken");
        // Glow - spawns in dark waters, alongside slowness poisons target
        // Kraken - spawns in deep dark waters, large scale, pulls nearby players and animals to itself
    }
    public static final class Villager {
        static final Celestial
                SICK = new Celestial(1, "entity.villager.sick"),
                BLOOD_CLUMP = new Celestial(2, "entity.villager.bloodclump");
        // Sick - cant trade or breed, must be cured with golden apple
        // BloodClump - villager turns into blood clump, loses all interactions, scares other villagers which prevents trading, could be cured by enchanted golden apple while has strong regeneration effect
    }
    public static final class Wolf {
        static final Celestial
                BEAST = new Celestial(1, "entity.wolf.beast");
        // Beast
    }
    public static final class Hellhound {
        static final Celestial
                BLOOD_BEAST = new Celestial(1, "entity.hellhound.bloodbeast");
        // BloodBeast
    }
    public static final class Chicken {
        static final Celestial
                WILD = new Celestial(1, "entity.chicken.wild"),
                HELLSPAWN = new Celestial(2, "entity.chicken.hellspawn"),
                RESOURCE = new Celestial(3, "entity.chicken.resource");
        // Wild - uses custom texture, always afraid of players, halved egg laying speed
        // Hellspawn - instead of laying eggs gives birth to small hostiles like silverfishes
        // Resource - instead laying eggs and dropping feathers drops metal nuggets, each one damages it, cant regenerate health, could be cured by shearing
    }
    public static final class Sheep {
        static final Celestial
                WILD = new Celestial(1, "entity.sheep.wild"),
                BLOATED = new Celestial(2, "entity.sheep.bloated"),
                PARASITE = new Celestial(3, "entity.sheep.parasite");
        // Wild - uses custom texture, always afraid of players, has 50% chance to not grow wool, when attacked would try to head bash attacker
        // Bloated - flies into the sky when has wool
        // Parasite - full of silverfishes under wool, when dies or gets sheared summons silverfishes, could be cured washing in water
    }
    public static final class Pig {
        static final Celestial
                WILD = new Celestial(1, "entity.pig.wild"),
                MAN_PIG = new Celestial(2, "entity.pig.manpig"),
                GLUTTONY = new Celestial(3, "entity.pig.gluttony");
        // Wild - uses custom texture, always afraid of players, fights back dealing 1 damage unless has less than 25% health
        // ManPig - turns into player like entity that has pig texture, after some time turns into PigZombie
        // Gluttony - eats small animals, eats all grass, each time it eats entity, it gets bigger, when dies drops additional meat
    }
    public static final class Cow {
        static final Celestial
                WILD = new Celestial(1, "entity.cow.wild"),
                MAD = new Celestial(2, "entity.cow.mad"),
                SPORE = new Celestial(3, "entity.cow.spore");
        // Wild - uses custom texture, leg kicks and runs away when attacked or milked
        // Mad - would attack anything that approaches it, drops rotten flesh instead of meat, looks sick
        // Spore - spreads mycelium around slowly turning nearby cows into Spore subtype, drops no more than 1 meat, other meat replaced by mushrooms, at some point would turn into Mooshroom
    }
    public static final class Mooshroom {
        static final Celestial
                WILD = new Celestial(1, "entity.mooshroom.wild");
        // Wild - uses custom texture, leg kicks attacker when attacked or milked, won't stop attacking until has less than 25% health
    }
    public static final class Wither {
        static final Celestial
                BLOOD_MOON = new Celestial(1, "entity.wither.bloodmoon");
        // BloodMoon - wither built in overworld on surface during blood moon, must be killed to enter end and use diamond enchanting table
    }
    public static final class Wight {
        static final Celestial
                LIEUTENANT = new Celestial(1, "entity.wight.lieutenant"),
                HERMIT = new Celestial(2, "entity.wight.hermit");
        // Lieutenant - buffs nearby undead and gives 80% damage shield to nearby wights, wears plate armor and uses swords
        // Hermit - drains xp faster, wears chain armor and uses clubs
    }
    public static final class Shadow {
        static final Celestial
                GLOOM = new Celestial(1, "entity.shadow.gloom"),
                SPECTRAL = new Celestial(2, "entity.shadow.spectral");
        // Gloom - stats and attack effects based on light level
        // Spectral - phases a few path nodes, transparency based on light level with being fully invisible in darkness
    }
    public static final class Witch {
        static final Celestial
                CRAZY = new Celestial(1, "entity.witch.crazy"),
                ZOMBIE = new Celestial(2, "entity.witch.zombie");
        // Crazy - throws potions faster, when dies turns into big vampire bat that flies away, drops potion of disenchanting, summons stronger foes, when summons foes could turn into one of them to blend in
        // Zombie - summons zombies
    }
    public static final class Blaze {
        static final Celestial
                MELTING = new Celestial(1, "entity.blaze.melting"),
                PYROMANIAC = new Celestial(2, "entity.blaze.pyromaniac");
        // Melting - instead of shooting it flies towards player and attacks with no delay
        // Pyromaniac - throws rows of small fireballs
    }
    public static final class Enderman {
        static final Celestial
                ALBINO = new Celestial(1, "entity.enderman.albino"),
                VOID = new Celestial(2, "entity.enderman.void"),
                DELIRIUM = new Celestial(3, "entity.enderman.delirium");
        // Albino - water doesn't affect it, has higher stats
        // Void - teleports target when attacks or gets attacked
        // Delirium - applies visual debuffs to target and nearby entities
    }
    public static final class InvisibleStalker {
        static final Celestial
                MIRROR = new Celestial(1, "entity.stalker.mirror");
        // Mirror - mirrors targets equipment, wont drop equipment on death
    }
    public static final class FireElemental {
        static final Celestial
                STOKED = new Celestial(1, "entity.fire_elemental.stoked");
        // Stoked - heat spreads fire and evaporates water, could shoot small fireball if target is too far
    }
    public static final class Ghoul {
        static final Celestial
                VAMPIRIC = new Celestial(1, "entity.ghoul.vampire");
        // Vampire - when attacks heals dealt damage
    }
    public static final class EarthElemental {
        static final Celestial
                MIMIC = new Celestial(1, "entity.earth_elemental.mimic"),
                SHUFFLE = new Celestial(2, "entity.earth_elemental.shuffle");
        // Mimic - mimics surrounding blocks
        // Shuffle - when attacked switches type to random block that could be mined with iron tools
    }
    public static final class Zombie {
        static final Celestial
                PHASE = new Celestial(1, "entity.zombie.phase"),
                PLAGUE = new Celestial(2, "entity.zombie.plague"),
                RIPPER = new Celestial(3, "entity.zombie.ripper"),
                BRUTE = new Celestial(4, "entity.zombie.brute"),
                PIGLIN = new Celestial(5, "entity.zombie.piglin");
        // Phase - dodges attacks; phase spider colored
        // Plague - attacks apply strong poison; has red pimples
        // Ripper - lunges at target with increased damage when airborne;
        // Brute - when dies heals back 60% max health and loses 3% max health each second; Revenant in better armor
        // Piglin - attacks players without golden armor; ZombiePig with fewer wounds
    }
    public static final class Creeper {
        static final Celestial
                MIMIC = new Celestial(1, "entity.creeper.mimic"),
                FIRE = new Celestial(2, "entity.creeper.fire"),
                ELECTRIC = new Celestial(3, "entity.creeper.electric"),
                LAVA = new Celestial(4, "entity.creeper.lava"),
                DOOM = new Celestial(5, "entity.creeper.doom");
        // FlawedMimic - mimics blocks with flaws
        // Fire - spreads fire on explosion
        // Electric - strikes lightnings at nearby target and at nearby creepers
        // Lava - spreads lava on explosion
        // Doom - insanely high blocks explosion
    }
    public static final class Skeleton {
        static final Celestial
                WITHERED = new Celestial(1, "entity.skeleton.withered"),
                BLOATED = new Celestial(2, "entity.skeleton.bloated");
        // Withered - has wither skeletons traits, drops wither skull rarely
        // Bloated - explodes with bones when killed with hammer-like weapon
    }
    public static final class Arachnid {
        static final Celestial
                BROODMOTHER = new Celestial(1, "entity.arachnid.broodmother"),
                WARP = new Celestial(2, "entity.arachnid.warp");
        // Broodmother
        // Warp - teleports nearby entity to its position before teleporting
    }
    public static final class Silverfish {
        static final Celestial
                BLOCKFISH = new Celestial(1, "entity.silverfish.blockfish"),
                FACEHUGGER = new Celestial(2, "entity.silverfish.facehugger");
        // Blockfish - spawns from broken blocks, usually from ores
        // Facehugger - jumps like spider
    }
    public static final class Snowman {
        static final Celestial
                BLOCK_GOLEM = new Celestial(1, "entity.snowman.blockgolem");
        // BlockGolem
    }
    public static final class IronGolem {
        static final Celestial
                METAL_GOLEM = new Celestial(1, "entity.iron_golem.metalgolem");
        // MetalGolem - golems for each metal
    }
    public static final class MagmaCube {
        static final Celestial
                OBSIDIAN = new Celestial(1, "entity.magma_cube.obsidian"),
                MAGMA = new Celestial(2, "entity.magma_cube.magma");
        // Obsidian - has high damage resistance in normal state, when touches lava enters heated state, in heated state has no resistance, cools down with time
        // Magma - spreads lava on death, sets close entities on fire
    }
    public static final class GelatinousCube {
        static final Celestial
                SLUDGE = new Celestial(1, "entity.gelatinous_cube.sludge");
        // Sludge - looks dirty, large and medium cubes could throw small cubes at target
    }
    public static final class Nightwing {
        static final Celestial
                ECHO = new Celestial(1, "entity.nightwing.echo");
        // Echo - screeches and spreads information about target to nearby monsters
    }
    public static final class VampireBat {
        static final Celestial
                VENOMOUS = new Celestial(1, "entity.vampire_bat.venomous");
        // Venomous - poison attacks
    }
    public static final class GiantVampireBat {
        static final Celestial
                STEALER = new Celestial(1, "entity.giant_vampire_bat.stealer");
        // Stealer - when attacks steals 1 item from inventory and flies away
    }
    public static final class Ghast {
        static final Celestial
                GHOST = new Celestial(1, "entity.ghast.ghost"),
                CLUSTER = new Celestial(2, "entity.ghast.cluster"),
                METEOR = new Celestial(3, "entity.ghast.meteor");
        // Ghost - could enter ghost state making it 75% invisible and immune to ranged attacks beside fireballs
        // Cluster - when dies summons a few ghasts
        // Meteor - shoots rows of fireballs
    }


    public static boolean hasCelestialType(int celestialType, byte celestialTypeTarget) {
        return (celestialType & (1 << celestialTypeTarget)) != 0;
    }
    public static boolean hasAnyCelestialType(int celestialType) {
        return (celestialType & 1) != 0;
    }
    public static int addCelestialType(int celestialType, byte celestialTypeTarget) {
        return celestialType | (1 << celestialTypeTarget);
    }


    public static String getPrefix(byte type) {
        if (!hasAnyCelestialType(type)) return "";
        String key = langKeyMap.get(type);
        if (key == null || key.isEmpty()) return "";

        return StatCollector.translateToLocal(key);

    }

    public static String getNameWithPrefix(Entity entity, String name) {
        if (name == null || !(entity instanceof EntityLivingBase)) return name;

        int celestialType = CelestialTypeTracker.getCelestialType(entity);
        if (!CelestialTypeData.hasAnyCelestialType(celestialType)) return name;

        return name+"FINISHME!";
//        String prefix = CelestialTypeData.getPrefix(celestialType);
//        if (prefix.isEmpty() || name.startsWith(prefix)) return name;
//        return prefix + name;
    }

}
