package net.lemon.animalia.entity.custom.land;

import net.lemon.animalia.entity.ai.FeedBabyGoal;
import net.lemon.animalia.entity.ai.SurfaceGoal;
import net.lemon.animalia.entity.ai.SurfaceStrollGoal;
import net.lemon.animalia.entity.bases.AnimaliaLandBase;
import net.lemon.animalia.entity.bases.BirdBase;
import net.lemon.animalia.entity.bases.SemiaquaticBase;
import net.lemon.animalia.entity.bases.helpers.*;
import net.lemon.animalia.registry.AnimaliaSound;
import net.lemon.animalia.registry.ModEntities;
import net.lemon.animalia.util.AnimaliaFunctionUtil;
import net.lemon.animalia.util.HolonetEntities;
import net.lemon.animalia.util.Scannable;
import net.minecraft.core.registries.BuiltInRegistries;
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
import net.neoforged.neoforge.registries.DeferredHolder;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animation.*;
import software.bernie.geckolib.animation.PlayState;

import javax.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

public class PenguinEntity extends BirdBase implements GeoEntity, Scannable, ICanSwim, ICanFloat, ISmoothSwim, IFeedBaby {
    private static final EntityDataAccessor<Boolean> IS_FLOATING = SynchedEntityData.defineId(PenguinEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> FEED_PHASE = SynchedEntityData.defineId(PenguinEntity.class, EntityDataSerializers.INT);
    private boolean wantsToSurface;
    private int floatTicks;
    private int dryTicks;
    private float feedNutrition;
    @Nullable
    private AnimaliaLandBase feedPartner;
    private final Species species;

    public PenguinEntity(EntityType<? extends Animal> entityType, Level level, Species species) {
        super(entityType, level);
        this.species = species;
        this.getAttribute(Attributes.STEP_HEIGHT).setBaseValue(1.0D);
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
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(IS_FLOATING, false);
        builder.define(FEED_PHASE, FEED_PHASE_NONE);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.getAvailableGoals().removeIf(g -> g.getGoal() instanceof FloatGoal || g.getGoal() instanceof WaterAvoidingRandomStrollGoal);
        this.goalSelector.addGoal(0, new SurfaceGoal(this, 1.0D));
        this.goalSelector.addGoal(0, new FeedBabyGoal<>(this, 1.0D));
        this.goalSelector.addGoal(3, new SemiaquaticBase.GoToShallowGoal(this, 1.3D, 12));
        this.goalSelector.addGoal(4, new SemiaquaticBase.GoToWaterGoal(this, 1.3D, 12));
        this.goalSelector.addGoal(4, new SemiaquaticBase.GoToLandGoal(this, 1.3D, 16));
        this.goalSelector.addGoal(5, new SemiaquaticBase.LandStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(5, new SemiaquaticBase.WaterStrollGoal(this, 1.0D, 240, 10));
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
    public float maxUpStep() {
        return this.isInWater() && !this.onGround() ? 2.0F : super.maxUpStep();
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
    public Component getTrivia() {
        return Component.translatable("trivia.wildlifeexplorers." + BuiltInRegistries.ENTITY_TYPE.getKey(this.getType()).getPath());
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
        return this.species.ambient().get();
    }

    @Override
    public float babyMult() {
        return 0.25f;
    }

    @Override
    public boolean babySmoothSwim() {
        return false;
    }

    @Override
    public int getFeedPhase() {
        return this.entityData.get(FEED_PHASE);
    }

    @Override
    public void setFeedPhase(int phase) {
        this.entityData.set(FEED_PHASE, phase);
    }

    @Override
    public float getFeedNutrition() {
        return this.feedNutrition;
    }

    @Override
    public void setFeedNutrition(float nutrition) {
        this.feedNutrition = nutrition;
    }

    @Nullable
    @Override
    public AnimaliaLandBase getFeedPartner() {
        return this.feedPartner;
    }

    @Override
    public void setFeedPartner(@Nullable AnimaliaLandBase partner) {
        this.feedPartner = partner;
    }

    @Override
    public boolean startIdle(int displayId) {
        if (!super.startIdle(displayId)) {
            return false;
        }
        if (displayId >= this.getIdleCount()) {
            this.playSound(this.species.callSounds().get(displayId - this.getIdleCount()).get(), this.getSoundVolume(), this.getVoicePitch());
        }
        return true;
    }

    @Override
    public void tickIdle(PathfinderMob mob) {
        if (this.isEating() || this.isFeeding()) {
            this.setIdleTicks(0);
            this.setCurrRegIdle(-1);
            this.setTwitchTicks(0);
            this.setCurrTwitchIdle(-1);
            return;
        }
        super.tickIdle(mob);
    }

    public static void registerHolonet(){
        HolonetEntities.register(ModEntities.EUDYPTULA_MINOR, Scannable.AppName.FIELD, "Sphenisciformes");
        HolonetEntities.register(ModEntities.EUDYPTES_MOSELEYI, Scannable.AppName.FIELD, "Sphenisciformes");

    }

    @Override
    public float genVarSizeMultiplier() {
        return AnimaliaFunctionUtil.getScaleForSize(this.species.modelPixels(), this.species.sizeCm());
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
    public boolean babiesSwim() {return false;}

    @Override
    public void aiStep() {
        float pitch = this.getXRot();
        super.aiStep();
        if (!this.level().isClientSide) {
            this.floatTicks = this.isFloating() ? this.floatTicks + 1 : 0;
            this.dryTicks = this.isInWater() ? 0 : this.dryTicks + 1;
            if (!this.isInWater() || this.isFloating()) this.setXRot(Mth.approachDegrees(pitch, 0.0F, 5.0F));
        }
    }

    @Override
    public float getWalkSpeed() {
        float speed = 0.8f;
        if (this.getType() == ModEntities.EUDYPTES_MOSELEYI.get()) {
            speed = 1.0f;
        }
        return this.isRunning() ? 1.6f * speed : speed;
    }

    @Override
    public float getSwimSpeed() {
        float speed = 1.0f;
        if (this.getType() == ModEntities.EUDYPTES_MOSELEYI.get()) {
            speed = 1.2f;
        }
        return this.isRunning() ? 1.6f * speed : speed;
    }

    @Override
    public boolean canRun() {return true;}

    @Override
    public float eggSize() {
        float size = 0.3f;
        if (this.getType() == ModEntities.EUDYPTES_MOSELEYI.get()) {
            size = 0.4f;
        }
        return size;
    }

    @Override
    public int restChance() {return 3000;}

    @Override
    public int getToSleepLength() {return 200 + this.random.nextInt(400);}

    @Override
    public ActivityTime activityTime() {return ActivityTime.DIURNAL;}

    @Override
    public int getIdleCount() {return this.species.idleLengths().length;}

    @Override
    public IdleType getIdleType(int displayId) {
        return Arrays.stream(this.species.bodyIdles()).anyMatch(id -> id == displayId) ? IdleType.MOVEMENT_NEGATIVE : IdleType.TWITCH;
    }

    @Override
    public int getIdleLength(int displayId) {
        int count = this.getIdleCount();
        return displayId < count ? this.species.idleLengths()[displayId] : this.species.callLengths()[displayId - count];
    }

    @Override
    public int twitchChance() {
        return this.isInWater() ? 400 : super.twitchChance();
    }

    @Override
    public int pickIdleOfType(PathfinderMob mob, IdleType type) {
        int[] twitch = this.babyGate(this.species.twitchIdles());
        int[] body = this.babyGate(this.species.bodyIdles());
        int calls = this.isInWater() || this.isBaby() ? 0 : this.species.callLengths().length;
        return switch (type) {
            case TWITCH -> {
                int pick = this.random.nextInt(twitch.length + calls);
                yield pick < twitch.length ? twitch[pick] : this.getIdleCount() + pick - twitch.length;
            }
            case MOVEMENT_NEGATIVE -> this.isInWater() ? -1 : body[this.random.nextInt(body.length)];
            default -> -1;
        };
    }

    private int[] babyGate(int[] idles) {
        return this.isBaby() ? Arrays.stream(idles).filter(id -> id <= 5).toArray() : idles;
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
    public int getEatLength() {return 50;}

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
        if (!this.isBaby() && this.isFloating()) {
            controller.setAnimation(RawAnimation.begin().then(this.isActuallyMoving() ? "float" : "floatStill", Animation.LoopType.LOOP));
            return true;
        }
        if (!this.isBaby() && (this.isUnderWater() || (this.isInWater() && !this.onGround()))) {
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

    public record Species(int[] idleLengths, int[] twitchIdles, int[] bodyIdles, int[] callLengths,
                          DeferredHolder<SoundEvent, SoundEvent> ambient, List<DeferredHolder<SoundEvent, SoundEvent>> callSounds,
                          float modelPixels, float sizeCm) {
        public static final Species EUDYPTULA_MINOR = new Species(
                new int[]{0, 13, 40, 20, 51, 45, 35}, new int[]{1, 2, 6}, new int[]{3, 4, 5}, new int[]{75, 26},
                AnimaliaSound.EUDYPTULA_MINOR_AMBIENT, List.of(AnimaliaSound.EUDYPTULA_MINOR_LONG, AnimaliaSound.EUDYPTULA_MINOR_SHORT),
                11, 35);
        public static final Species EUDYPTES_MOSELEYI = new Species(
                new int[]{0, 13, 40, 20, 25, 10, 45, 35}, new int[]{1, 2, 4, 5, 7}, new int[]{3, 6}, new int[]{75},
                AnimaliaSound.EUDYPTULA_MINOR_AMBIENT, List.of(AnimaliaSound.EUDYPTULA_MINOR_LONG),
                13, 45);
    }
}
