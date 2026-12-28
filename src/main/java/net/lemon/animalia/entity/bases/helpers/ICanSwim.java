package net.lemon.animalia.entity.bases.helpers;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public interface ICanSwim {

    static int surfaceY(Level level, BlockPos pos) {
        BlockPos.MutableBlockPos cursor = pos.mutable();
        while (cursor.getY() < level.getMaxBuildHeight() && level.isWaterAt(cursor)) {
            cursor.move(Direction.UP);
        }
        return cursor.getY();
    }

    int getDryTicks();

    default boolean isBottomWalker() {
        return false;
    }

    default float waterPreference() {
        return 0.5f;
    }

    default boolean babiesSwim() {
        return true;
    }

    default boolean avoidsWater() {
        return ((Mob) this).isBaby() && !this.babiesSwim();
    }

    default int dryTolerance() {
        return 0;
    }

    default int depthTolerance() {
        return 64;
    }

    default boolean prefersShallow() {
        return true;
    }

    default float getSwimSpeed() {
        return 1.0f;
    }

    default int surfaceY(BlockPos pos) {
        return surfaceY(((Mob) this).level(), pos);
    }

    default int shallowY(BlockPos pos) {
        return this.surfaceY(pos) - this.depthTolerance();
    }

    default boolean tooDeep(BlockPos pos, int shallowY) {
        return ((Mob) this).level().isWaterAt(new BlockPos(pos.getX(), shallowY - 1, pos.getZ()));
    }

    default boolean tooDeep(BlockPos pos) {
        return this.tooDeep(pos, this.shallowY(pos));
    }

    default boolean wantsToSwimUp() {
        Mob mob = (Mob) this;
        return mob.getMoveControl().hasWanted() && mob.getMoveControl().getWantedY() > mob.getY() + 0.5D;
    }

    default boolean swimTravel(Vec3 travelVector) {
        Mob mob = (Mob) this;
        if (!mob.isEffectiveAi() || !(mob.isUnderWater() || (mob.isInWater() && !mob.onGround()))
                || (this.isBottomWalker() && mob.onGround() && !this.wantsToSwimUp())) {
            return false;
        }
        boolean locked = (mob instanceof IIdles idles && idles.isMovementLockedByIdle())
                || (mob instanceof IGrazer grazer && grazer.isGrazing());
        mob.moveRelative(0.01F, locked ? Vec3.ZERO : travelVector);
        mob.move(MoverType.SELF, mob.getDeltaMovement().scale(this.getSwimSpeed()));
        mob.setDeltaMovement(mob.getDeltaMovement().scale(0.9D));
        if (this.isBottomWalker() && mob.getNavigation().isDone()) {
            mob.setDeltaMovement(mob.getDeltaMovement().add(0.0D, -0.005D, 0.0D));
        }
        if (mob.horizontalCollision && !mob.getNavigation().isDone()) {
            mob.setDeltaMovement(mob.getDeltaMovement().add(0.0D, 0.02D, 0.0D));
        }
        return true;
    }
}