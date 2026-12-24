package vbonedra.hostiles_are_too_easy.achievement_lib;

import net.minecraft.Achievement;
import net.minecraft.AchievementList;
import net.minecraft.Item;
import net.minecraft.ItemGelatinousSphere;
import vbonedra.achievement_lib.core.AchievementExtended;
import vbonedra.achievement_lib.core.std.default_tab.RenderBackgroundDefault;
import vbonedra.achievement_lib.core.std.default_tab.TabStandard;
import vbonedra.achievement_lib.core.std.layout.legacy.RenderLayoutLegacy;

import static vbonedra.hostiles_are_too_easy.HostilesAreTooEasyMod.MOD_ID_ACRONYM;

public class TabHATEWorldDifficultyMode extends TabStandard {

    public static final String NAME = MOD_ID_ACRONYM + ":difficulty_mode";

    public TabHATEWorldDifficultyMode() {
        super(NAME, "achievement.tab.world_difficulty.title",
                Item.slimeBall.getIconFromSubtype(ItemGelatinousSphere.GREEN),
                new RenderBackgroundDefault(), new RenderLayoutLegacy());

        addAchievement(new AchievementExtended(
                HATEAchievementList.normalMode,
                HATEAchievementList.normalMode.displayColumn,
                HATEAchievementList.normalMode.displayRow
        ));
        addAchievementRecursive(HATEAchievementList.normalMode);
    }

    private void addAchievementRecursive(Achievement achievement) {
        addAchievement(new AchievementExtended(achievement, achievement.displayColumn, achievement.displayRow));
        for (Object entry : AchievementList.achievementList) {
            Achievement achievementN = (Achievement) entry;
            if (achievementN.parentAchievement == achievement) {
                addAchievementRecursive(achievementN);
            }
        }
    }

}
