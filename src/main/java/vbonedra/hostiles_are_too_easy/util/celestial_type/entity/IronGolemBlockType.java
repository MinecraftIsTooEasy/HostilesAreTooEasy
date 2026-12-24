package vbonedra.hostiles_are_too_easy.util.celestial_type.entity;

import net.minecraft.Block;
import net.minecraft.EnumEquipmentMaterial;
import net.minecraft.Item;

import java.util.HashMap;
import java.util.Map;

public class IronGolemBlockType {

    public record GolemBlockData(
            EnumEquipmentMaterial material,
            String langKey,
            Item matchingNugget,
            boolean isSilver,
            boolean isMagic,
            float regenPercentage
    ) {
        public GolemBlockData(EnumEquipmentMaterial material, String langKey, Item matchingNugget, boolean isSilver, boolean isMagic) {
            this(material, langKey, matchingNugget, isSilver, isMagic, 0.05F);
        }

        public GolemBlockData(EnumEquipmentMaterial material, String langKey, Item matchingNugget) {
            this(material, langKey, matchingNugget, false, false);
        }

        public GolemBlockData setSilverAspect() {
            return new GolemBlockData(this.material, this.langKey, this.matchingNugget, true, this.isMagic, this.regenPercentage);
        }

        public GolemBlockData setMagicAspect() {
            return new GolemBlockData(this.material, this.langKey, this.matchingNugget, this.isSilver, true, this.regenPercentage);
        }

        public GolemBlockData setCustomRegen(float multiplier) {
            return new GolemBlockData(this.material, this.langKey, this.matchingNugget, this.isSilver, this.isMagic, this.regenPercentage * multiplier);
        }
    }

    public static final Map<Integer, GolemBlockData> golemDataMap = new HashMap<>();

    private static final GolemBlockData DEFAULT_DATA = new GolemBlockData(
            EnumEquipmentMaterial.iron, "entity.iron_golem.block.iron", Item.redstone
    );

    static {
        golemDataMap.put(
                Block.blockCopper.blockID, new GolemBlockData(
                        EnumEquipmentMaterial.copper, "entity.iron_golem.block.copper", Item.copperNugget
                ).setCustomRegen(0.5F));
        golemDataMap.put(
                Block.blockSilver.blockID, new GolemBlockData(
                        EnumEquipmentMaterial.silver, "entity.iron_golem.block.silver", Item.silverNugget
                ).setSilverAspect());

        golemDataMap.put(
                Block.blockGold.blockID, new GolemBlockData(
                        EnumEquipmentMaterial.gold, "entity.iron_golem.block.gold", Item.goldNugget
                ).setMagicAspect().setCustomRegen(3.0F));

        golemDataMap.put(Block.blockIron.blockID, DEFAULT_DATA);
        golemDataMap.put(
                Block.blockAncientMetal.blockID, new GolemBlockData(
                        EnumEquipmentMaterial.ancient_metal, "entity.iron_golem.block.ancient_metal", Item.ancientMetalNugget
                ));

        golemDataMap.put(
                Block.blockMithril.blockID, new GolemBlockData(
                        EnumEquipmentMaterial.mithril, "entity.iron_golem.block.mithril", Item.mithrilNugget
                ).setMagicAspect().setCustomRegen(2.0F));

        golemDataMap.put(
                Block.blockAdamantium.blockID, new GolemBlockData(
                        EnumEquipmentMaterial.adamantium, "entity.iron_golem.block.adamantium", Item.adamantiumNugget
                ).setCustomRegen(0.5F));

        golemDataMap.put(
                Block.blockNetherQuartz.blockID, new GolemBlockData(
                        EnumEquipmentMaterial.quartz, "entity.iron_golem.block.quartz", Item.shardNetherQuartz
                ).setMagicAspect().setCustomRegen(1.5F));
        golemDataMap.put(
                Block.blockEmerald.blockID, new GolemBlockData(
                        EnumEquipmentMaterial.emerald, "entity.iron_golem.block.emerald", Item.shardEmerald
                ).setMagicAspect());
        golemDataMap.put(
                Block.blockDiamond.blockID, new GolemBlockData(
                        EnumEquipmentMaterial.diamond, "entity.iron_golem.block.diamond", Item.shardDiamond
                ).setMagicAspect());
    }


    public static GolemBlockData getGolemData(int blockId) {
        GolemBlockData data = golemDataMap.get(blockId);
        return data != null ? data : DEFAULT_DATA;
    }

    public static float getDurabilityForBlockId(int blockId) {
        return getMaterialForBlockId(blockId).durability;
    }

    public static float getMaxHealthForBlockId(int blockId) {
        return (float) (24 * Math.sqrt(getDurabilityForBlockId(blockId)));
    }

    public static float getNaturalDefenseForBlockId(int blockId) {
        return (float) Math.cbrt(getDurabilityForBlockId(blockId));
    }

    public static float getBaseDamageForBlockId(int blockId) {
        float durability = getDurabilityForBlockId(blockId);
        return (float) (4F * Math.cbrt(durability));
    }

    public static int getExperienceForBlockId(int blockId) {
        float durability = getDurabilityForBlockId(blockId);
        return (int) Math.sqrt((durability * durability * durability));
    }

    public static Item getItemForBlockId(int blockId) {
        return getGolemData(blockId).matchingNugget;
    }

    public static EnumEquipmentMaterial getMaterialForBlockId(int blockId) {
        return getGolemData(blockId).material;
    }

    public static boolean isValidGolemBlock(int blockId) {
        return golemDataMap.containsKey(blockId);
    }

    public static boolean isSilverAspectForBlockId(int blockId) {
        return getGolemData(blockId).isSilver;
    }

    public static boolean isMagicAspectForBlockId(int blockId) {
        return getGolemData(blockId).isMagic;
    }

    public static float getRegenPercentageForBlockId(int blockId) {
        return getGolemData(blockId).regenPercentage;
    }
}
