package vbonedra.hostiles_are_too_easy.util.celestial_type;

import net.minecraft.Entity;
import net.minecraft.Minecraft;
import vbonedra.hostiles_are_too_easy.util.celestial_type_old.ICelestialType;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class CelestialTypeTracker {
    public static final Map<Integer, Integer> clientCelestialTypeMap = new HashMap<>();
    public static final Set<Integer> requestedEntities = new HashSet<>();

    public static void receiveCelestialTypeFromServer(int entityId, int type) {
        clientCelestialTypeMap.put(entityId, type);

        Minecraft mc = Minecraft.getMinecraft();

        if (mc == null || mc.theWorld == null || !mc.theWorld.isRemote) return;

        if (mc.theWorld.getEntityByID(entityId) instanceof ICelestialType iCelestialType) {
            iCelestialType.HATE$setCelestialType(type);
        }
    }

    public static void remove(int entityId) {
        clientCelestialTypeMap.remove(entityId);
    }

    public static void clear() { clientCelestialTypeMap.clear(); }


    public static int getCelestialType(Entity entity) {
        if (entity instanceof ICelestialType iCelestialType) {
            int type = iCelestialType.HATE$getCelestialType();
            if (type != CelestialType.Unset) return type;
        }

        if (entity.worldObj != null && entity.worldObj.isRemote) {
            Integer cached = clientCelestialTypeMap.get(entity.entityId);
            if (cached != null) return cached;
        }

        return CelestialType.Unset;
    }
}
