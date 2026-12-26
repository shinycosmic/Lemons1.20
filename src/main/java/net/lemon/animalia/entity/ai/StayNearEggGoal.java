package net.lemon.animalia.entity.ai;

import net.lemon.animalia.entity.bases.AnimaliaGenericEgg;
import net.lemon.animalia.entity.bases.AnimaliaLandBase;
import net.minecraft.world.entity.ai.goal.Goal;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class StayNearEggGoal extends Goal {
    private final AnimaliaLandBase mob;
    private final double speedMult;
    @Nullable
    private AnimaliaGenericEgg egg;
    private int nextScan;
    private int nextPath;

    public StayNearEggGoal(AnimaliaLandBase mob, double speedMult) {
        this.mob = mob;
        this.speedMult = speedMult;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (this.mob.tickCount >= this.nextScan) {
            this.nextScan = this.mob.tickCount + 20;
            this.egg = this.findEgg();
            this.mob.setGuardingEgg(this.egg != null);
        }
        return this.egg != null && this.egg.isAlive() && this.mob.distanceToSqr(this.egg) > 9.0D;
    }

    @Override
    public boolean canContinueToUse() {
        if (this.egg == null || !this.egg.isAlive()) {
            return false;
        }
        double dist = this.mob.distanceToSqr(this.egg);
        return dist > 9.0D && dist <= 256.0D;
    }

    @Override
    public void start() {
        this.nextPath = 0;
    }

    @Override
    public void stop() {
        this.mob.getNavigation().stop();
    }

    @Override
    public void tick() {
        if (--this.nextPath <= 0) {
            this.nextPath = 10;
            this.mob.getNavigation().moveTo(this.egg, this.speedMult);
        }
    }

    @Nullable
    private AnimaliaGenericEgg findEgg() {
        AnimaliaGenericEgg nearest = null;
        double best = 256.0D;
        for (AnimaliaGenericEgg egg : this.mob.level().getEntitiesOfClass(AnimaliaGenericEgg.class,
                this.mob.getBoundingBox().inflate(16.0D, 4.0D, 16.0D), egg -> this.mob.getUUID().equals(egg.getGuardian()))) {
            double dist = this.mob.distanceToSqr(egg);
            if (dist < best) {
                best = dist;
                nearest = egg;
            }
        }
        return nearest;
    }
}