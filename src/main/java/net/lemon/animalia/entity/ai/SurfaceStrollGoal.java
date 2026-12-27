package net.lemon.animalia.entity.ai;

import net.lemon.animalia.entity.bases.helpers.ICanFloat;
import net.lemon.animalia.entity.bases.helpers.ICanSwim;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class SurfaceStrollGoal extends RandomStrollGoal {

    private final ICanFloat animal;

    public SurfaceStrollGoal(PathfinderMob mob, double speedMult) {
        this(mob, speedMult, 120);
    }

    public SurfaceStrollGoal(PathfinderMob mob, double speedMult, int interval) {
        super(mob, speedMult, interval);
        this.animal = (ICanFloat) mob;
    }

    @Override
    public boolean canUse() {
        return this.animal.isFloating() && !(this.mob instanceof ICanSwim swimmer && swimmer.avoidsWater()) && super.canUse();
    }

    @Nullable
    @Override
    protected Vec3 getPosition() {
        Level level = this.mob.level();
        RandomSource random = this.mob.getRandom();
        for (int i = 0; i < 10; ++i) {
            BlockPos pos = this.mob.blockPosition().offset(random.nextInt(21) - 10, random.nextInt(15) - 7, random.nextInt(21) - 10);
            BlockPos surface = this.findSurface(level, pos);
            if (surface != null && !this.tooDeep(level, surface)) {
                return Vec3.atBottomCenterOf(surface);
            }
        }
        return null;
    }

    @Nullable
    private BlockPos findSurface(Level level, BlockPos pos) {
        if (!level.isWaterAt(pos)) {
            return null;
        }
        BlockPos.MutableBlockPos cursor = pos.mutable();
        while (cursor.getY() < level.getMaxBuildHeight() - 1 && level.isWaterAt(cursor.above())) {
            cursor.move(Direction.UP);
        }
        return level.getBlockState(cursor.above()).isAir() ? cursor.immutable() : null;
    }

    private boolean tooDeep(Level level, BlockPos surface) {
        BlockPos.MutableBlockPos cursor = surface.mutable();
        for (int depth = 0; depth <= this.animal.maxStrollDepth(); ++depth) {
            if (!level.isWaterAt(cursor)) {
                return false;
            }
            cursor.move(Direction.DOWN);
        }
        return true;
    }
}