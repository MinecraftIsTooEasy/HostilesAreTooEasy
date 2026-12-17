package vbonedra.hostiles_are_too_easy.network;

import moddedmite.rustedironcore.network.Network;
import net.minecraft.Entity;
import vbonedra.hostiles_are_too_easy.util.celestial_type.CelestialTypeTracker;

import static vbonedra.hostiles_are_too_easy.util.celestial_type_old.CelestialTypeDataOLD.celestialTypeVanilla;

public class CelestialTypeGetter {

    public static int getCelestialType(Entity entity) {
        if (entity == null || entity.worldObj == null) {
            return celestialTypeVanilla;
        }

        int entityId = entity.entityId;
        Integer cachedType = CelestialTypeTracker.clientCelestialTypeMap.get(entityId);
        if (cachedType != null) {
            return cachedType;
        }
        if (entity.worldObj.isRemote && !CelestialTypeTracker.requestedEntities.contains(entityId)) {
            Network.sendToServer(new C2SRequestCelestialType(entityId));
            CelestialTypeTracker.requestedEntities.add(entityId);
        }
        return celestialTypeVanilla;
    }
}
