package net.lemon.animalia.entity.custom.land;

import net.lemon.animalia.entity.ai.SurfaceGoal;
import net.lemon.animalia.entity.ai.SurfaceStrollGoal;
import net.lemon.animalia.entity.bases.BirdBase;
import net.lemon.animalia.entity.bases.SemiaquaticBase;
import net.lemon.animalia.entity.bases.helpers.ActivityTime;
import net.lemon.animalia.entity.bases.helpers.ICanFloat;
import net.lemon.animalia.entity.bases.helpers.ICanSwim;
import net.lemon.animalia.registry.AnimaliaSound;
import net.lemon.animalia.registry.ModEntities;
import net.lemon.animalia.util.AnimaliaFunctionUtil;
import net.lemon.animalia.util.HolonetEntities;
import net.lemon.animalia.util.Scannable;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.object.PlayState;

public class PenguinEntity extends BirdBase implements GeoEntity, Scannable, ICanSwim, ICanFloat {
    private static final EntityDataAccessor<Boolean> IS_FLOATING = SynchedEntityData.defineId(PenguinEntity.class, EntityDataSerializers.BOOLEAN);
    private boolean wantsToSurface;
    private int floatTicks;
    private int dryTicks;

    public PenguinEntity(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
        this.setMaxUpStep(1.0F);
        this.moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.02F, 0.1F, false);
        this.lookControl = new SmoothSwimmingLookControl(this, 10);
    }

    public static AttributeSupplier setAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 8D)
                .add(Attributes.MOVEMENT_SPEED, 1.0f)
                .build();
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(IS_FLOATING, false);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.getAvailableGoals().removeIf(g -> g.getGoal() instanceof FloatGoal || g.getGoal() instanceof WaterAvoidingRandomStrollGoal);
        this.goalSelector.addGoal(0, new SurfaceGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new SemiaquaticBase.GoToShallowGoal(this, 1.3D, 12));
        this.goalSelector.addGoal(4, new SemiaquaticBase.GoToWaterGoal(this, 1.3D, 12));
        this.goalSelector.addGoal(4, new SemiaquaticBase.GoToLandGoal(this, 1.3D, 16));
        this.goalSelector.addGoal(5, new SemiaquaticBase.LandStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(5, new SemiaquaticBase.WaterStrollGoal(this, 1.0D, 240));
        this.goalSelector.addGoal(5, new SurfaceStrollGoal(this, 1.0D));
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new SemiaquaticBase.SemiaquaticPathNavigation(this, level);
    }

    @Override
    public void travel(Vec3 travelVector) {
        if (!this.floatTravel(travelVector) && !this.swimTravel(travelVector)) {
            super.travel(travelVector);
        }
    }

    @Override
    public boolean isPushedByFluid() {
        return false;
    }

    @Override
    public float getStepHeight() {
        return this.isInWater() && !this.onGround() ? 2.0F : super.getStepHeight();
    }

    @Override
    public int getMaxAirSupply() {
        return 1200;
    }

    @Override
    public Item getBreedingItem() {return Items.COD;}

    @Override
    public TagKey<Item> getFoodTag() {return ItemTags.FISHES;}

    @Override
    public AppName getApp() {return AppName.FIELD;}

    @Override
    public Component getTrivia() {
        if(this.getType() == ModEntities.EUDYPTULA_MINOR.get()) {
            return Component.translatable("trivia.wildlifeexplorers.eudyptula_minor");
        } else if(this.getType() == ModEntities.EUDYPTES_MOSELEYI.get()) {
            return Component.translatable("trivia.wildlifeexplorers.eudyptes_moseleyi");
        }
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

    @Override
    protected SoundEvent getAmbientSound() {
        if (this.isAsleep()) {
            return null;
        }
        return AnimaliaSound.EUDYPTULA_MINOR_AMBIENT.get();
    }

    @Override
    public boolean startIdle(int displayId) {
        if (!super.startIdle(displayId)) {
            return false;
        }
        if (displayId >= this.getIdleCount()) {
            this.playSound(displayId == this.getIdleCount() ? AnimaliaSound.EUDYPTULA_MINOR_LONG.get() : AnimaliaSound.EUDYPTULA_MINOR_SHORT.get(), this.getSoundVolume(), this.getVoicePitch());
        }
        return true;
    }

    public static void registerHolonet(){
        HolonetEntities.register(ModEntities.EUDYPTULA_MINOR, Scannable.AppName.FIELD, "Sphenisciformes");
        HolonetEntities.register(ModEntities.EUDYPTES_MOSELEYI, Scannable.AppName.FIELD, "Sphenisciformes");

    }

    @Override
    public float genVarSizeMultiplier() {
        if(this.getType() == ModEntities.EUDYPTULA_MINOR.get()) {
            return AnimaliaFunctionUtil.getScaleForSize(11, 20);
        }
        return AnimaliaFunctionUtil.getScaleForSize(13, 35);
    }

    @Override
    public float floatSpeed() {return 0.4f;}

    public boolean isFloating() {
        return this.entityData.get(IS_FLOATING);
    }

    @Override
    public void setFloating(boolean floating) {
        this.entityData.set(IS_FLOATING, floating);
    }

    @Override
    public boolean wantsToSurface() {
        return this.wantsToSurface;
    }

    @Override
    public void setWantsToSurface(boolean wantsToSurface) {
        this.wantsToSurface = wantsToSurface;
    }

    @Override
    public int getFloatTicks() {return this.floatTicks;}

    @Override
    public int getDryTicks() {return this.dryTicks;}

    @Override
    public int dryTolerance() {
        return 2400;
    }

    @Override
    public void aiStep() {
        float pitch = this.getXRot();
        super.aiStep();
        if (!this.level().isClientSide) {
            this.floatTicks = this.isFloating() ? this.floatTicks + 1 : 0;
            this.dryTicks = this.isInWater() ? 0 : this.dryTicks + 1;
            if (!this.isInWater()) this.setXRot(Mth.approachDegrees(pitch, 0.0F, 5.0F));
        }
    }

    @Override
    public float getWalkSpeed() {return this.isRunning() ? 1.6f : 0.8f;}

    @Override
    public float getSwimSpeed() {return this.isRunning() ? 1.5f : 1.0f;}

    @Override
    public boolean canRun() {return true;}

    @Override
    public int restChance() {return 3000;}

    @Override
    public int getToSleepLength() {return 200 + this.random.nextInt(400);}

    @Override
    public ActivityTime activityTime() {return ActivityTime.DIURNAL;}

    @Override
    public int getIdleCount() {return 7;}

    @Override
    public IdleType getIdleType(int displayId) {
        return switch (displayId) {
            case 3, 4, 5 -> IdleType.MOVEMENT_NEGATIVE;
            default -> IdleType.TWITCH;
        };
    }

    @Override
    public int getIdleLength(int displayId) {
        return switch (displayId) {
            case 1 -> 13;
            case 2 -> 40;
            case 3 -> 20;
            case 4 -> 51;
            case 5 -> 45;
            case 7 -> 75;
            case 8 -> 26;
            default -> 35;
        };
    }

    @Override
    public int pickIdleOfType(PathfinderMob mob, IdleType type) {
        return switch (type) {
            case TWITCH -> new int[]{1, 2, 6, 7, 8}[this.random.nextInt(this.isInWater() ? 3 : 5)];
            case MOVEMENT_NEGATIVE -> this.isInWater() ? -1 : 3 + this.random.nextInt(3);
            default -> -1;
        };
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 5, this::predicate));
        controllers.add(new AnimationController<>(this, "idles_controller", 5, this::idlesPredicate));
        super.registerControllers(controllers);
    }

    @Override
    protected boolean hasStill() {return true;}

    @Override
    public int getEatLength() {return 6;}

    @Override
    protected <T extends GeoAnimatable> boolean specialAnim(AnimationController<T> controller) {
        AnimationProcessor.QueuedAnimation current = controller.getCurrentAnimation();
        if (current != null && (current.animation().name().equals("toRest") || current.animation().name().equals("toSleep"))) {
            controller.transitionLength(0);
        }
        if (this.getSleepPhase() == SLEEP_PHASE_ENTERING) {
            controller.setAnimation(RawAnimation.begin().then("toRest", Animation.LoopType.PLAY_ONCE).thenLoop("rest"));
            return true;
        }
        if (this.getSleepPhase() == SLEEP_PHASE_SLEEPING) {
            controller.setAnimation(RawAnimation.begin().then("toSleep", Animation.LoopType.PLAY_ONCE).thenLoop("sleep"));
            return true;
        }
        if (this.isFloating()) {
            controller.setAnimation(RawAnimation.begin().then(this.isActuallyMoving() ? "float" : "floatStill", Animation.LoopType.LOOP));
            return true;
        }
        if (this.isUnderWater() || (this.isInWater() && !this.onGround())) {
            controller.setAnimation(RawAnimation.begin().then(this.isRunning() ? "swimFast" : "swim", Animation.LoopType.LOOP));
            return true;
        }
        int idle = this.getCurrRegIdle();
        if (idle >= 0) {
            controller.setAnimation(RawAnimation.begin().then("idle" + idle, Animation.LoopType.PLAY_ONCE));
            return true;
        }
        return false;
    }

    private <T extends GeoAnimatable> PlayState idlesPredicate(AnimationState<T> animationState) {
        int twitch = this.getCurrTwitchIdle();
        if (twitch >= 0) {
            String name = twitch >= this.getIdleCount() ? "call" + (twitch - this.getIdleCount()) : "idle" + twitch;
            animationState.getController().setAnimation(RawAnimation.begin().then(name, Animation.LoopType.PLAY_ONCE));
            return PlayState.CONTINUE;
        }
        animationState.getController().forceAnimationReset();
        return PlayState.STOP;
    }

    /***
     * Idles Ref
     * 0 - base land still
     * 1 - head shake
     * 2 - tail shake
     * 3 - yawn
     * 4 - full body stretch + yawn
     * 5 - shake flippers shake neck
     * 6 - blink and chew
     *
     * call0 - scream
     * call1 - squeak
     */
}
