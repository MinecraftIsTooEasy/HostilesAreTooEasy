package vbonedra.hostiles_are_too_easy.network;

import moddedmite.rustedironcore.network.Network;
import net.minecraft.Entity;
import vbonedra.hostiles_are_too_easy.util.celestial_type_old.CelestialSubtypeCache;

import static vbonedra.hostiles_are_too_easy.util.celestial_type_old.CelestialTypeDataOLD.celestialSubtypeVanilla;

public class CelestialSubtypeGetter {

    public static int getCelestialSubtype(Entity entity) {
        if (entity == null || entity.worldObj == null) {
            return celestialSubtypeVanilla;
        }

        int entityId = entity.entityId;
        Integer cachedSubtype = CelestialSubtypeCache.clientCelestialSubtypeMap.get(entityId);
        if (cachedSubtype != null) {
            return cachedSubtype;
        }
        if (entity.worldObj.isRemote && !CelestialSubtypeCache.requestedEntities.contains(entityId)) {
            Network.sendToServer(new C2SRequestCelestialSubtype(entityId));
            CelestialSubtypeCache.requestedEntities.add(entityId);
        }
        return celestialSubtypeVanilla;
    }
}
