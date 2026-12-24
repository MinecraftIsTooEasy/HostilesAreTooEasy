package vbonedra.hostiles_are_too_easy.register;

import huix.glacier.api.entrypoint.IGameRegistry;
import vbonedra.achievement_lib.core.tab.TabRegistry;
import vbonedra.hostiles_are_too_easy.achievement_lib.TabHATEWorldDifficultyMode;

import static vbonedra.hostiles_are_too_easy.achievement_lib.HATEAchievementList.registerAchievements;

public class HostilesAreTooEasyRegistryInit implements IGameRegistry {
    @Override
    public void onGameRegistry() {
        registerAchievements();
        TabRegistry.register(TabHATEWorldDifficultyMode.class);
    }
}
