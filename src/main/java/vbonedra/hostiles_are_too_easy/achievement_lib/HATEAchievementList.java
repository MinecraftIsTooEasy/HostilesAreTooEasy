package vbonedra.hostiles_are_too_easy.achievement_lib;

import net.minecraft.*;
import net.xiaoyu233.fml.reload.utils.IdUtil;

import static vbonedra.achievement_lib.util.AchievementRegisterHelper.replaceAchievementItemStack;

public class HATEAchievementList {
    // TODO: add achievements for new content, e.g. encounterWitheredSkeleton - when player attacks withered skeleton.
    //  "issue is, idk where to put those, since vanilla map is already bloated" - and so they've thought, and so they've done
    public static Achievement spawnWither;
    public static Achievement killWither;
    public static Achievement normalMode;
    public static Achievement hardMode;
    public static Achievement extremeMode;
    public static Achievement legendaryMode;
    public static Achievement endgameMode;

    public static void registerAchievements() {
        spawnWither = new Achievement(
                IdUtil.getNextAchievementID(),
                "spawnWither",
                1, 16,
                Block.slowSand,
                AchievementList.blazeRod
        ).registerAchievement();
        killWither = new Achievement(
                IdUtil.getNextAchievementID(),
                "killWither",
                3, 16,
                Item.netherStar,
                spawnWither
        ).setSpecial().registerAchievement();

        // difficulty_mode
        normalMode = new Achievement(
                IdUtil.getNextAchievementID(),
                "normalMode",
                -4, 0,
                Item.slimeBall,
                null
        ).setIndependent().setSpecial().registerAchievement();
        hardMode = new Achievement(
                IdUtil.getNextAchievementID(),
                "hardMode",
                -2, 0,
                Item.slimeBall,
                normalMode
        ).setSpecial().registerAchievement();
        extremeMode = new Achievement(
                IdUtil.getNextAchievementID(),
                "extremeMode",
                0, 0,
                Item.slimeBall,
                hardMode
        ).setSpecial().registerAchievement();
        legendaryMode = new Achievement(
                IdUtil.getNextAchievementID(),
                "legendaryMode",
                2, 0,
                Item.slimeBall,
                extremeMode
        ).setSpecial().registerAchievement();
        endgameMode = new Achievement(
                IdUtil.getNextAchievementID(),
                "endgameMode",
                4, 0,
                Item.slimeBall,
                legendaryMode
        ).setSpecial().registerAchievement();

        replaceAchievementItemStack(spawnWither, new ItemStack(Item.skull, 1, 1));
        replaceAchievementItemStack(normalMode, new ItemStack(Item.slimeBall, 1, ItemGelatinousSphere.GREEN));
        replaceAchievementItemStack(hardMode, new ItemStack(Item.slimeBall, 1, ItemGelatinousSphere.OCHRE));
        replaceAchievementItemStack(extremeMode, new ItemStack(Item.slimeBall, 1, ItemGelatinousSphere.CRIMSON));
        replaceAchievementItemStack(legendaryMode, new ItemStack(Item.slimeBall, 1, ItemGelatinousSphere.GRAY));
        replaceAchievementItemStack(endgameMode, new ItemStack(Item.slimeBall, 1, ItemGelatinousSphere.BLACK));
    }

}
