package net.lemon.animalia.entity.bases;

import net.lemon.animalia.entity.bases.helpers.ActivityTime;
import net.lemon.animalia.entity.bases.helpers.AnimaliaEggTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;

public abstract class BirdBase extends AnimaliaLandBase{
    protected BirdBase(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public ActivityTime activityTime() {
        return ActivityTime.NONE;
    }

    public AnimaliaEggTypes getEggType() {
        return AnimaliaEggTypes.ENTITY_EGG;
    }
}
