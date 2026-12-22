package net.lemon.animalia.entity.custom.land;

import net.lemon.animalia.entity.bases.BirdBase;
import net.lemon.animalia.entity.bases.helpers.ICanFloat;
import net.lemon.animalia.entity.bases.helpers.ICanSwim;
import net.lemon.animalia.registry.ModEntities;
import net.lemon.animalia.util.AnimaliaFunctionUtil;
import net.lemon.animalia.util.HolonetEntities;
import net.lemon.animalia.util.Scannable;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;

public class PenguinEntity extends BirdBase implements GeoEntity, Scannable, ICanSwim, ICanFloat {
    private int floatTicks;

    protected PenguinEntity(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    public float getWalkSpeed() {
        return 0.3f;
    }

    public static AttributeSupplier setAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 8D)
                .add(Attributes.MOVEMENT_SPEED, 0.1f)
                .build();
    }

    @Override
    public Item getBreedingItem() {return Items.COD;}

    @Override
    public TagKey<Item> getFoodTag() {return ItemTags.FISHES;}

    @Override
    public AppName getApp() {return AppName.FIELD;}

    @Override
    public Component getTrivia() {
//        if(this.getType() == ModEntities.EUDYPTULA_MINOR.get()) {
//            return Component.translatable("trivia.wildlifeexplorers.eudyptula_minor");
//        }
        return Component.translatable("debug.wildlifeexplorers.trivia");
    }

    @Override
    public Component getFamily() {
        return Component.translatable("family.wildlifeexplorers.spheniscidae");
    }

    @Override
    public Component getOrder() {
        return Component.translatable("order.wildlifeexplorers.sphenisciformes");
    }

    @Override
    public int getScaleforGUI() {
        return 22;
    }

    public static void registerHolonet(){
//        HolonetEntities.register(ModEntities.EUDYPTULA_MINOR, Scannable.AppName.FIELD, "Sphenisciformes");
    }

    @Override
    public float genVarSizeMultiplier() {
        return AnimaliaFunctionUtil.getScaleForSize(27, 20);
    }

    @Override
    public boolean isFloating() {
        return false;
    }

    @Override
    public void setFloating(boolean floating) {

    }

    @Override
    public boolean wantsToSurface() {
        return false;
    }

    @Override
    public void setWantsToSurface(boolean wantsToSurface) {

    }

    @Override
    public int getFloatTicks() {return this.floatTicks;}

    @Override
    public int getDryTicks() {
        return 0;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide) this.floatTicks = this.isFloating() ? this.floatTicks + 1 : 0;
    }
}
