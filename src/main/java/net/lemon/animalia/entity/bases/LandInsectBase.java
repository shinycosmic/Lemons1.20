//package net.lemon.animalia.entity.bases;
//
//import net.lemon.animalia.entity.bases.helpers.ActivityTime;
//import net.lemon.animalia.entity.bases.helpers.AnimaliaEggTypes;
//import net.lemon.animalia.registry.ModItems;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.animal.Animal;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.level.Level;
//
//public abstract class LandInsectBase extends AnimaliaLandBase{
//    protected LandInsectBase(EntityType<? extends Animal> entityType, Level level) {
//        super(entityType, level);
//    }
//
//    @Override
//    public ActivityTime activityTime() {
//        return ActivityTime.NONE;
//    }
//
//    public AnimaliaEggTypes getEggType() {
//        return AnimaliaEggTypes.ITEM_EGG;
//    }
//
//    @Override
//    public Item getEggItem() {
//        return ModItems.INSECT_EGG.get();
//    }
//}
