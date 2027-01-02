package net.lemon.animalia.entity.custom.water;

import net.lemon.animalia.entity.ai.BottomDwellingGoal;
import net.lemon.animalia.entity.ai.FishFrySwimmingGoal;
import net.lemon.animalia.entity.aimove.BottomDwellingMoveControl;
import net.lemon.animalia.entity.bases.helpers.ActivityTime;
import net.lemon.animalia.entity.bases.FishBase;
import net.lemon.animalia.registry.ModEntities;
import net.lemon.animalia.registry.ModItems;
import net.lemon.animalia.registry.spawning.SpawnBand;
import net.lemon.animalia.util.AnimaliaFunctionUtil;
import net.lemon.animalia.util.HolonetEntities;
import net.lemon.animalia.util.Scannable;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.animatable.GeoEntity;

public class ToothfishEntity extends FishBase implements GeoEntity, Scannable {


    public ToothfishEntity(EntityType<? extends FishBase> entityType, Level level) {
        super(entityType, level);
        this.moveControl = new BottomDwellingMoveControl(this);
    }

    @Override
    public boolean useSmoothControl() {
        return false;
    }

    @Override
    public ActivityTime activityTime() {
        return ActivityTime.NONE;
    }

    public static AttributeSupplier setAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 4D)
                .add(Attributes.MOVEMENT_SPEED, 0.4f)
                .build();
    }

    @Override
    public SpawnBand spawnBand() {
        if(this.getType() == ModEntities.DISSOSTICHUS_ELEGINOIDES.get()) {
            return SpawnBand.DEEP;
        }
        return SpawnBand.SHALLOW;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(5, new FishFrySwimmingGoal(this, 1.0D, 40));
        this.goalSelector.addGoal(7, new BottomDwellingGoal(this, 1.0D, 160, 8, 4));
        super.registerGoals();
    }



    @Override
    public void travel(Vec3 pTravelVector) {
        this.setDeltaMovement(this.getDeltaMovement().scale(0.92D));
        super.travel(pTravelVector);
    }

    @Override
    public boolean shouldJumpOnFlop() {
        return false;
    }

    @Override
    public float genVarSizeMultiplier() {
        if (this.getType() == ModEntities.ELEGINOPS_MACLOVINUS.get()) {
            return AnimaliaFunctionUtil.getScaleForSize(38, 112);
        } else if (this.getType() == ModEntities.PERCOPHIS_BRASILIENSIS.get()) {
            return AnimaliaFunctionUtil.getScaleForSize(30, 68);
        }
        return AnimaliaFunctionUtil.getScaleForSize(37, this.genVarSize(70, 230, 100));
    }

    @Override
    public TagKey<Item> getFoodTag() {
        return ItemTags.FISHES;
    }

    /***
     * Eleginops maclovinus: Amphipod
     * Dissostichus eleginoides: Raw Fish
     * Percophis brasiliensis: Raw Fish
     */
    @Override
    public Item getBreedingItem() {
        if(this.getType() == ModEntities.ELEGINOPS_MACLOVINUS.get()) {
            return ModItems.AMPHIPOD.get();
        }
        return ModItems.RAW_FISH.get();
    }

    @Override
    public InteractionResult mobInteract(Player pPlayer, InteractionHand pHand) {
        return super.mobInteract(pPlayer, pHand);
    }

    @Override
    public AppName getApp() {
        return AppName.FISH;
    }

    @Override
    public Component getTrivia() {
        if (this.getType() == ModEntities.DISSOSTICHUS_ELEGINOIDES.get()) {
            return Component.translatable("trivia.wildlifeexplorers.dissostichus_eleginoides");
        } else if (this.getType() == ModEntities.ELEGINOPS_MACLOVINUS.get()) {
            return Component.translatable("trivia.wildlifeexplorers.eleginops_maclovinus");
        } else if (this.getType() == ModEntities.PERCOPHIS_BRASILIENSIS.get()){
            return Component.translatable("trivia.wildlifeexplorers.percophis_brasiliensis");
        } else {
            return Component.translatable("debug.wildlifeexplorers.trivia");
        }
    }

    @Override
    public Component getFamily() {
        if (this.getType() == ModEntities.DISSOSTICHUS_ELEGINOIDES.get()) {
            return Component.translatable("family.wildlifeexplorers.nototheniidae");
        } else if (this.getType() == ModEntities.ELEGINOPS_MACLOVINUS.get()) {
            return Component.translatable("family.wildlifeexplorers.eleginopidae");
        } else if (this.getType() == ModEntities.PERCOPHIS_BRASILIENSIS.get()){
            return Component.translatable("family.wildlifeexplorers.percophidae");
        } else {
            return Component.translatable("debug.wildlifeexplorers.family");
        }
    }

    @Override
    public Component getOrder() {
        return Component.translatable("order.wildlifeexplorers.perciformes");
    }

    @Override
    public int getScaleforGUI() {
        if (this.getType() == ModEntities.DISSOSTICHUS_ELEGINOIDES.get()) {
            return 22;
        } else if (this.getType() == ModEntities.ELEGINOPS_MACLOVINUS.get()) {
            return 20;
        } else if (this.getType() == ModEntities.PERCOPHIS_BRASILIENSIS.get()){
            return 22;
        } else {
            return Scannable.super.getScaleforGUI();
        }
    }

    @Override
    public int getScaleforDetailGUI() {
        int currScale = Scannable.super.getScaleforDetailGUI();
        if(this.getType() == ModEntities.ELEGINOPS_MACLOVINUS.get()) {
            currScale *= 0.95f;
        } else if(this.getType() == ModEntities.PERCOPHIS_BRASILIENSIS.get()) {
            currScale *= 0.52f;
        }

        return currScale;
    }

    @Override
    public int getScaleforHomeGUI() {
        if (this.getType() == ModEntities.ELEGINOPS_MACLOVINUS.get()) {
            return 28;
        } else if (this.getType() == ModEntities.PERCOPHIS_BRASILIENSIS.get()) {
            return 16;
        }
        return Scannable.super.getScaleforHomeGUI();
    }

    public static void registerHolonet(){
        HolonetEntities.register(ModEntities.DISSOSTICHUS_ELEGINOIDES, Scannable.AppName.FISH, "Perciformes");
        HolonetEntities.register(ModEntities.ELEGINOPS_MACLOVINUS, Scannable.AppName.FISH, "Perciformes");
        HolonetEntities.register(ModEntities.PERCOPHIS_BRASILIENSIS, Scannable.AppName.FISH, "Perciformes");
    }
}
