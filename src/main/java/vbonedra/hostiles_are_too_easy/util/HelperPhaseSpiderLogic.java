package vbonedra.hostiles_are_too_easy.util;

import net.minecraft.*;

public class HelperPhaseSpiderLogic {
    public static boolean tryTeleportTo(
            EntityLiving entity,
            double pos_x, double pos_y, double pos_z,
            EnumParticle particle,
            String soundKeyStart, float pitchStart, float volumeStart,
            String soundKeyEnd, float pitchEnd, float volumeEnd

    ) {
        if (!entity.isDead && !(entity.getHealth() <= 0.0F)) {
            int x = MathHelper.floor_double(pos_x);
            int y = MathHelper.floor_double(pos_y);
            int z = MathHelper.floor_double(pos_z);
            if (y >= 1 && entity.worldObj.blockExists(x, y, z)) {
                while(true) {
                    --y;
                    if (entity.worldObj.isBlockSolid(x, y, z)) {
                        ++y;
                        if (!entity.worldObj.isBlockSolid(x, y, z) && !entity.worldObj.isLiquidBlock(x, y, z)) {
                            if (entity.worldObj.getBlockLightValue(x, y, z) >= 7) {
                                return false;
                            }
                            double delta_pos_x = pos_x - entity.posX;
                            double delta_pos_y = pos_y - entity.posY;
                            double delta_pos_z = pos_z - entity.posZ;
                            AxisAlignedBB bb = entity.boundingBox.translateCopy(delta_pos_x, delta_pos_y, delta_pos_z);
                            if (entity.worldObj.getCollidingBoundingBoxes(entity, bb).isEmpty() && !entity.worldObj.isAnyLiquid(bb)) {
                                double distance = World.getDistanceFromDeltas(delta_pos_x, delta_pos_y, delta_pos_z);
                                entity.worldObj.blockFX( // create particles
                                        EnumBlockFX.particle_trail, x, y, z,
                                        (new SignalData()).setByte(particle.ordinal())
                                                .setShort((int)((double)16.0F * distance))
                                                .setApproxPosition(
                                                        MathHelper.floor_double(entity.posX),
                                                        MathHelper.floor_double(entity.posY),
                                                        MathHelper.floor_double(entity.posZ)
                                                )
                                );
                                // play sound
                                entity.worldObj.playSoundEffect(
                                        entity.posX, entity.posY, entity.posZ,
                                        soundKeyStart, volumeStart, pitchStart
                                );
                                entity.worldObj.playSoundEffect(
                                        pos_x, pos_y, pos_z,
                                        soundKeyEnd, volumeEnd, pitchEnd
                                );
                                entity.setPosition(pos_x, pos_y, pos_z);
                                entity.send_position_update_immediately = true;
                                return true;
                            }

                            return false;
                        }

                        return false;
                    }

                    if (y < 1) {
                        return false;
                    }

                    --pos_y;
                }
            } else {
                return false;
            }
        } else {
            return false;
        }
    }
}
