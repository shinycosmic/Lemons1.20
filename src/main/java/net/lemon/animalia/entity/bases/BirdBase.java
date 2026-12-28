//package net.lemon.animalia.entity.bases;
//
//import net.lemon.animalia.entity.bases.helpers.ActivityTime;
//import net.lemon.animalia.entity.bases.helpers.AnimaliaEggTypes;
//import net.lemon.animalia.util.Scannable;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
//import net.minecraft.world.entity.ai.goal.FollowParentGoal;
//import net.minecraft.world.entity.animal.Animal;
//import net.minecraft.world.level.Level;
//
//public abstract class BirdBase extends AnimaliaLandBase implements Scannable{
//    protected BirdBase(EntityType<? extends Animal> entityType, Level level) {
//        super(entityType, level);
//    }
//
//    @Override
//    public ActivityTime activityTime() {
//        return ActivityTime.NONE;
//    }
//
//    public AnimaliaEggTypes getEggType() {
//        return AnimaliaEggTypes.ENTITY_EGG;
//    }
//
//    @Override
//    public boolean guardsEgg() {
//        return true;
//    }
//
//    @Override
//    public boolean babyFollowsParent() {
//        return false;
//    }
//
//    @Override
//    public Scannable.AppName getApp() {return Scannable.AppName.FIELD;}
//}
