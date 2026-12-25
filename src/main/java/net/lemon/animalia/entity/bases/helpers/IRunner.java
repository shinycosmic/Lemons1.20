package net.lemon.animalia.entity.bases.helpers;

import net.minecraft.world.entity.Mob;

public interface IRunner {

    boolean isRunning();

    void setRunning(boolean running);

    default boolean canRun() {
        return false;
    }

    default boolean canRunHere() {
        Mob mob = (Mob) this;
        return !mob.isInWater() || mob.isUnderWater();
    }

    default int getRunCooldown() {
        return 1200;
    }

    default int getRunLength() {
        return 40;
    }
}