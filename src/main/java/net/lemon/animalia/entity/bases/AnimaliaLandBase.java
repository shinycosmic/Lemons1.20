package net.lemon.animalia.entity.bases;

import net.lemon.animalia.config.Config;
import net.lemon.animalia.entity.ai.*;
import net.lemon.animalia.entity.aimove.ClimberMoveControl;
import net.lemon.animalia.entity.bases.helpers.*;
import net.lemon.animalia.entity.navigation.ClimberPathNavigation;
import net.lemon.animalia.item.FishEggItem;
import net.lemon.animalia.registry.ModEntities;
import net.lemon.animalia.registry.ModItems;
import net.lemon.animalia.registry.ModTags;
import net.lemon.animalia.registry.spawning.SpawnBand;
import net.lemon.animalia.util.Scannable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForgeMod;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animatable.instance.SingletonAnimatableInstanceCache;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.PlayState;

import java.util.EnumSet;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Predicate;

import static net.lemon.animalia.entity.bases.AnimaliaBreedableWater.*;

public abstract class AnimaliaLandBase extends Animal implements GeoEntity, IActivityTime, IFoodEater, IIdles, IGrazer, IDimorphism, ICanSleep, ICanClimb, IBold, IRunner, ISizeMult {
    private static final EntityDataAccessor<Integer> GENDER = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> VAR_COLOR = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> VAR_SIZE_MULTIPLIER = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Boolean> IS_EATING = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> IS_HIDING = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> HIDE_PHASE = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> IS_GRAZING = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> BODY_IDLE = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> TWITCH_IDLE = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> IS_PREGNANT = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> IS_RUNNING = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> SLEEP_PHASE = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> SLEEP_IDLE = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Byte> CLIMB_DATA = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.BYTE);
    private static final EntityDataAccessor<Boolean> IS_PASSIVE = SynchedEntityData.defineId(AnimaliaLandBase.class, EntityDataSerializers.BOOLEAN);

    private final AnimatableInstanceCache cache = new SingletonAnimatableInstanceCache(this);
    private int grazeTicks = 0;
    private int wantsToGrazeUntil;
    private int eatTicks = 0;
    private int hideTicks = 0;
    private int hideCooldown = 0;
    private int hideTransitionInTicks = 0;
    private int hideTransitionOutTicks = 0;
    public boolean wantsToHide = false;
    public int cooldown = 0;
    public int growthTicks = -12000;
    private int idleDisplayTicks;
    private int twitchIdleTicks;
    private boolean wantsToClimb;
    private boolean bold;
    private boolean guardingEgg;
    @Nullable
    private UUID parent;

    protected AnimaliaLandBase(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
        if (this.usesClimbing()) {
            this.moveControl = new ClimberMoveControl(this);
        }
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return this.usesClimbing() ? new ClimberPathNavigation(this, level) : super.createNavigation(level);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(GENDER, 0);
        builder.define(VAR_COLOR, 0);
        builder.define(VAR_SIZE_MULTIPLIER, 1.0f);
        builder.define(IS_EATING, false);
        builder.define(IS_GRAZING, false);
        builder.define(IS_HIDING, false);
        builder.define(HIDE_PHASE, 0);
        builder.define(BODY_IDLE, -1);
        builder.define(TWITCH_IDLE, -1);
        builder.define(IS_PREGNANT, false);
        builder.define(IS_RUNNING, false);
        builder.define(SLEEP_PHASE, 0);
        builder.define(SLEEP_IDLE, -1);
        builder.define(CLIMB_DATA, (byte) 0);
        builder.define(IS_PASSIVE, false);

    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (VAR_SIZE_MULTIPLIER.equals(key)) {
            this.refreshDimensions();
        }
        super.onSyncedDataUpdated(key);
    }

    public String getScientificName() {
        return Scannable.getScientificName(this.getType());
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new BreedGoal(this, 1.15D));
        this.goalSelector.addGoal(2, new SpawnChildGoal(this, 1.0D, 12));
        this.goalSelector.addGoal(2, new SleepGoal(this));
        if (this.guardsEgg()) this.goalSelector.addGoal(3, new StayNearEggGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new TemptGoal(this, 1.0D, this.foodIngredients(), false));
        if (this.babyFollowsParent()) this.goalSelector.addGoal(5, new FollowParentGoal(this, 1.25D));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        if (this.canRun()) this.goalSelector.addGoal(6, new RandomRunGoal(this));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        super.registerGoals();
    }

    public int getSleepPhase(){
        return this.entityData.get(SLEEP_PHASE);
    }

    @Override
    public void setSleepPhase(int phase) {
        this.entityData.set(SLEEP_PHASE, phase);
    }

    @Override
    public int getCurrentSleepIdle() {
        return this.entityData.get(SLEEP_IDLE);
    }

    @Override
    public void setCurrentSleepIdle(int sleepIdleId) {
        this.entityData.set(SLEEP_IDLE, sleepIdleId);
    }

    @Override
    public boolean canStartSleeping() {
        return ICanSleep.super.canStartSleeping() && !this.isGrazing() && !this.isEating()
                && !this.isInLove() && !this.isMovementLockedByIdle() && !(this instanceof IFeedBaby feeder && feeder.isFeeding());
    }

    @Override
    public byte getClimbData() {
        return this.entityData.get(CLIMB_DATA);
    }

    @Override
    public void setClimbData(byte data) {
        this.entityData.set(CLIMB_DATA, data);
    }

    @Override
    public boolean wantsToClimb() {
        return this.wantsToClimb;
    }

    @Override
    public void setWantsToClimb(boolean wantsToClimb) {
        this.wantsToClimb = wantsToClimb;
    }

    public boolean babyFollowsParent() {
        return true;
    }

    public Ingredient foodIngredients() {
        return Ingredient.of(getFoodTag());
    }

    public boolean isBreedingItem(ItemStack stack) {
        return stack.is(getBreedingItem());
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return this.isBreedingItem(stack);
    }

    public abstract Item getBreedingItem();

    @Override
    public boolean eats(ItemStack stack) {
        return stack.is(getFoodTag());
    }

    @Override
    public int eatAge() {
        return this.getAge();
    }

    @Override
    public void setEatAge(int age) {
        this.setAge(age);
    }

    public void setIsPassive(boolean configValue) {
        this.entityData.set(IS_PASSIVE, configValue);
    }

    public boolean getIsPassive() {
        return this.entityData.get(IS_PASSIVE);
    }

    public boolean isThreat(LivingEntity entity) {
        if (!Config.TRUST_PLAYER.get() || !this.getIsPassive()) {
            return true;
        }
        return !(entity instanceof Player) && entity.getType().is(ModTags.EntityTypes.PREDATORS);
    }

    public void tryTrust() {
        if (!this.level().isClientSide && Config.TRUST_PLAYER.get() && !this.getIsPassive() && this.random.nextInt(5) == 0) {
            this.setIsPassive(true);
            ((ServerLevel) this.level()).sendParticles(ParticleTypes.HEART, this.getX(), this.getY(0.5D), this.getZ(), 5, 0.3D, 0.3D, 0.3D, 0.0D);
        }
    }

    protected SoundEvent getAmbientSound() {
        if(this.isAsleep() || this.isHiding()) {return null;}
        return SoundEvents.RABBIT_AMBIENT;
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    protected SoundEvent getHurtSound(DamageSource pDamageSource) {
        return null;
    }

    protected SoundEvent getDeathSound() {
        return null;
    }

    public boolean isEating() {
        return this.entityData.get(IS_EATING);
    }

    public void setEating(boolean eating) {
        this.entityData.set(IS_EATING, eating);
    }

    public void startEating() {
        this.setEating(true);
        this.eatTicks = this.getEatLength();
    }

    @Override
    public boolean isGrazableBlock(BlockState state) {
        return false;
    }

    public boolean isGrazing() {
        return this.entityData.get(IS_GRAZING);
    }

    public void setGrazing(boolean grazing) {
        this.entityData.set(IS_GRAZING, grazing);
    }

    public void startGrazing() {
        this.setGrazing(true);
        this.grazeTicks = this.getGrazeLength();
    }

    public boolean canGraze() {
        return this.onGround() && !this.isInWater() && !this.isHiding() && !this.isEating() && !this.isInLove()
                && !this.isMovementLockedByIdle() && !(this.isAsleep());
    }

    public boolean wantsToGraze() {
        return this.tickCount < this.wantsToGrazeUntil;
    }

    public void grazeWindow(int ticks) {
        this.wantsToGrazeUntil = this.tickCount + ticks;
    }

    public void clearWantsToGraze() {
        this.wantsToGrazeUntil = 0;
    }

    public float getVarSizeMultiplier() {
        return this.entityData.get(VAR_SIZE_MULTIPLIER);
    }

    /// Call this from classes to set a multiplier
    public void setVarSizeMultiplier(float sizeMult) {
        this.entityData.set(VAR_SIZE_MULTIPLIER, sizeMult);
        this.refreshDimensions();
    }

    public int getVarColor() {
        return this.entityData.get(VAR_COLOR);
    }

    public void setVarColor(int i) {
        this.entityData.set(VAR_COLOR, i);
    }

    @Override
    public int getGender() {return Mth.clamp(this.entityData.get(GENDER), 0, 2);}

    @Override
    public void setGender(int i) {this.entityData.set(GENDER, i);}

    @Override
    public boolean isBold() {return this.bold;}

    @Override
    public void setBold(boolean bold) {this.bold = bold;}

    public int getEatLength() { return 20; }

    public boolean onHideableBlock(AnimaliaLandBase mob) {
        if (mob.waterBlocking()) {
            return false;
        }
        BlockPos pos = mob.blockPosition().below();
        BlockState blockState = mob.level().getBlockState(pos);
        return blockState.is(BlockTags.DIRT) || blockState.is(BlockTags.SAND) || blockState.is(BlockTags.LUSH_GROUND_REPLACEABLE);
    }

    public boolean waterBlocking() {
        return this.isUnderWater() && this.canDrownInFluidType(NeoForgeMod.WATER_TYPE.value());
    }

    public static boolean isLand(Level level, BlockPos pos) {
        return isFloor(level, pos) && level.getFluidState(pos).isEmpty();
    }

    public static boolean isFloor(Level level, BlockPos pos) {
        return level.getBlockState(pos).getCollisionShape(level, pos).isEmpty()
                && !level.getBlockState(pos.below()).getCollisionShape(level, pos.below()).isEmpty();
    }

    protected boolean isMovementLocked(){
        return this.isMovementLockedByIdle() || this.isGrazing() || this instanceof IFeedBaby feeder && feeder.getFeedPhase() == IFeedBaby.FEED_PHASE_FEEDING;
    }

    public boolean canHide() {
        return false;
    }

    public int getHideLength() {
        return 100;
    }

    public int getHideCooldown() {
        return 600 + random.nextInt(2000);
    }

    public int getHideTicks() {
        return this.hideTicks;
    }

    public int getHidePhase() {
        return this.entityData.get(HIDE_PHASE);
    }

    public void setHidePhase(int phase) {
        this.entityData.set(HIDE_PHASE, phase);
    }

    /** Override in subclass. Ticks for the burrowing-in animation. */
    public int getHideTransitionInLength() {
        return 20;
    }

    /** Override in subclass. Ticks for the surfacing animation. */
    public int getHideTransitionOutLength() {
        return 20;
    }

    public boolean isHiding() {
        return this.entityData.get(IS_HIDING);
    }

    public void setHiding(boolean hiding) {
        this.entityData.set(IS_HIDING, hiding);
    }

    /***
     * Override this method to add special conditions such as hiding in plants.
     */
    public boolean canStartHiding() {return this.canHide() && !this.isHiding() && !this.waterBlocking() && this.hideCooldown <= 0;}

    public boolean isFast() {
        double speed = this.getDeltaMovement().horizontalDistance();
        double baseSpeed = this.getAttributeValue(Attributes.MOVEMENT_SPEED);
        return speed > baseSpeed * 1.5;
    }

    public float getBabyScale() {
        return 0.3f;
    }

    @Override
    protected EntityDimensions getDefaultDimensions(Pose pose) {
        float scale = this.getVarSizeMultiplier();
        if (this.isBaby()) {
            scale *= getBabyScale();
        }
        EntityDimensions scaled = super.getDefaultDimensions(pose).scale(scale);
        float minSize = 0.2f;
        float smallest = Math.min(scaled.width(), scaled.height());
        if (smallest < minSize) {
            scaled = scaled.scale(minSize / smallest);
        }
        return EntityDimensions.scalable(scaled.width(), scaled.height()).withEyeHeight(scaled.height() * 0.65F);
    }

    /***
     * same as the water version
     */
    public float genVarSizeMultiplier() {
        return 1;
    }

    public float genVarSize(float min, float max, float mode) {
        float u = this.random.nextFloat();
        float c = (mode - min) / (max - min);

        if (u < c) {
            return min + (float) Math.sqrt(u * (max - min) * (mode - min));
        } else {
            return max - (float) Math.sqrt((1 - u) * (max - min) * (max - mode));
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        pCompound.putFloat("VarSize", this.getVarSizeMultiplier());
        pCompound.putInt("Gender", this.getGender());
        pCompound.putBoolean("Bold", this.isBold());
        pCompound.putInt("VarColor", this.getVarColor());
        pCompound.putBoolean("IsPregnant", this.isPregnant());
        if (this.parent != null) {
            pCompound.putUUID("Parent", this.parent);
        }
        pCompound.putBoolean("IsPassive", this.getIsPassive());
        if (this.usesClimbing()) {
            pCompound.putByte("ClimbData", this.getClimbData());
        }
        if(this.canHide()) {
            pCompound.putInt("HidePhase", this.getHidePhase());
            pCompound.putInt("HideTicks", this.hideTicks);
            pCompound.putInt("HideCooldown", this.hideCooldown);
            pCompound.putInt("HideTransitionInTicks", this.hideTransitionInTicks);
            pCompound.putInt("HideTransitionOutTicks", this.hideTransitionOutTicks);
            pCompound.putBoolean("WantsToHide", this.wantsToHide);
            pCompound.putBoolean("IsHiding", this.isHiding());
        }
        super.addAdditionalSaveData(pCompound);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        this.setGender(pCompound.getInt("Gender"));
        this.setVarColor(pCompound.getInt("VarColor"));
        this.setPregnant(pCompound.getBoolean("IsPregnant"));
        this.parent = pCompound.hasUUID("Parent") ? pCompound.getUUID("Parent") : null;
        this.setIsPassive(pCompound.getBoolean("IsPassive"));
        if (this.usesClimbing()) {
            this.setClimbData(pCompound.getByte("ClimbData"));
        }
        if(this.canHide()) {
            this.setHiding(pCompound.getBoolean("IsHiding"));
            this.setHidePhase(PHASE_NONE);
            this.setHiding(false);
            this.hideTicks = 0;
            this.hideTransitionInTicks = 0;
            this.hideTransitionOutTicks = 0;
            this.wantsToHide = false;
            this.hideCooldown = pCompound.getInt("HideCooldown") > 0
                    ? pCompound.getInt("HideCooldown")
                    : (this.canHide() ? 100 + random.nextInt(200) : 0);
        }
        if (!pCompound.contains("VarSize")) {
            this.setVarSizeMultiplier(this.genVarSizeMultiplier());
        } else {
            this.setVarSizeMultiplier(pCompound.getFloat("VarSize")); }
        if (!pCompound.contains("Bold")) {
            this.setBold(this.random.nextFloat() < this.boldChance());
        } else {
            this.setBold(pCompound.getBoolean("Bold"));
        }
        super.readAdditionalSaveData(pCompound);
    }

    public boolean isActuallyMoving() {
        return this.walkAnimation.isMoving();
    }

    public boolean hurt(DamageSource source, float amount) {
        if (this.isInvulnerableTo(source)) {
            return false;
        } else {
            if (!this.level().isClientSide && this.getHidePhase() != PHASE_NONE) {
                this.setHidePhase(PHASE_NONE);
                this.setHiding(false);
                this.hideTicks = 0;
                this.hideTransitionInTicks = 0;
                this.hideTransitionOutTicks = 0;
                this.wantsToHide = false;
                this.hideCooldown = this.getHideCooldown();
            }
            if (!this.level().isClientSide && this.isMovementLockedByIdle()) {
                this.setIdleTicks(0);
                this.setCurrRegIdle(-1);
                this.onMovementLockingIdleEnd();
            }
            if (!this.level().isClientSide && this.isAsleep()) {
                this.setSleepPhase(SLEEP_PHASE_NONE);
                this.setCurrentSleepIdle(-1);
            }
            if (!this.level().isClientSide && this.isAttached()) {
                this.detach();
            }
            return super.hurt(source, amount);
        }
    }

    @Override
    public int getIdleTicks() {
        return this.idleDisplayTicks;
    }

    @Override
    public void setIdleTicks(int ticks) {
        this.idleDisplayTicks = ticks;
    }

    @Override
    public int getTwitchTicks() {
        return this.twitchIdleTicks;
    }

    @Override
    public void setTwitchTicks(int ticks) {
        this.twitchIdleTicks = ticks;
    }

    @Override
    public int getCurrRegIdle() {
        return this.entityData.get(BODY_IDLE);
    }

    @Override
    public void setCurrRegIdle(int displayId) {
        this.entityData.set(BODY_IDLE, displayId);
    }

    @Override
    public int getCurrTwitchIdle() {
        return this.entityData.get(TWITCH_IDLE);
    }

    @Override
    public void setCurrTwitchIdle(int displayId) {
        this.entityData.set(TWITCH_IDLE, displayId);
    }

    @Override
    public boolean canPlayIdle() {
        return IIdles.super.canPlayIdle() && !this.isHiding() && !this.isGrazing() && !this.isAttached()
                && !(this instanceof IFeedBaby feeder && feeder.isFeeding());
    }

    @Override
    public boolean isAtRest(PathfinderMob mob) {
        return IIdles.super.isAtRest(mob) && this.onGround();
    }

    @Override
    public boolean causeFallDamage(float distance, float multiplier, DamageSource source) {
        return !this.usesClimbing() && super.causeFallDamage(distance, multiplier, source);
    }

    @Override
    public void travel(Vec3 pTravelVector) {
        if (this.isAttached()) {
            if (this.isEffectiveAi()) {
                this.climbTravel(this.isMovementLocked() ? Vec3.ZERO : pTravelVector);
            }
            this.calculateEntityAnimation(true);
            return;
        }
        if (this.isMovementLocked()) {
            super.travel(Vec3.ZERO);
            return;
        }
        super.travel(pTravelVector);
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (this.usesClimbing()) {
            if (this.waterBlocking()) {
                this.detach();
            } else {
                this.tickClimb();
            }
            if (!this.onGround()) {
                this.resetFallDistance();
            }
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();

        if (!this.level().isClientSide && this.cooldown > 0) {
            --this.cooldown;
        }

        if (!this.level().isClientSide) {
            this.tickIdle(this);
        }

        if (!this.level().isClientSide && this instanceof IFeedBaby feeder && feeder.getFeedPhase() == IFeedBaby.FEED_PHASE_FEEDING
                && (feeder.getFeedPartner() == null || !feeder.getFeedPartner().isAlive())) {
            feeder.setFeedPartner(null);
            feeder.setFeedPhase(IFeedBaby.FEED_PHASE_NONE);
        }

        if (!this.level().isClientSide && this instanceof IFeedBaby feeder && feeder.getFeedPartner() != null) {
            AnimaliaLandBase partner = feeder.getFeedPartner();
            float yaw = (float) (Mth.atan2(partner.getZ() - this.getZ(), partner.getX() - this.getX()) * Mth.RAD_TO_DEG) - 90.0F;
            this.setYRot(Mth.approachDegrees(this.getYRot(), yaw, 10.0F));
            this.yBodyRot = Mth.approachDegrees(this.yBodyRot, yaw, 10.0F);
            this.yHeadRot = this.yBodyRot;
        } else if (!this.level().isClientSide && (this.isMovementLocked())) {
            this.setYRot(this.yRotO);
            this.yBodyRot = this.yBodyRotO;
            this.yHeadRot = this.yHeadRotO;
        }

        if (this.isAttached()) {
            Direction face = this.getClimbFace();
            if (face.getAxis().isHorizontal()) {
                float yaw = face.toYRot();
                this.setYRot(Mth.approachDegrees(this.getYRot(), yaw, 10.0F));
                this.yBodyRot = Mth.approachDegrees(this.yBodyRot, yaw, 10.0F);
                this.yHeadRot = Mth.approachDegrees(this.yHeadRot, yaw, 10.0F);
            }
        }

        if (!this.level().isClientSide && this.eatTicks > 0) {
            --this.eatTicks;
            if (this.eatTicks <= 0) {
                this.setEating(false);
            }
        }

        if (!this.level().isClientSide && this instanceof IFeedBaby feeder && !feeder.isFeeding() && !this.isEating() && !this.getMainHandItem().isEmpty()) {
            this.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
        }

        if (!this.level().isClientSide && this.grazeTicks > 0) {
            this.grazeTicks = this.waterBlocking() ? 0 : this.grazeTicks - 1;
            if (this.grazeTicks <= 0) {
                this.setGrazing(false);
            }
        }

        if (!this.level().isClientSide && this.canHide()) {
            if (this.hideCooldown > 0) {
                --this.hideCooldown;
            }

            if (this.waterBlocking() && this.getHidePhase() != PHASE_NONE) {
                this.setHidePhase(PHASE_NONE);
                this.setHiding(false);
                this.hideTicks = 0;
                this.hideTransitionInTicks = 0;
                this.hideTransitionOutTicks = 0;
                this.wantsToHide = false;
                this.hideCooldown = this.getHideCooldown();
            }

            int phase = this.getHidePhase();

            switch (phase) {
                case PHASE_NONE:
                    if (this.wantsToHide) {
                        if (this.onGround() && this.onHideableBlock(this)) {
                            this.setHidePhase(PHASE_BURROWING);
                            this.setHiding(true);
                            this.hideTransitionInTicks = this.getHideTransitionInLength();
                            this.getNavigation().stop();
                            this.wantsToHide = false;
                        } else if (this.onGround()) {
                            this.wantsToHide = false;
                            this.hideCooldown = (int) (this.getHideCooldown() * 0.25f);
                        }
                    } else if (this.canStartHiding()) {
                        this.wantsToHide = true;
                    }
                    break;

                case PHASE_BURROWING:
                    this.getNavigation().stop();
                    --this.hideTransitionInTicks;
                    if (this.hideTransitionInTicks <= 0) {
                        this.setHidePhase(PHASE_BURROWED);
                        this.hideTicks = this.getHideLength();
                    }
                    break;

                case PHASE_BURROWED:
                    this.getNavigation().stop();
                    --this.hideTicks;
                    if (this.hideTicks <= 0) {
                        this.setHidePhase(PHASE_SURFACING);
                        this.hideTransitionOutTicks = this.getHideTransitionOutLength();
                    }
                    break;

                case PHASE_SURFACING:
                    this.getNavigation().stop();
                    --this.hideTransitionOutTicks;
                    if (this.hideTransitionOutTicks <= 0) {
                        this.setHidePhase(PHASE_NONE);
                        this.setHiding(false);
                        this.hideCooldown = this.getHideCooldown();
                    }
                    break;
            }
        }

        int i = this.getAge();
        if (i == 0) {
            this.refreshDimensions();
        }
    }

    public AnimaliaEggTypes getEggType() {
        return AnimaliaEggTypes.LIVE_BIRTH;
    }

    @Override
    public boolean canMate(Animal otherAnimal) {
        return otherAnimal.getType() == this.getType() && super.canMate(otherAnimal);
    }

    @Override
    public void spawnChildFromBreeding(ServerLevel level, Animal mate) {
        AnimaliaLandBase mother = (AnimaliaLandBase) this.pickEggGuardian(mate);
        if (mother.isInWater() == mother.laysInWater()) {
            mother.birthSelector(mother.getEggType(), level, mother == this ? mate : this);
        } else {
            mother.setPregnant(true);
        }
        this.setAge(6000);
        this.resetLove();
        mate.setAge(6000);
        mate.resetLove();
    }

    public void birthSelector(AnimaliaEggTypes type, ServerLevel level, @Nullable Animal mate) {
        switch (type) {
            case ITEM_EGG:
                this.dropEggItem();
                break;
            case LIVE_BIRTH:
                this.giveBirth(level);
                break;
            case BLOCK_EGG:
                this.dropEggItem(); //TODO implement layEggInNest()
                break;
            case ENTITY_EGG:
                this.layEggEntity(level, mate);
                break;
        }
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob otherParent) {
        return null;
    }

    public void giveBirth(ServerLevel level) {
        if (spawnBaby(level, this.getType(), this.getX(), this.getY(), this.getZ(), this.getUUID())) {
            this.giveXp(level);
        }
    }

    public static boolean spawnBaby(ServerLevel level, EntityType<?> type, double x, double y, double z, @Nullable UUID parent) {
        if (!(type.create(level) instanceof AnimaliaLandBase baby)) return false;

        baby.setBaby(true);
        baby.setParent(parent);
        baby.moveTo(x, y, z, level.random.nextFloat() * 360.0F, 0.0F);
        baby.setVarSizeMultiplier(baby.genVarSizeMultiplier());
        baby.setGender(baby.getRandom().nextInt(2));
        baby.setBold(baby.getRandom().nextFloat() < baby.boldChance());
        level.addFreshEntityWithPassengers(baby);
        return true;
    }

    public void giveXp(ServerLevel level) {
        if (level.getGameRules().getBoolean(GameRules.RULE_DOMOBLOOT)) {
            level.addFreshEntity(new ExperienceOrb(level, this.getX(), this.getY(), this.getZ(), this.random.nextInt(7) + 1));
        }
    }

    public AnimaliaEntityEggVar getEggVariant() {
        return AnimaliaEntityEggVar.MEDIUM;
    }

    public int hatchTicks() {
        return 12000;
    }

    public boolean guardsEgg() {return false;}

    public void layEggEntity(ServerLevel level, @Nullable Animal mate) {
        AnimaliaGenericEgg egg = this.getEggVariant().getType().create(level);
        if (egg == null) return;

        egg.setSpecies(this.getType());
        egg.setHatchTicks(this.hatchTicks());
        egg.setSize(this.eggSize());
        egg.setGuardian(this.getUUID());
        Vec3 pos = this.position().add(Vec3.directionFromRotation(0.0F, this.yBodyRot).scale((this.getBbWidth() + egg.getBbWidth()) / 2.0D));
        if (!this.canLayAt(BlockPos.containing(pos))) pos = this.position();
        egg.moveTo(pos.x, pos.y, pos.z, this.random.nextFloat() * 360.0F, 0.0F);
        level.addFreshEntity(egg);
        this.giveXp(level);
    }

    public Animal pickEggGuardian(@Nullable Animal mate) {
        if (mate == null) return this;
        if (this instanceof Scannable scannable && scannable.hasDimorphism() && mate instanceof AnimaliaLandBase other) {
            if (this.getGender() == 0 && other.getGender() != 0) return this;
            if (other.getGender() == 0 && this.getGender() != 0) return other;
        }
        return this.random.nextBoolean() ? this : mate;
    }

    public boolean isPregnant() {
        return this.entityData.get(IS_PREGNANT);
    }

    void setPregnant(boolean isPregnant) {
        this.entityData.set(IS_PREGNANT, isPregnant);
    }

    public boolean isGuardingEgg() {return this.guardingEgg;}

    public void setGuardingEgg(boolean guardingEgg) {this.guardingEgg = guardingEgg;}

    @Nullable
    public UUID getParent() {return this.parent;}

    public void setParent(@Nullable UUID parent) {this.parent = parent;}

    public boolean isRunning() { return this.entityData.get(IS_RUNNING); }

    public void setRunning(boolean running) { this.entityData.set(IS_RUNNING, running); }

    public float getWalkSpeed() {
        return 1.0f;
    }

    @Override
    public float getSpeed() {
        return super.getSpeed() * this.getWalkSpeed();
    }

    @Nullable
    public SpawnBand spawnBand() {
        return null;
    }

    public float spawnChance() {
        return 1.0F;
    }

    @Override
    public boolean checkSpawnRules(LevelAccessor level, MobSpawnType reason) {
        if (reason != MobSpawnType.NATURAL && reason != MobSpawnType.CHUNK_GENERATION) {
            return super.checkSpawnRules(level, reason);
        }
        if (this.random.nextFloat() >= this.spawnChance()) {
            return false;
        }
        SpawnBand band = this.spawnBand();
        return band == null ? super.checkSpawnRules(level, reason) : band.test(level, this.blockPosition());
    }
    /**
     * TODO Edit this method so it drops LandEggItem. These item eggs are used for insects and such.
     * Birds and lizards lay eggs in mounds/nests
     * 10/30/2026 - One of these days.... sigh
     * @return
     */
    public Item getEggItem() {
        return ModItems.FISH_EGG.get();
    }

    public void dropEggItem() {
        if (this.level().isClientSide) return;

        ItemStack egg = new ItemStack(getEggItem());
        FishEggItem.setEntity(egg, this.getType());
        this.spawnAtLocation(egg);
    }

    @Override
    public boolean canFallInLove() {
        return super.canFallInLove() && !this.isPregnant();
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);
        int i = this.getAge();

        if (!this.level().isClientSide && i == 0 && this.canFallInLove() && this.isBreedingItem(itemstack)) {
            this.usePlayerItem(player, hand, itemstack);
            this.setInLove(player);
            return InteractionResult.SUCCESS;
        }

        float healAmount = itemstack.getFoodProperties(this) != null
                ? Objects.requireNonNull(itemstack.getFoodProperties(this)).nutrition() : 2;
        if (this instanceof IFeedBaby feeder && (this.eats(itemstack) || this.isFood(itemstack))) {
            if (this.isBaby() || this.isAsleep() || this.isEating() || feeder.isFeeding()) {
                return InteractionResult.PASS;
            }
            if (!this.level().isClientSide && this.isInWater()) {
                this.usePlayerItem(player, hand, itemstack);
                this.tryTrust();
                this.heal(healAmount);
            } else if (!this.level().isClientSide) {
                this.setItemSlot(EquipmentSlot.MAINHAND, itemstack.copyWithCount(1));
                this.setDropChance(EquipmentSlot.MAINHAND, 0.0F);
                this.usePlayerItem(player, hand, itemstack);
                this.tryTrust();
                feeder.setFeedNutrition(healAmount);
                this.triggerAnim("eat_controller", "grab");
                if (this.onGround() && !this.isInLove() && FeedBabyGoal.findOwnBaby(this) != null) {
                    feeder.setFeedPhase(IFeedBaby.FEED_PHASE_CARRY);
                } else {
                    this.heal(healAmount);
                    this.startEating();
                }
            }
            return InteractionResult.CONSUME;
        }
        if (this.eats(itemstack)) {
            this.usePlayerItem(player, hand, itemstack);
            this.heal(healAmount);
            this.startEating();
            this.tryTrust();
            this.ageUpFromFood();
            return InteractionResult.CONSUME;
        }
        return super.mobInteract(player, hand);
    }

    public float eggSize() {
        return 1.0f;
    }

    public boolean laysInWater() {return false;}

    public boolean canLayAt(BlockPos pos) {
        return this.laysInWater() ? this.level().getFluidState(pos).is(FluidTags.WATER) : isLand(this.level(), pos);
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason, @Nullable SpawnGroupData spawnData) {
        this.setGender(this.random.nextInt(2));
        this.setBold(this.random.nextFloat() < this.boldChance());
        this.setVarSizeMultiplier(this.genVarSizeMultiplier());
        return super.finalizeSpawn(level, difficulty, reason, spawnData);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "eat_controller", 0, this::eatPredicate)
                .triggerableAnim("grab", RawAnimation.begin().then("grab", Animation.LoopType.PLAY_ONCE)));
    }

    protected <T extends GeoAnimatable> PlayState predicate(AnimationState<T> state) {
        AnimationController<T> controller = state.getController();
        controller.transitionLength(5);
        controller.setAnimationSpeed(1.0D);
        if (this instanceof IFeedBaby feeder && feeder.getFeedPhase() == IFeedBaby.FEED_PHASE_FEEDING) {
            controller.setAnimation(RawAnimation.begin().then("feed", Animation.LoopType.PLAY_ONCE));
            return PlayState.CONTINUE;
        }
        if (this.specialAnim(controller)) {
            return PlayState.CONTINUE;
        }
        if (this.isRunning()) {
            controller.setAnimation(RawAnimation.begin().then("run", Animation.LoopType.LOOP));
            return PlayState.CONTINUE;
        }
        if (this.isActuallyMoving()) {
            controller.setAnimation(RawAnimation.begin().then("walk", Animation.LoopType.LOOP));
            return PlayState.CONTINUE;
        }
        if (this.hasStill()) {
            controller.setAnimation(RawAnimation.begin().then("still", Animation.LoopType.LOOP));
            return PlayState.CONTINUE;
        }
        return PlayState.STOP;
    }

    protected <T extends GeoAnimatable> boolean specialAnim(AnimationController<T> controller) {
        return false;
    }

    protected boolean hasStill() {
        return false;
    }

    protected <T extends GeoAnimatable> PlayState eatPredicate(AnimationState<T> state) {
        if (this.isEating() && !this.isBaby()) {
            state.getController().setAnimation(RawAnimation.begin().then("eat", Animation.LoopType.PLAY_ONCE));
            return PlayState.CONTINUE;
        }
        return PlayState.STOP;
    }

    public static class SpawnChildGoal extends FindNearestBlockGoal {
        private final AnimaliaLandBase parent;

        public SpawnChildGoal(AnimaliaLandBase mob, double speedMult, int searchRange) {
            super(mob, speedMult, searchRange, pos -> true, TargetLocation.IN, 1, false);
            this.parent = mob;
        }

        @Override
        public boolean isInterruptable() {
            return true;
        }

        @Override
        protected boolean hasArrived(BlockPos standPos) {
            return this.parent.laysInWater() ? super.hasArrived(standPos) : this.mob.onGround() && !this.mob.isInWater();
        }

        @Override
        protected boolean passCheck() {
            return this.parent.isPregnant();
        }

        @Override
        protected boolean isTarget(BlockPos pos) {
            return super.isTarget(pos) && this.parent.canLayAt(pos);
        }

        @Override
        protected void onArrival() {
            if (this.parent.level() instanceof ServerLevel level) {
                this.parent.birthSelector(this.parent.getEggType(),  level, null);
                this.parent.setPregnant(false);
            }
        }

    }

    public static class LandPanicGoal extends Goal {
        protected final AnimaliaLandBase mob;
        protected final double speedMult;
        private final int fleeLength;
        private final double proximityRange;
        private final Predicate<LivingEntity> threatPredicate;
        private final TargetingConditions targetingConditions;

        private Vec3 pushedFleeFrom;
        private Vec3 fleeFrom;
        private int fleeTicks;
        private int nextScan;
        private int pushExpiration;

        public LandPanicGoal(AnimaliaLandBase mob, double speedMult, int fleeLength, double proximityRange) {
            this(mob, speedMult, fleeLength, proximityRange, entity -> entity instanceof Player player && !player.isCreative());
        }

        public LandPanicGoal(AnimaliaLandBase mob, double speedMult, int fleeLength, double proximityRange, Predicate<LivingEntity> threatPredicate) {
            this.mob = mob;
            this.speedMult = speedMult;
            this.fleeLength = fleeLength;
            this.proximityRange = proximityRange;
            this.threatPredicate = threatPredicate.and(EntitySelector.NO_SPECTATORS).and(entity -> !(entity instanceof Player player) || !mob.isBold() && !player.isCrouching()).and(mob::isThreat);
            this.targetingConditions = TargetingConditions.forNonCombat().range(proximityRange).selector(this.threatPredicate);
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        public void panicFrom(Vec3 pos) {
            this.pushedFleeFrom = pos;
            this.pushExpiration = this.mob.tickCount + 40;
        }

        protected boolean canScan() {
            return this.mob.isBaby();
        }

        @Override
        public boolean canUse() {
            if (this.pushedFleeFrom != null && this.mob.tickCount > this.pushExpiration) {
                this.pushedFleeFrom = null;
            }
            if (this.pushedFleeFrom != null) {
                this.fleeFrom = this.pushedFleeFrom;
                return true;
            }
            if (this.mob.hurtTime > 0 || this.mob.isOnFire()) {
                LivingEntity attacker = this.mob.getLastHurtByMob();
                this.fleeFrom = attacker != null ? attacker.position() : this.mob.position();
                return true;
            }
            if (this.proximityRange > 0.0D && this.canScan()) {
                if (this.mob.tickCount < this.nextScan) {
                    return false;
                }
                this.nextScan = this.mob.tickCount + 5 + this.mob.getRandom().nextInt(10);
                LivingEntity threat = this.mob.level().getNearestEntity(LivingEntity.class, this.targetingConditions, this.mob,
                        this.mob.getX(), this.mob.getY(), this.mob.getZ(), this.mob.getBoundingBox().inflate(this.proximityRange));
                if (threat != null) {
                    Path path = this.mob.getNavigation().createPath(threat, 1);
                    if (path != null && path.canReach()) {
                        this.fleeFrom = threat.position();
                        return true;
                    }
                    this.nextScan = this.mob.tickCount + 20 + this.mob.getRandom().nextInt(20);
                }
            }
            return false;
        }

        @Override
        public boolean canContinueToUse() {
            return this.fleeTicks > 0 && !this.mob.isInWater();
        }

        @Override
        public void start() {
            this.pushedFleeFrom = null;
            this.fleeTicks = this.fleeLength;
            if (this.mob.isMovementLockedByIdle()) {
                this.mob.setIdleTicks(0);
                this.mob.setCurrRegIdle(-1);
                this.mob.onMovementLockingIdleEnd();
            }
            this.mob.setRunning(true);
            this.moveAway();
        }

        @Override
        public void tick() {
            --this.fleeTicks;
            if (this.mob.getNavigation().isDone()) {
                this.moveAway();
            }
        }

        @Override
        public void stop() {
            this.pushedFleeFrom = null;
            this.fleeFrom = null;
            this.fleeTicks = 0;
            this.mob.setRunning(false);
            this.mob.getNavigation().stop();
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        protected void moveAway() {
            Vec3 target = DefaultRandomPos.getPosAway(this.mob, 16, 7, this.fleeFrom);
            if (target != null) {
                this.mob.getNavigation().moveTo(target.x, target.y, target.z, this.speedMult);
            }
        }
    }

}
