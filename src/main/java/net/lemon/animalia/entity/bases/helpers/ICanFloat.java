package net.lemon.animalia.entity.bases.helpers;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

public interface ICanFloat {

    boolean isFloating();

    void setFloating(boolean floating);

    boolean wantsToSurface();

    void setWantsToSurface(boolean wantsToSurface);

    int getFloatTicks();

    default double floatDepth() {
        Mob mob = (Mob) this;
        return Math.max(0.0D, Math.min(mob.getBbHeight() * 0.3D, mob.getEyeHeight() - 0.15D));
    }

    default float floatSpeed() {return 1.0f;}

    default int maxStrollDepth() {return 64;}

    default int surfaceChance() {return 400;}

    default int minFloatTime() {return 200;}

    default boolean wantsToSink() {
        Mob mob = (Mob) this;
        BlockPos target = mob.getNavigation().getTargetPos();
        return !mob.getNavigation().isDone() && target != null && target.getY() < mob.getBlockY();
    }

    default boolean wantsToClimbOut() {
        Mob mob = (Mob) this;
        Path path = mob.getNavigation().getPath();
        return path != null && !path.isDone() && path.getNextNodePos().getY() > mob.getBlockY();
    }

    default boolean wantsToHopOut() {
        Mob mob = (Mob) this;
        return mob.horizontalCollision && mob.isInWater() && !mob.isUnderWater() && mob.getDeltaMovement().y <= 0.0D && this.wantsToClimbOut() && mob.getNavigation().getPath().getNextNodePos().getY() - mob.getY() > 0.6D;
    }

    default boolean canFloatHere() {
        Mob mob = (Mob) this;
        if (mob.horizontalCollision && this.wantsToClimbOut()) return false;
        return mob.isInWater() && (!mob.isUnderWater() || (this.wantsToSurface() && mob.getNavigation().isDone())) && !this.wantsToSink()
                && (!mob.onGround() || mob.getFluidHeight(FluidTags.WATER) >= this.floatDepth());
    }

    //note to self, got to put this before swimTravel for float+swimmers or swim will override float as their conditions are similar
    default boolean floatTravel(Vec3 travelVector) {
        Mob mob = (Mob) this;
        if (!mob.isEffectiveAi()) {
            return false;
        }
        if (!this.canFloatHere()) {
            if (this.isFloating()) this.setFloating(false);
            if (this.wantsToHopOut()) mob.setDeltaMovement(mob.getDeltaMovement().x, 0.42D, mob.getDeltaMovement().z);
            return false;
        }
        boolean surfaced = !mob.isUnderWater();
        if (this.isFloating() != surfaced) this.setFloating(surfaced);
        if (this.wantsToSurface() && surfaced) this.setWantsToSurface(false);
        boolean locked = (mob instanceof IIdles idles && idles.isMovementLockedByIdle()) || (mob instanceof IGrazer grazer && grazer.isGrazing());
        mob.moveRelative(0.02F, locked ? Vec3.ZERO : travelVector);
        double offset = mob.getFluidHeight(FluidTags.WATER) - this.floatDepth();
        Vec3 motion = mob.getDeltaMovement();
        mob.setDeltaMovement(motion.x, Mth.clamp(offset * 0.2D, -0.04D, 0.04D), motion.z);
        mob.move(MoverType.SELF, mob.getDeltaMovement().multiply(this.floatSpeed(), 1.0D, this.floatSpeed()));
        motion = mob.getDeltaMovement();
        mob.setDeltaMovement(motion.x * 0.9D, 0.0D, motion.z * 0.9D);
        return true;
    }
}