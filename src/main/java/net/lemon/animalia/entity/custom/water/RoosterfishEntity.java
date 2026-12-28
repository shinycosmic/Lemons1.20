//package net.lemon.animalia.entity.custom.water;
//
//import net.lemon.animalia.entity.ai.WaterStartleGoal;
//import net.lemon.animalia.entity.bases.helpers.ActivityTime;
//import net.lemon.animalia.entity.bases.FishBase;
//import net.lemon.animalia.registry.ModEntities;
//import net.lemon.animalia.registry.ModItems;
//import net.lemon.animalia.registry.spawning.SpawnBand;
//import net.lemon.animalia.util.AnimaliaFunctionUtil;
//import net.lemon.animalia.util.HolonetEntities;
//import net.lemon.animalia.util.Scannable;
//import net.minecraft.network.chat.Component;
//import net.minecraft.network.syncher.EntityDataAccessor;
//import net.minecraft.network.syncher.EntityDataSerializers;
//import net.minecraft.network.syncher.SynchedEntityData;
//import net.minecraft.tags.ItemTags;
//import net.minecraft.tags.TagKey;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.Mob;
//import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
//import net.minecraft.world.entity.ai.attributes.Attributes;
//import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.level.Level;
//import software.bernie.geckolib.animatable.GeoEntity;
//
//public class RoosterfishEntity extends FishBase implements GeoEntity, Scannable {
//
//    private static final EntityDataAccessor<Boolean> IS_STARTLED = SynchedEntityData.defineId(RoosterfishEntity.class, EntityDataSerializers.BOOLEAN);
//
//    private WaterStartleGoal startleGoal;
//
//    public RoosterfishEntity(EntityType<? extends FishBase> pEntityType, Level pLevel) {
//        super(pEntityType, pLevel);
//    }
//
//    protected void registerGoals() {
//        super.registerGoals();
//        this.goalSelector.getAvailableGoals().removeIf(g -> g.getGoal() instanceof AvoidEntityGoal);
//        this.startleGoal = new WaterStartleGoal(this, 5.0F, 2D, 100);
//        this.goalSelector.addGoal(4, this.startleGoal);
//    }
//
//    public int getEatLength() { return 5; }
//
//    @Override
//    protected void defineSynchedData(SynchedEntityData.Builder builder) {
//        super.defineSynchedData(builder);
//        builder.define(IS_STARTLED, false);
//    }
//
//    @Override
//    public boolean canRun() {
//        return true;
//    }
//
//    public boolean isStartled() {
//        return this.entityData.get(IS_STARTLED);
//    }
//
//    public void setStartled(boolean startled) {
//        this.entityData.set(IS_STARTLED, startled);
//    }
//
//    @Override
//    public void aiStep() {
//        super.aiStep();
//        if (!this.level().isClientSide) {
//            if (startleGoal.isActive() && !isStartled()) {
//                setStartled(true);
//            } else if (!startleGoal.isActive() && isStartled()) {
//                setStartled(false);
//            }
//        }
//    }
//
//    public static AttributeSupplier setAttributes() {
//        return Mob.createMobAttributes()
//                .add(Attributes.MAX_HEALTH, 8D)
//                .add(Attributes.MOVEMENT_SPEED, 0.8f)
//                .build();
//    }
//
//    @Override
//    public SpawnBand spawnBand() {
//        return SpawnBand.SHALLOW;
//    }
//
//    public float getSwimSpeed() {return this.isSwimFast() ? 4.5f : 2f;}
//
//    @Override
//    public int getRunCooldown() {return 150;}
//
//    @Override
//    public TagKey<Item> getFoodTag() {
//        return ItemTags.FISHES;
//    }
//
//    @Override
//    public Item getBreedingItem() {
//        return ModItems.RAW_FISH.get();
//    }
//
//    @Override
//    public ActivityTime activityTime() {
//        return ActivityTime.NONE;
//    }
//
//    @Override
//    public AppName getApp() {
//        return AppName.FISH;
//    }
//
//    @Override
//    public Component getTrivia() {
//        return Component.translatable("trivia.wildlifeexplorers.nematistius_pectoralis");
//    }
//
//    @Override
//    public Component getFamily() {
//        return Component.translatable("family.wildlifeexplorers.nematistiidae");
//    }
//
//    @Override
//    public Component getOrder() {
//        return Component.translatable("order.wildlifeexplorers.carangiformes");
//    }
//
//    @Override
//    public int getScaleforGUI() {
//        if (this.getType() == ModEntities.NEMATISTIUS_PECTORALIS.get()) {
//            return 18;
//        }
//        return Scannable.super.getScaleforGUI();
//    }
//
//    @Override
//    public int getScaleforDetailGUI() {
//        int currScale = Scannable.super.getScaleforDetailGUI();
//        return (int) (currScale * 0.8f);
//    }
//
//    public static void registerHolonet() {
//         HolonetEntities.register(ModEntities.NEMATISTIUS_PECTORALIS, Scannable.AppName.FISH, "Carangiformes");
//    }
//
//    @Override
//    public float genVarSizeMultiplier() {
//        if (this.getType() == ModEntities.NEMATISTIUS_PECTORALIS.get()) {
//            return AnimaliaFunctionUtil.getScaleForSize(41, this.genVarSize(160, 200, 180));
//        }
//        return 1;
//    }
//
//    @Override
//    protected boolean isSwimFast() {
//        return this.isStartled() || this.isRunning();
//    }
//}