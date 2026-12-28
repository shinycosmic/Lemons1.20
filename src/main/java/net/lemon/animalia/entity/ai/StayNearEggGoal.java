//package net.lemon.animalia.entity.ai;
//
//import net.lemon.animalia.entity.bases.AnimaliaGenericEgg;
//import net.lemon.animalia.entity.bases.AnimaliaLandBase;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.entity.ai.goal.Goal;
//import org.jetbrains.annotations.Nullable;
//
//import java.util.EnumSet;
//
//public class StayNearEggGoal extends Goal {
//    private final AnimaliaLandBase mob;
//    private final double speedMult;
//    @Nullable
//    private LivingEntity egg;
//    private int nextScan;
//    private int nextPath;
//
//    public StayNearEggGoal(AnimaliaLandBase mob, double speedMult) {
//        this.mob = mob;
//        this.speedMult = speedMult;
//        this.setFlags(EnumSet.of(Goal.Flag.MOVE));
//    }
//
//    @Override
//    public boolean canUse() {
//        if (this.mob.tickCount >= this.nextScan) {
//            this.nextScan = this.mob.tickCount + 20;
//            this.egg = this.findEgg();
//            this.mob.setGuardingEgg(this.egg != null);
//        }
//        return this.egg != null && this.isMine(this.egg) && this.mob.distanceToSqr(this.egg) > 9.0D;
//    }
//
//    @Override
//    public boolean canContinueToUse() {
//        if (this.egg == null || !this.isMine(this.egg)) {
//            return false;
//        }
//        double dist = this.mob.distanceToSqr(this.egg);
//        return dist > 9.0D && dist <= 256.0D;
//    }
//
//    @Override
//    public void start() {
//        this.nextPath = 0;
//    }
//
//    @Override
//    public void stop() {
//        this.mob.getNavigation().stop();
//    }
//
//    @Override
//    public void tick() {
//        if (--this.nextPath <= 0) {
//            this.nextPath = 10;
//            this.mob.getNavigation().moveTo(this.egg, this.speedMult);
//        }
//    }
//
//    @Nullable
//    private LivingEntity findEgg() {
//        LivingEntity nearest = null;
//        double best = 256.0D;
//        for (LivingEntity entity : this.mob.level().getEntitiesOfClass(LivingEntity.class,
//                this.mob.getBoundingBox().inflate(16.0D, 4.0D, 16.0D), this::isMine)) {
//            double dist = this.mob.distanceToSqr(entity);
//            if (dist < best) {
//                best = dist;
//                nearest = entity;
//            }
//        }
//        return nearest;
//    }
//
//    private boolean isMine(LivingEntity entity) {
//        if (!entity.isAlive()) {
//            return false;
//        }
//        if (entity instanceof AnimaliaGenericEgg laid) {
//            return this.mob.getUUID().equals(laid.getGuardian());
//        }
//        return entity instanceof AnimaliaLandBase baby && baby.isBaby() && this.mob.getUUID().equals(baby.getParent());
//    }
//}