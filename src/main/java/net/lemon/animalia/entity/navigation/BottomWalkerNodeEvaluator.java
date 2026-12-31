package net.lemon.animalia.entity.navigation;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.*;

public class BottomWalkerNodeEvaluator extends WalkNodeEvaluator {

    @Override
    public Node getStart() {
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int y = this.mob.getBlockY();
        pos.set(this.mob.getX(), y, this.mob.getZ());
        BlockState state = this.currentContext.level().getBlockState(pos);
        if (this.mob.isInWater()) {
            while (this.currentContext.level().getFluidState(pos).is(FluidTags.WATER) && y > this.currentContext.level().getMinBuildHeight()) {
                y--;
                pos.set(this.mob.getX(), y, this.mob.getZ());
            }

            y++;
        }
        else if (this.mob.onGround()) {
            y = Mth.floor(this.mob.getY() + 0.5D);
        }
        else {
            BlockPos blockpos;
            for (blockpos = this.mob.blockPosition();
                 (this.currentContext.level().getBlockState(blockpos).isAir()
                         || this.currentContext.level().getBlockState(blockpos).isPathfindable(PathComputationType.LAND))
                         && blockpos.getY() > this.currentContext.level().getMinBuildHeight();
                 blockpos = blockpos.below()) {}

            y = blockpos.above().getY();
        }

        BlockPos base = this.mob.blockPosition();
        return this.getStartNode(new BlockPos(base.getX(), y, base.getZ()));
    }

    @Override
    protected double getFloorLevel(BlockPos pos) {
        if (this.currentContext.level().getFluidState(pos).is(FluidTags.WATER)) {
            BlockPos below = pos.below();
            return WalkNodeEvaluator.getFloorLevel(this.currentContext.level(), below);
        }
        return super.getFloorLevel(pos);
    }

    @Override
    public PathType getPathTypeOfMob(PathfindingContext context, int x, int y, int z, Mob mob) {
        PathType type = super.getPathTypeOfMob(context, x, y, z, mob);
        if (type == PathType.WATER) {
            return PathType.WALKABLE;
        }
        return type;
    }
}