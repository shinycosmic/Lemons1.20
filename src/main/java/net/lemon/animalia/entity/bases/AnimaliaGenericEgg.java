//package net.lemon.animalia.entity.bases;
//
//import net.lemon.animalia.registry.ModEntities;
//import net.lemon.animalia.util.IdRemapper;
//import net.minecraft.nbt.CompoundTag;
//import net.minecraft.network.syncher.EntityDataAccessor;
//import net.minecraft.network.syncher.EntityDataSerializers;
//import net.minecraft.network.syncher.SynchedEntityData;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.server.level.ServerLevel;
//import net.minecraft.world.InteractionHand;
//import net.minecraft.world.InteractionResult;
//import net.minecraft.world.entity.*;
//import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
//import net.minecraft.world.entity.ai.attributes.Attributes;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.level.Level;
//import org.jetbrains.annotations.Nullable;
//import software.bernie.geckolib.animatable.GeoEntity;
//import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
//import software.bernie.geckolib.animatable.instance.SingletonAnimatableInstanceCache;
//import software.bernie.geckolib.animation.AnimatableManager;
//
//import java.util.Collections;
//import java.util.UUID;
//
//public class AnimaliaGenericEgg extends LivingEntity implements GeoEntity {
//    public static final String SPECIES_TAG = "Species";
//    public static final String HATCH_TAG = "HatchTicks";
//    public static final String GUARDIAN_TAG = "Guardian";
//    public static final String SIZE_TAG = "Size";
//    private static final EntityDataAccessor<Float> SIZE = SynchedEntityData.defineId(AnimaliaGenericEgg.class, EntityDataSerializers.FLOAT);
//
//    private final AnimatableInstanceCache cache = new SingletonAnimatableInstanceCache(this);
//    @Nullable
//    private EntityType<?> species;
//    private int hatchTicks;
//    @Nullable
//    private UUID guardian;
//
//    public AnimaliaGenericEgg(EntityType<? extends LivingEntity> type, Level level) { super(type, level); }
//
//    public static AttributeSupplier setAttributes() { return LivingEntity.createLivingAttributes().add(Attributes.MAX_HEALTH, 1.0D).build(); }
//
//    public void setSpecies(@Nullable EntityType<?> species) { this.species = species; }
//
//    @Nullable
//    public EntityType<?> getSpecies() { return this.species; }
//
//    public void setHatchTicks(int ticks) { this.hatchTicks = ticks; }
//
//    public int getHatchTicks() { return this.hatchTicks; }
//
//    public void setGuardian(@Nullable UUID guardian) { this.guardian = guardian; }
//
//    @Nullable
//    public UUID getGuardian() { return this.guardian; }
//
//    public float getSize() { return this.entityData.get(SIZE); }
//
//    public void setSize(float size) { this.entityData.set(SIZE, size); }
//
//    @Override
//    protected void defineSynchedData(SynchedEntityData.Builder builder) {
//        super.defineSynchedData(builder);
//        builder.define(SIZE, 1.0f);
//    }
//
//    @Override
//    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
//        if (SIZE.equals(key)) {
//            this.refreshDimensions();
//        }
//        super.onSyncedDataUpdated(key);
//    }
//
//    @Override
//    public EntityDimensions getDimensions(Pose pose) {
//        EntityDimensions scaled = super.getDimensions(pose).scale(this.getSize());
//        float minSize = 0.2f;
//        float smallest = Math.min(scaled.width, scaled.height);
//        if (smallest < minSize) {
//            scaled = scaled.scale(minSize / smallest);
//        }
//        return scaled;
//    }
//
//    @Override
//    public void tick() {
//        super.tick();
//        if (!(this.level() instanceof ServerLevel server) || !this.isAlive() || this.species == null) return;
//        if (--this.hatchTicks <= 0) {
//            AnimaliaLandBase.spawnBaby(server, this.species, this.getX(), this.getY(), this.getZ(), this.guardian);
//            this.discard();
//        }
//    }
//
//    @Override
//    public InteractionResult interact(Player player, InteractionHand hand) {
//        if (!this.isAlive()) return InteractionResult.PASS;
//        if (!this.level().isClientSide) {
//            ItemStack stack = this.toItem();
//            if (!player.addItem(stack)) {
//                player.drop(stack, false);
//            }
//            this.discard();
//        }
//        return InteractionResult.sidedSuccess(this.level().isClientSide);
//    }
//
//    public ItemStack toItem() {
//        String name = BuiltInRegistries.ENTITY_TYPE.getKey(this.getType()).getPath();
//        ItemStack stack = new ItemStack(ModEntities.EGG_ITEM_MAP.get(name).get());
//        CompoundTag tag = stack.getOrCreateTag();
//        if (this.species != null) {
//            tag.putString(SPECIES_TAG, BuiltInRegistries.ENTITY_TYPE.getKey(this.species).toString());
//        }
//        tag.putInt(HATCH_TAG, this.hatchTicks);
//        if (this.guardian != null) {
//            tag.putUUID(GUARDIAN_TAG, this.guardian);
//        }
//        tag.putFloat(SIZE_TAG, this.getSize());
//        return stack;
//    }
//
//    @Override
//    public void addAdditionalSaveData(CompoundTag tag) {
//        super.addAdditionalSaveData(tag);
//        if (this.species != null) {
//            tag.putString(SPECIES_TAG, BuiltInRegistries.ENTITY_TYPE.getKey(this.species).toString());
//        }
//        tag.putInt(HATCH_TAG, this.hatchTicks);
//        if (this.guardian != null) {
//            tag.putUUID(GUARDIAN_TAG, this.guardian);
//        }
//        tag.putFloat(SIZE_TAG, this.getSize());
//    }
//
//    @Override
//    public void readAdditionalSaveData(CompoundTag tag) {
//        super.readAdditionalSaveData(tag);
//        this.species = readType(tag.getString(SPECIES_TAG));
//        this.hatchTicks = tag.getInt(HATCH_TAG);
//        this.guardian = tag.hasUUID(GUARDIAN_TAG) ? tag.getUUID(GUARDIAN_TAG) : null;
//        this.setSize(tag.contains(SIZE_TAG) ? tag.getFloat(SIZE_TAG) : 1.0f);
//    }
//
//    @Nullable
//    public static EntityType<?> readType(String id) {
//        if (id.isEmpty()) return null;
//        ResourceLocation key = ResourceLocation.tryParse(IdRemapper.migrate(id));
//        return key == null ? null : BuiltInRegistries.ENTITY_TYPE.getValue(key);
//    }
//
//    @Override
//    public Iterable<ItemStack> getArmorSlots() { return Collections.emptyList(); }
//
//    @Override
//    public ItemStack getItemBySlot(EquipmentSlot slot) { return ItemStack.EMPTY; }
//
//    @Override
//    public void setItemSlot(EquipmentSlot slot, ItemStack stack) {}
//
//    @Override
//    public HumanoidArm getMainArm() { return HumanoidArm.RIGHT; }
//
//    @Override
//    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {}
//
//    @Override
//    public AnimatableInstanceCache getAnimatableInstanceCache() { return this.cache; }
//}