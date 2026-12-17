package vbonedra.hostiles_are_too_easy.util.celestial_type;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import net.minecraft.Entity;
import net.minecraft.Minecraft;

public class CelestialTracker {
    public static final Int2IntOpenHashMap clientCelestialTypeMap = new Int2IntOpenHashMap();
    public static final Int2IntOpenHashMap clientCelestialSubtypeMap = new Int2IntOpenHashMap();

    public static void receiveCelestialTypeFromServer(int entityId, int type) {
        clientCelestialTypeMap.put(entityId, type);

        Minecraft mc = Minecraft.getMinecraft();

        if (mc == null || mc.theWorld == null || !mc.theWorld.isRemote) return;

        if (mc.theWorld.getEntityByID(entityId) instanceof ICelestialType iCelestialType) {
            iCelestialType.HATE$setCelestialType(type);
        }
    }
    public static void receiveCelestialSubtypeFromServer(int entityId, int type) {
        clientCelestialSubtypeMap.put(entityId, type);

        Minecraft mc = Minecraft.getMinecraft();

        if (mc == null || mc.theWorld == null || !mc.theWorld.isRemote) return;

        if (mc.theWorld.getEntityByID(entityId) instanceof ICelestialType iCelestialType) {
            iCelestialType.HATE$setCelestialSubtype(type);
        }
    }

    public static void removeCelestialType(int entityId) {
        clientCelestialTypeMap.remove(entityId);
    }
    public static void removeCelestialSubtype(int entityId) {
        clientCelestialSubtypeMap.remove(entityId);
    }
    public static void remove(int entityId) {
        removeCelestialType(entityId);
        removeCelestialSubtype(entityId);
    }

    public static void clearCelestialType() {
        clientCelestialTypeMap.clear();
    }
    public static void clearCelestialSubtype() {
        clientCelestialSubtypeMap.clear();
    }
    public static void clear() {
        clearCelestialType();
        clearCelestialSubtype();
    }

    public static int getCelestialType(Entity entity) {
        if (entity instanceof ICelestialType iCelestialType) {
            int type = iCelestialType.HATE$getCelestialType();
            if (type != CelestialData.celestialTypeUnset) return type;
        }

        if (entity.worldObj != null && entity.worldObj.isRemote) {
            int cached = clientCelestialTypeMap.get(entity.entityId);
            if (cached != 0) return cached;
        }

        return CelestialData.celestialTypeUnset;
    }

    public static int getCelestialSubtype(Entity entity) {
        if (entity instanceof ICelestialType iCelestialType) {
            int type = iCelestialType.HATE$getCelestialSubtype();
            if (type != CelestialData.celestialSubtypeUnset) return type;
        }
        if (entity.worldObj != null && entity.worldObj.isRemote) {
            int cached = clientCelestialSubtypeMap.get(entity.entityId);
            if (cached != 0) return cached;
        }
        return CelestialData.celestialSubtypeUnset;
    }

}
