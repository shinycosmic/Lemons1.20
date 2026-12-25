package net.lemon.animalia.entity.ai;

import net.lemon.animalia.entity.bases.helpers.IRunner;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;

public class RandomRunGoal extends Goal {
    private final PathfinderMob mob;
    private final IRunner runner;
    private int nextRunTime;
    private int deadline;
    private boolean inWater;

    public RandomRunGoal(PathfinderMob mob) {
        this.mob = mob;
        this.runner = (IRunner) mob;
        this.nextRunTime = this.getRandomCooldown();
    }

    @Override
    public boolean canUse() {
        if (this.mob.tickCount < this.nextRunTime || this.runner.isRunning() || this.mob.getNavigation().isDone()) {
            return false;
        }
        return this.runner.canRunHere();
    }

    @Override
    public boolean canContinueToUse() {
        return this.mob.tickCount < this.deadline && !this.mob.getNavigation().isDone()
                && this.runner.canRunHere() && this.mob.isInWater() == this.inWater;
    }

    @Override
    public void start() {
        int length = this.runner.getRunLength();
        this.inWater = this.mob.isInWater();
        this.deadline = this.mob.tickCount + length + this.mob.getRandom().nextInt(length);
        this.runner.setRunning(true);
    }

    @Override
    public void stop() {
        this.runner.setRunning(false);
        this.nextRunTime = this.mob.tickCount + this.getRandomCooldown();
    }

    private int getRandomCooldown() {
        int cooldown = this.runner.getRunCooldown();
        return cooldown + this.mob.getRandom().nextInt(cooldown);
    }
}