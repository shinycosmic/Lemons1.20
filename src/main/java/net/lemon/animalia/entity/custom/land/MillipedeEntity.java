package net.lemon.animalia.entity.custom.land;

import net.lemon.animalia.entity.bases.LandInsectBase;
import net.lemon.animalia.registry.ModEntities;
import net.lemon.animalia.registry.ModItems;
import net.lemon.animalia.registry.ModTags;
import net.lemon.animalia.registry.spawning.SpawnBand;
import net.lemon.animalia.util.AnimaliaFunctionUtil;
import net.lemon.animalia.util.HolonetEntities;
import net.lemon.animalia.util.Scannable;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.object.PlayState;

public class MillipedeEntity extends LandInsectBase implements GeoEntity, Scannable {
    public
    MillipedeEntity(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public Item getBreedingItem() {
        return ModItems.FISH_FOOD.get();
    }

    @Override
    public TagKey<Item> getFoodTag() {
        return ModTags.Items.INVERTEBRATE;
    }

    public static AttributeSupplier setAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 2D)
                .add(Attributes.MOVEMENT_SPEED, 0.1f)
                .build();
    }

    @Override
    public @Nullable SpawnBand spawnBand() {
        if(this.getType() == ModEntities.INVERSOTYPHLUS_AMMIRANDUS.get()) {
            return SpawnBand.GROUND_DEEP_CAVE;
        }
        return super.spawnBand();
    }

    @Override
    public float spawnChance() {
        return 0.3f;
    }

    @Override
    public float getWalkSpeed() {
        return 0.3f;
    }

    @Override
    public AppName getApp() {
        return AppName.FIELD;
    }

    @Override
    public Component getTrivia() {
        if(this.getType() == ModEntities.INVERSOTYPHLUS_AMMIRANDUS.get()) {
            return Component.translatable("trivia.wildlifeexplorers.inversotyphlus_ammirandus");
        }
        return Component.translatable("debug.wildlifeexplorers.trivia");
    }

    @Override
    public Component getFamily() {
        if(this.getType() == ModEntities.INVERSOTYPHLUS_AMMIRANDUS.get()) {
            return Component.translatable("family.wildlifeexplorers.julidae");
        }
        return Component.translatable("debug.wildlifeexplorers.family");
    }

    @Override
    public Component getOrder() {
        if(this.getType() == ModEntities.INVERSOTYPHLUS_AMMIRANDUS.get()) {
            return Component.translatable("order.wildlifeexplorers.julida");
        }
        return Component.translatable("debug.wildlifeexplorers.order");
    }

    @Override
    public int getScaleforGUI() {
        return 22;
    }

    public static void registerHolonet(){
        HolonetEntities.register(ModEntities.INVERSOTYPHLUS_AMMIRANDUS, Scannable.AppName.FIELD, "Julida");
    }

    @Override
    public float genVarSizeMultiplier() {
        return AnimaliaFunctionUtil.getScaleForSize(27, 20);
    }


    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<GeoAnimatable>(this, "controller", 5, this::predicate));
    }

    protected <T extends GeoAnimatable> PlayState predicate(AnimationState<T> animationState) {
        if (this.isActuallyMoving()) {
            animationState.getController().setAnimation(RawAnimation.begin().then("walk", Animation.LoopType.LOOP));
            return PlayState.CONTINUE;
        }
        animationState.getController().setAnimation(RawAnimation.begin().then("still", Animation.LoopType.LOOP));
        return PlayState.CONTINUE;
    }
}
