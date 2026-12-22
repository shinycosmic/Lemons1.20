package net.lemon.animalia.entity.bases.helpers;

import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;

public interface ICanFloat {

    boolean isFloating();

    void setFloating(boolean floating);

    default double floatDepth() {return ((Mob) this).getBbHeight() * 0.3D;}

    default float floatSpeed() {return 1.0f;}

    default int maxStrollDepth() {return 64;}

    default boolean wantsToSink() {
        Mob mob = (Mob) this;
        return mob.getMoveControl().hasWanted() && mob.getMoveControl().getWantedY() < mob.getY() - 0.5D;
    }

    default boolean canFloatHere() {
        Mob mob = (Mob) this;
        return mob.isInWater() && !mob.isUnderWater() && !this.wantsToSink()
                && (!mob.onGround() || mob.getFluidHeight(FluidTags.WATER) >= this.floatDepth());
    }

    //note to self, got to put this before swimTravel for float+swimmers or swim will override float as their conditions are similar
    default boolean floatTravel(Vec3 travelVector) {
        Mob mob = (Mob) this;
        if (!mob.isEffectiveAi() || !this.canFloatHere()) {
            if (this.isFloating()) this.setFloating(false);
            return false;
        }
        if (!this.isFloating()) this.setFloating(true);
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