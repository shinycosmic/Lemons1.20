package net.lemon.animalia.entity.ai;

import net.lemon.animalia.entity.bases.AnimaliaLandBase;
import net.lemon.animalia.entity.bases.helpers.IFeedBaby;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class FeedBabyGoal<T extends AnimaliaLandBase & IFeedBaby> extends Goal {
    private static final int GRAB_BUFFER = 20;
    private static final int CARRY_TIMEOUT = 200;
    private static final float FEED_REACH = 1.5F;
    private static final double APPROACH_STEP = 0.05D;
    private final T mob;
    private final double speedMult;
    @Nullable
    private T baby;
    private int wait;
    private int ticks;
    private int nextPath;
    private float closest;

    public FeedBabyGoal(T mob, double speedMult) {
        this.mob = mob;
        this.speedMult = speedMult;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        return this.mob.getFeedPhase() == IFeedBaby.FEED_PHASE_CARRY;
    }

    @Override
    public boolean canContinueToUse() {
        return this.mob.isFeeding();
    }

    @Override
    public boolean isInterruptable() {
        return false;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void start() {
        this.wait = GRAB_BUFFER;
        this.ticks = 0;
        this.nextPath = 0;
        this.baby = findOwnBaby(this.mob);
        this.mob.getNavigation().stop();
    }

    @Override
    public void tick() {
        if (!this.mob.isFeeding()) {
            return;
        }
        if (this.baby == null || !this.baby.isAlive() || this.baby.isAsleep() || this.mob.isInWater() || this.baby.isInWater()) {
            this.eatHeldFood();
            return;
        }
        if (this.wait > 0) {
            if (--this.wait == 0) {
                this.closest = this.mob.distanceTo(this.baby);
            }
            return;
        }
        this.ticks++;
        switch (this.mob.getFeedPhase()) {
            case IFeedBaby.FEED_PHASE_CARRY -> {
                this.baby.getNavigation().stop();
                float dist = this.mob.distanceTo(this.baby);
                if (dist < this.closest - 0.5F) {
                    this.closest = dist;
                    this.ticks = 0;
                }
                if (this.mob.getBoundingBox().inflate(APPROACH_STEP, 0.5D, APPROACH_STEP).intersects(this.baby.getBoundingBox())) {
                    this.mob.getNavigation().stop();
                    this.mob.setDeltaMovement(0.0D, this.mob.getDeltaMovement().y, 0.0D);
                    this.mob.setFeedPartner(this.baby);
                    this.baby.setFeedPartner(this.mob);
                    this.mob.setFeedPhase(IFeedBaby.FEED_PHASE_FEEDING);
                    this.baby.setFeedPhase(IFeedBaby.FEED_PHASE_FEEDING);
                    this.ticks = 0;
                } else if (this.ticks > CARRY_TIMEOUT) {
                    this.eatHeldFood();
                } else if (dist <= FEED_REACH && this.mob.getNavigation().isDone() && this.mob.hasLineOfSight(this.baby)) {
                    this.mob.setFeedPartner(this.baby);
                    this.baby.setFeedPartner(this.mob);
                    Vec3 step = new Vec3(this.baby.getX() - this.mob.getX(), 0.0D, this.baby.getZ() - this.mob.getZ()).normalize().scale(APPROACH_STEP);
                    this.mob.setDeltaMovement(step.x, this.mob.getDeltaMovement().y, step.z);
                } else if (--this.nextPath <= 0) {
                    this.nextPath = 10;
                    this.mob.getNavigation().moveTo(this.mob.getNavigation().createPath(this.baby, 0), this.speedMult);
                }
            }
            case IFeedBaby.FEED_PHASE_FEEDING -> {
                if (this.ticks >= this.mob.getFeedLength()) {
                    this.baby.heal(this.mob.getFeedNutrition());
                    this.baby.ageUpFromFood();
                    this.mob.setFeedPhase(IFeedBaby.FEED_PHASE_NONE);
                }
            }
        }
    }

    @Override
    public void stop() {
        if (this.baby != null) {
            this.baby.setFeedPartner(null);
            if (this.baby.getFeedPhase() == IFeedBaby.FEED_PHASE_FEEDING) {
                this.baby.setFeedPhase(IFeedBaby.FEED_PHASE_NONE);
            }
        }
        this.mob.getNavigation().stop();
        this.mob.setFeedPartner(null);
        this.mob.setFeedPhase(IFeedBaby.FEED_PHASE_NONE);
        this.baby = null;
    }

    private void eatHeldFood() {
        this.mob.heal(this.mob.getFeedNutrition());
        if (!this.mob.isInWater()) {
            this.mob.startEating();
        }
        this.mob.setFeedPhase(IFeedBaby.FEED_PHASE_NONE);
    }

    @Nullable
    @SuppressWarnings("unchecked")
    public static <E extends AnimaliaLandBase> E findOwnBaby(E mob) {
        E nearest = null;
        double best = 256.0D;
        for (AnimaliaLandBase baby : mob.level().getEntitiesOfClass(AnimaliaLandBase.class, mob.getBoundingBox().inflate(16.0D, 4.0D, 16.0D),
                entity -> entity.isAlive() && entity.isBaby() && !entity.isInWater() && entity.getClass() == mob.getClass() && mob.getUUID().equals(entity.getParent()))) {
            double dist = mob.distanceToSqr(baby);
            if (dist < best) {
                best = dist;
                nearest = (E) baby;
            }
        }
        return nearest;
    }
}