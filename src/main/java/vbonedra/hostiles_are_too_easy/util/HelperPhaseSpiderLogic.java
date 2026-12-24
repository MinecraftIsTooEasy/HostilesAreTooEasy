package vbonedra.hostiles_are_too_easy.util;

import net.minecraft.*;

public class HelperPhaseSpiderLogic {

    public static boolean tryTeleportAwayFrom(
            EntityLiving self, Entity entityToAvoid,
            double min_distance,
            EnumParticle particle,
            String soundKeyStart, float pitchStart, float volumeStart,
            String soundKeyEnd, float pitchEnd, float volumeEnd
    ) {
        if (!self.isDead && !(self.getHealth() <= 0.0F)) {
            double min_distance_sq = min_distance * min_distance;
            int x = self.getBlockPosX();
            int y = self.getFootBlockPosY();
            int z = self.getBlockPosZ();
            double threat_pos_x = entityToAvoid == null ? self.posX : entityToAvoid.posX;
            double threat_pos_z = entityToAvoid == null ? self.posZ : entityToAvoid.posZ;
            for (int attempts = 0; attempts < 64; ++attempts) {
                int dx = self.rand.nextInt(11) - 5;
                int dy = self.rand.nextInt(9) - 4;
                int dz = self.rand.nextInt(11) - 5;
                if (Math.abs(dx) >= 3 || Math.abs(dz) >= 3) {
                    int try_x = x + dx;
                    int try_y = y + dy;
                    int try_z = z + dz;
                    double try_pos_x = (double) try_x + (double) 0.5F;
                    double try_pos_z = (double) try_z + (double) 0.5F;
                    if (!(World.getDistanceSqFromDeltas(try_pos_x - threat_pos_x, try_pos_z - threat_pos_z) < min_distance_sq) &&
                            try_y >= 1 &&
                            self.worldObj.blockExists(try_x, try_y, try_z)
                    ) {
                        do {
                            --try_y;
                        } while (!self.worldObj.isBlockSolid(try_x, try_y, try_z) && try_y >= 1);

                        if (try_y >= 1) {
                            ++try_y;
                            if (!self.worldObj.isBlockSolid(try_x, try_y, try_z) &&
                                    !self.worldObj.isLiquidBlock(try_x, try_y, try_z) &&
                                    tryTeleportTo(
                                            self,
                                            try_pos_x, try_y, try_pos_z,
                                            particle,
                                            soundKeyStart, pitchStart, volumeStart,
                                            soundKeyEnd, pitchEnd, volumeEnd
                                    )
                            ) {
                                EntityPlayer target = self.findPlayerToAttack(Math.min(self.getMaxTargettingRange(), 24.0F));
                                if (target != null && target != self.getTarget()) {
                                    self.setTarget(target);
                                }

                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }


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
                while (true) {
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
                                entity.worldObj.blockFX(
                                        EnumBlockFX.particle_trail, x, y, z,
                                        (new SignalData()).setByte(particle.ordinal()).setShort((int) ((double) 16.0F * distance))
                                                .setApproxPosition(
                                                        MathHelper.floor_double(entity.posX),
                                                        MathHelper.floor_double(entity.posY),
                                                        MathHelper.floor_double(entity.posZ)
                                                )
                                );
                                if (!soundKeyStart.isEmpty()) entity.worldObj.playSoundEffect(
                                        entity.posX, entity.posY, entity.posZ,
                                        soundKeyStart, volumeStart, pitchStart
                                );
                                if (!soundKeyEnd.isEmpty()) entity.worldObj.playSoundEffect(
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
