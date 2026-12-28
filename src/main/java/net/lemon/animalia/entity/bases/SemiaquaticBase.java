//package net.lemon.animalia.entity.bases;
//
//import net.lemon.animalia.entity.ai.FindNearestBlockGoal;
//import net.lemon.animalia.entity.bases.helpers.IActivityTime;
//import net.lemon.animalia.entity.bases.helpers.ICanFloat;
//import net.lemon.animalia.entity.bases.helpers.ICanSwim;
//import net.minecraft.core.BlockPos;
//import net.minecraft.core.Direction;
//import net.minecraft.server.level.ServerLevel;
//import net.minecraft.tags.FluidTags;
//import net.minecraft.tags.TagKey;
//import net.minecraft.util.RandomSource;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.Mob;
//import net.minecraft.world.entity.MoverType;
//import net.minecraft.world.entity.PathfinderMob;
//import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
//import net.minecraft.world.entity.ai.goal.*;
//import net.minecraft.world.entity.ai.navigation.AmphibiousPathNavigation;
//import net.minecraft.world.entity.ai.navigation.PathNavigation;
//import net.minecraft.world.entity.animal.Animal;
//import net.minecraft.world.level.Level;
//import net.minecraft.world.level.LevelReader;
//import net.minecraft.world.level.PathNavigationRegion;
//import net.minecraft.world.level.block.Block;
//import net.minecraft.world.level.block.state.BlockState;
//import net.minecraft.world.level.pathfinder.AmphibiousNodeEvaluator;
//import net.minecraft.world.level.pathfinder.PathType;
//import net.minecraft.world.level.pathfinder.Path;
//import net.minecraft.world.level.pathfinder.PathFinder;
//import net.minecraft.world.phys.Vec3;
//import net.neoforged.neoforge.common.NeoForgeMod;
//
//import java.util.function.Predicate;
//
//public abstract class SemiaquaticBase extends AnimaliaLandBase implements ICanSwim {
//
//    private int dryTicks;
//
//    protected SemiaquaticBase(EntityType<? extends Animal> entityType, Level level) {
//        super(entityType, level);
//        this.moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.02F, 0.1F, false);
//        this.setMaxUpStep(1.0F);
//    }
//
//    @Override
//    protected void registerGoals() {
//        super.registerGoals();
//        this.goalSelector.getAvailableGoals().removeIf(g -> g.getGoal() instanceof FloatGoal || g.getGoal() instanceof WaterAvoidingRandomStrollGoal);
//        this.goalSelector.addGoal(3, new GoToShallowGoal(this, 1.3D, 12));
//        this.goalSelector.addGoal(4, new GoToWaterGoal(this, 1.3D, 12));
//        this.goalSelector.addGoal(4, new GoToLandGoal(this, 1.3D, 16));
//        this.goalSelector.addGoal(5, new LandStrollGoal(this, 1.0D));
//        if (this.waterPreference() > 0.0F && !this.isBottomWalker()) this.goalSelector.addGoal(5, new WaterStrollGoal(this, 1.0D, (int) (120 / this.waterPreference())));
//        if (this.canDrownInFluidType(NeoForgeMod.WATER_TYPE.value())) this.goalSelector.addGoal(0, new BreathAirGoal(this));
//    }
//
//    @Override
//    public int getDryTicks() {
//        return this.dryTicks;
//    }
//    @Override
//    public void aiStep() {
//        super.aiStep();
//
//        if (!this.level().isClientSide && this.dryTolerance() > 0) {
//            if (this.isInWater()) {
//                this.dryTicks = 0;
//            } else {
//                ++this.dryTicks;
//            }
//        }
//    }
//
//    @Override
//    public void travel(Vec3 pTravelVector) {
//        if (!this.swimTravel(pTravelVector)) {
//            super.travel(pTravelVector);
//        }
//    }
//
//    @Override
//    public boolean isPushedByFluid() {
//        return false;
//    }
//
//    @Override
//    public boolean babyFollowsParent() {
//        return false;
//    }
//
//    @Override
//    protected PathNavigation createNavigation(Level level) {
//        return new SemiaquaticPathNavigation(this, level);
//    }
//
//    @Override
//    public float getWalkTargetValue(BlockPos pos, LevelReader level) {
//        if (this.waterPreference() > 0.5F && level.getFluidState(pos).is(FluidTags.WATER)) {
//            return 10.0F * (this.waterPreference() - 0.5F) * 2.0F;
//        }
//        return super.getWalkTargetValue(pos, level);
//    }
//
//    public static class SemiaquaticPathNavigation extends AmphibiousPathNavigation {
//        public SemiaquaticPathNavigation(Mob mob, Level level) {
//            super(mob, level);
//        }
//
//        @Override
//        protected PathFinder createPathFinder(int maxVisitedNodes) {
//            this.nodeEvaluator = new SemiaquaticNodeEvaluator(((ICanSwim) this.mob).prefersShallow());
//            this.nodeEvaluator.setCanPassDoors(true);
//            return new PathFinder(this.nodeEvaluator, maxVisitedNodes);
//        }
//
//        @Override
//        public boolean canCutCorner(PathType pathType) {
//            return pathType != PathType.WATER_BORDER && super.canCutCorner(pathType);
//        }
//
//        @Override
//        protected void followThePath() {
//            BlockPos next = this.path.getNextNodePos();
//            if (isLand(this.level, next) && (this.mob.isInWater() || !this.mob.onGround())) {
//                this.doStuckDetection(this.getTempMobPos());
//                return;
//            }
//            super.followThePath();
//        }
//    }
//
//    public static class SemiaquaticNodeEvaluator extends AmphibiousNodeEvaluator {
//        public SemiaquaticNodeEvaluator(boolean prefersShallowSwimming) {
//            super(prefersShallowSwimming);
//        }
//
//        @Override
//        public void prepare(PathNavigationRegion region, Mob mob) {
//            super.prepare(region, mob);
//            if(mob instanceof ICanSwim semiaquatic) {
//                float pref = semiaquatic.avoidsWater() ? 0.0F : semiaquatic.waterPreference();
//                mob.setPathfindingMalus(PathType.WATER, pref <= 0.0F ? (mob.isInWater() ? 8.0F : -1.0F) : Math.max(0.0F, (0.5F - pref) * 12.0F));
//                mob.setPathfindingMalus(PathType.WALKABLE, Math.max(0.0F, (pref - 0.5F) * 12.0F));
//                if (pref <= 0.0F && !mob.isInWater()) {
//                    mob.setPathfindingMalus(PathType.WATER_BORDER, -1.0F);
//                }
//            }
//        }
//    }
//
//    public static class GoToWaterGoal extends FindNearestBlockGoal {
//        private final ICanSwim swimmer;
//
//        public GoToWaterGoal(PathfinderMob mob, double speedMult, int searchRange) {
//            super(mob, speedMult, searchRange, pos -> mob.level().getFluidState(pos).is(FluidTags.WATER), TargetLocation.IN, 1, false);
//            this.swimmer = (ICanSwim) mob;
//        }
//
//        @Override
//        protected boolean passCheck() {
//            return this.swimmer.getDryTicks() > this.swimmer.dryTolerance() && !this.swimmer.avoidsWater()
//                    && !(this.mob instanceof AnimaliaLandBase land && land.isGuardingEgg());
//        }
//
//        @Override
//        public boolean canContinueToUse() {return !this.mob.isInWater() && super.canContinueToUse();}
//
//        @Override
//        public boolean isInterruptable() {
//            return true;
//        }
//    }
//
//    public static class GoToShallowGoal extends FindNearestBlockGoal {
//        private final ICanSwim swimmer;
//        private int shallowY;
//
//        public GoToShallowGoal(PathfinderMob mob, double speedMult, int searchRange) {
//            super(mob, speedMult, searchRange, pos -> mob.level().getFluidState(pos).is(FluidTags.WATER), TargetLocation.IN, 1, false);
//            this.swimmer = (ICanSwim) mob;
//        }
//
//        @Override
//        protected boolean passCheck() {
//            if (!this.mob.isInWater() || this.swimmer.avoidsWater() || this.swimmer.depthTolerance() <= 0 || !this.mob.getNavigation().isDone()) {
//                return false;
//            }
//            this.shallowY = this.swimmer.shallowY(this.mob.blockPosition());
//            return this.swimmer.tooDeep(this.mob.blockPosition(), this.shallowY);
//        }
//
//        @Override
//        protected boolean isTarget(BlockPos pos) {return super.isTarget(pos) && !this.swimmer.tooDeep(pos, this.shallowY);}
//
//        @Override
//        public boolean canContinueToUse() {
//            return this.mob.isInWater()
//                    && this.swimmer.tooDeep(this.mob.blockPosition(), this.shallowY)
//                    && super.canContinueToUse();
//        }
//
//        @Override
//        public boolean isInterruptable() {
//            return true;
//        }
//    }
//
//    public static class GoToLandGoal extends FindNearestBlockGoal {
//        private final ICanSwim swimmer;
//        private final IActivityTime activityTime;
//
//        public GoToLandGoal(PathfinderMob mob, double speedMult, int searchRange) {
//            super(mob, speedMult, searchRange, pos -> true, TargetLocation.IN, 1, false);
//            this.swimmer = (ICanSwim) mob;
//            this.activityTime = (IActivityTime) mob;
//        }
//
//        @Override
//        protected boolean passCheck() {
//            return this.mob.isInWater() && (this.swimmer.avoidsWater() || (this.mob.getNavigation().isDone()
//                    && (this.swimmer.depthTolerance() <= 0 || !this.activityTime.isActiveWindow(this.mob))));
//        }
//
//        @Override
//        protected boolean isTarget(BlockPos pos) {return super.isTarget(pos) && isLand(this.mob.level(), pos);}
//
//        @Override
//        protected boolean hasArrived(BlockPos standPos) {
//            return super.hasArrived(standPos) && !(this.swimmer.avoidsWater() && this.mob.isInWater());
//        }
//
//        @Override
//        public boolean canContinueToUse() {
//            return (this.mob.isInWater() || (this.swimmer.avoidsWater() && !this.mob.onGround())) && super.canContinueToUse();
//        }
//
//        @Override
//        public boolean isInterruptable() {
//            return true;
//        }
//    }
//
//    public static class LandStrollGoal extends RandomStrollGoal {
//        private final ICanSwim swimmer;
//
//        public LandStrollGoal(PathfinderMob mob, double speedMult) {
//            super(mob, speedMult);
//            this.swimmer = (ICanSwim) mob;
//        }
//
//        @Override
//        protected Vec3 getPosition() {
//            Level level = this.mob.level();
//            RandomSource random = this.mob.getRandom();
//            for (int i = 0; i < 10; ++i) {
//                BlockPos pos = this.mob.blockPosition().offset(random.nextInt(21) - 10, random.nextInt(15) - 7, random.nextInt(21) - 10);
//                if (this.swimmer.isBottomWalker() ? isFloor(level, pos) && !this.swimmer.tooDeep(pos) : isLand(level, pos)) {
//                    return Vec3.atBottomCenterOf(pos);
//                }
//            }
//            return null;
//        }
//    }
//
//    public static class WaterStrollGoal extends RandomStrollGoal {
//        private final ICanSwim swimmer;
//        private final int strollInterval;
//        private final int swimInterval;
//
//        public WaterStrollGoal(PathfinderMob mob, double speedMult, int interval) {
//            this(mob, speedMult, interval, interval);
//        }
//
//        public WaterStrollGoal(PathfinderMob mob, double speedMult, int interval, int swimInterval) {
//            super(mob, speedMult, interval);
//            this.swimmer = (ICanSwim) mob;
//            this.strollInterval = interval;
//            this.swimInterval = swimInterval;
//        }
//
//        @Override
//        public boolean canUse() {
//            if (this.swimmer.avoidsWater() || (this.mob instanceof AnimaliaLandBase land && land.isGuardingEgg())
//                    || (this.mob instanceof ICanFloat floater && floater.isFloating() && floater.getFloatTicks() < floater.minFloatTime())) {
//                return false;
//            }
//            this.setInterval(this.mob.isUnderWater() ? this.swimInterval : this.strollInterval);
//            return super.canUse();
//        }
//
//        @Override
//        protected Vec3 getPosition() {
//            RandomSource random = this.mob.getRandom();
//            boolean deep = this.swimmer.tooDeep(this.mob.blockPosition());
//            for (int i = 0; i < 10; ++i) {
//                BlockPos pos = this.mob.blockPosition().offset(random.nextInt(21) - 10, random.nextInt(15) - 7, random.nextInt(21) - 10);
//                if (this.mob.level().getFluidState(pos).is(FluidTags.WATER) && (deep || !this.swimmer.tooDeep(pos))) {
//                    return Vec3.atBottomCenterOf(pos);
//                }
//            }
//            return null;
//        }
//    }
//
//    public static class SemiaquaticPanicGoal extends LandPanicGoal {
//        private final Predicate<BlockState> targetType;
//        private final int range;
//
//        private BlockPos targetPos;
//
//        public SemiaquaticPanicGoal(SemiaquaticBase mob, double speedMult, int fleeLength, double proximityRange, int range) {
//            this(mob, speedMult, fleeLength, proximityRange, range, state -> state.getFluidState().is(FluidTags.WATER));
//        }
//
//        public SemiaquaticPanicGoal(SemiaquaticBase mob, double speedMult, int fleeLength, double proximityRange, int range, TagKey<Block> tag) {
//            this(mob, speedMult, fleeLength, proximityRange, range, state -> state.is(tag));
//        }
//
//        public SemiaquaticPanicGoal(SemiaquaticBase mob, double speedMult, int fleeLength, double proximityRange, int range, Block block) {
//            this(mob, speedMult, fleeLength, proximityRange, range, state -> state.is(block));
//        }
//
//        private SemiaquaticPanicGoal(SemiaquaticBase mob, double speedMult, int fleeLength, double proximityRange, int range, Predicate<BlockState> targetType) {
//            super(mob, speedMult, fleeLength, proximityRange);
//            this.range = range;
//            this.targetType = targetType;
//        }
//
//        @Override
//        public boolean canUse() {
//            if (!super.canUse()) {
//                return false;
//            }
//            this.targetPos = this.findTarget();
//            return this.targetPos != null;
//        }
//
//        private BlockPos findTarget() {
//            Level level = this.mob.level();
//            BlockPos pos = this.mob.blockPosition();
//            if (!level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()) {
//                return null;
//            }
//            BlockPos found = BlockPos.findClosestMatch(pos, this.range, 1, p -> this.targetType.test(level.getBlockState(p))).orElse(null);
//            if (found == null) {
//                return null;
//            }
//            Path path = this.mob.getNavigation().createPath(found, 1);
//            return path != null && path.canReach() ? found.immutable() : null;
//        }
//
//        @Override
//        protected void moveAway() {
//            this.mob.getNavigation().moveTo(this.targetPos.getX(), this.targetPos.getY(), this.targetPos.getZ(), this.speedMult);
//        }
//
//        @Override
//        public void stop() {
//            super.stop();
//            this.targetPos = null;
//        }
//    }
//
//
//}
