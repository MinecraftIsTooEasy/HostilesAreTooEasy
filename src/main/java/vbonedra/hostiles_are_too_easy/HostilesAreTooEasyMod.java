package  vbonedra.hostiles_are_too_easy;

import vbonedra.hostiles_are_too_easy.event.HATEEventRIC;
import net.fabricmc.api.ModInitializer;

import net.xiaoyu233.fml.ModResourceManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import vbonedra.hostiles_are_too_easy.network.HATENetwork;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialData;

public class HostilesAreTooEasyMod implements ModInitializer {
    public static final String MOD_ID = "hostiles_are_too_easy";
    public static final String MOD_ID_ACRONYM = "hate";
    public static final String MOD_NAME = "HostilesAreTooEasy";

    public static final Logger HATE_LOGGER = LogManager.getLogger(MOD_NAME);

    @Override
    public void onInitialize() {
        HATE_LOGGER.info("Zombies are Too Easy! Creepers are Too Easy! Phase Spiders are Too Easy! Too Easy! Too Easy! Too Easy!");
        HATENetwork.init();
        ModResourceManager.addResourcePackDomain(MOD_ID);

//        CelestialData.bootstrapGroups();

        HATEEventRIC.register();
    }
}
