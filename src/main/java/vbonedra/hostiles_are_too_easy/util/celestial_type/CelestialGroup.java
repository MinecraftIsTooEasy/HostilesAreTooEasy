package vbonedra.hostiles_are_too_easy.util.celestial_type;

import net.minecraft.EntityLivingBase;

import java.util.ArrayList;
import java.util.List;

/**
 * There must never be unique Celestial for children of any if CelestialGroup.entityClass.
 * It all must be stored inside of original CelestialGroup and branch on initialization.
 * Yes, such approach leaves us with unnecessary checks for, for example EntityZombie having Celestial which is applied only for EntityPigZombie, but it's fine.
 */
public class CelestialGroup {

    public record Celestial(byte bit, String langKey) {
        public Celestial(int bit, String langKey) {
            this((byte) bit, langKey);
        }
    }

    public static final ArrayList<CelestialGroup> allGroups = new ArrayList<>();

    public final List<Celestial> all = new ArrayList<>();
    public final Class<? extends EntityLivingBase> entityClass;
    protected int lastBit = 0;

    public CelestialGroup(Class<? extends EntityLivingBase> entityClass) {
        this.entityClass = entityClass;
        allGroups.add(this);
    }

    protected Celestial newCelestial(String key) {
        Celestial celestial = new Celestial(++lastBit, key);
        all.add(celestial);
        return celestial;
    }
}
