package net.lemon.animalia.entity.ai;

import net.lemon.animalia.entity.bases.helpers.ICanFloat;
import net.lemon.animalia.entity.bases.helpers.ICanSwim;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.EnumSet;

public class SurfaceGoal extends Goal {

    private final PathfinderMob mob;
    private final ICanFloat animal;
    private final double speedMult;
    private boolean surfaceFound;

    public SurfaceGoal(PathfinderMob mob, double speedMult) {
        this.mob = mob;
        this.animal = (ICanFloat) mob;
        this.speedMult = speedMult;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (!this.mob.isUnderWater() || this.animal.wantsToSurface()) {
            return false;
        }
        return (this.mob instanceof ICanSwim swimmer && swimmer.avoidsWater() && this.mob.getNavigation().isDone())
                || this.mob.getAirSupply() < this.mob.getMaxAirSupply() / 2
                || (this.animal.surfaceChance() > 0 && this.mob.getRandom().nextInt(this.animal.surfaceChance()) == 0);
    }

    @Override
    public boolean canContinueToUse() {return this.animal.wantsToSurface() && this.mob.isInWater();}

    @Override
    public boolean requiresUpdateEveryTick() {return true;}

    @Override
    public void start() {
        this.animal.setWantsToSurface(true);
        this.surfaceFound = false;
        this.moveToNext();
    }

    @Override
    public void tick() {
        if (!this.surfaceFound && this.mob.getNavigation().isDone()) {
            this.moveToNext();
        }
    }

    @Override
    public void stop() {
        this.animal.setWantsToSurface(false);
    }

    private void moveToNext() {
        BlockPos target = this.findSurface();
        this.surfaceFound = target != null;
        if (target == null) {
            target = this.findHigher();
        }
        if (target != null) {
            this.mob.getNavigation().moveTo(this.mob.getNavigation().createPath(this.surfaceFound ? target : target.above(), 0), this.speedMult);
        }
    }

    @Nullable
    private BlockPos findSurface() {
        Level level = this.mob.level();
        BlockPos origin = this.mob.blockPosition();
        BlockPos closest = null;
        for (BlockPos pos : BlockPos.betweenClosed(origin.offset(-3, 0, -3), origin.offset(3, 3, 3))) {
            if (level.isWaterAt(pos) && level.getBlockState(pos.above()).isAir()
                    && (closest == null || pos.distSqr(origin) < closest.distSqr(origin))) {
                closest = pos.immutable();
            }
        }
        return closest;
    }

    @Nullable
    private BlockPos findHigher() {
        Level level = this.mob.level();
        RandomSource random = this.mob.getRandom();
        for (int i = 0; i < 10; ++i) {
            BlockPos pos = this.mob.blockPosition().offset(random.nextInt(7) - 3, random.nextInt(3) + 1, random.nextInt(7) - 3);
            if (level.isWaterAt(pos)) {
                return pos;
            }
        }
        return null;
    }
}