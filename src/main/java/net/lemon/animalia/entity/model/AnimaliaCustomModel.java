package net.lemon.animalia.entity.model;

import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
//import net.lemon.animalia.entity.custom.water.RegSchoolingEntity;
import net.lemon.animalia.entity.bases.AnimaliaBreedableWater;
import net.lemon.animalia.entity.bases.helpers.ICanFloat;
import net.lemon.animalia.entity.bases.helpers.ISmoothSwim;
import net.lemon.animalia.registry.AnimaliaRenderInit;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.animation.Animation;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.AnimationProcessor;
import software.bernie.geckolib.animation.AnimationState;
import software.bernie.geckolib.animation.keyframe.BoneAnimation;
import software.bernie.geckolib.cache.object.GeoBone;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.constant.dataticket.DataTicket;
import software.bernie.geckolib.animation.state.BoneSnapshot;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AnimaliaCustomModel<T extends Entity & GeoAnimatable> extends GeoModel<T> {
    //handles animation exit lerping between idles on different controllers
    private static final DataTicket<ExitBlends> EXIT_BLENDS = new DataTicket<>("animalia_exit_blends", ExitBlends.class);
    //handles dynamic tail turns that follow mobs
    private static final DataTicket<TailBend> TAIL_BEND = new DataTicket<>("animalia_tail_bend", TailBend.class);

    protected float getTailGain() {return 8.8F;}

    protected float getTailStiffness() {return 0.35F;}

    protected float getTailCap() {return 35.0F;}

    protected boolean shouldTailBend(T animatable) {
        return animatable instanceof AnimaliaBreedableWater; //&& !(animatable instanceof RegSchoolingEntity);
    }

    @Override
    public ResourceLocation getModelResource(T animatable) {
        return AnimaliaRenderInit.assets(animatable).getGeo(animatable);
    }

    @Override
    public ResourceLocation getTextureResource(T animatable) {
        return AnimaliaRenderInit.assets(animatable).getTexture(animatable);
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        return AnimaliaRenderInit.assets(animatable).getAnim(animatable);
    }

    @Override
    public void setCustomAnimations(T animatable, long instanceId, AnimationState<T> animationState) {
        if (animatable.getTags().contains(GUI_DUMMY_TAG)) {
            for (GeoBone bone : this.getAnimationProcessor().getRegisteredBones()) {
                BoneSnapshot rest = bone.getInitialSnapshot();
                bone.setRotX(rest.getRotX());
                bone.setRotY(rest.getRotY());
                bone.setRotZ(rest.getRotZ());
                bone.setPosX(rest.getOffsetX());
                bone.setPosY(rest.getOffsetY());
                bone.setPosZ(rest.getOffsetZ());
                bone.setScaleX(rest.getScaleX());
                bone.setScaleY(rest.getScaleY());
                bone.setScaleZ(rest.getScaleZ());
            }
            return;
        }
        AnimatableManager<T> manager = animatable.getAnimatableInstanceCache().getManagerForId(instanceId);
        ExitBlends blends = manager.getData(EXIT_BLENDS);
        if (blends == null) {
            blends = new ExitBlends();
            manager.setData(EXIT_BLENDS, blends);
        }
        double clock = animatable.tickCount + animationState.getPartialTick();
        for (AnimationController<T> controller : manager.getAnimationControllers().values()) {
            if (controller.getName().equals("controller")) {
                continue;
            }
            Capture capture = blends.byController.get(controller.getName());
            if (controller.getAnimationState() != AnimationController.State.STOPPED && controller.getCurrentAnimation() != null) {
                if (capture == null) {
                    capture = new Capture();
                    blends.byController.put(controller.getName(), capture);
                }
                capture.capture(controller.getCurrentAnimation().animation(), this.getAnimationProcessor());
            } else if (capture != null && controller.getAnimationState() == AnimationController.State.STOPPED) {
                if (capture.blendStart < 0) {
                    capture.blendStart = clock;
                }
                double t = (clock - capture.blendStart) / animatable.getBoneResetTime();
                if (t >= 1) {
                    blends.byController.remove(controller.getName());
                } else {
                    capture.blend(this.getAnimationProcessor(), (float) t);
                }
            }
        }
        if(this.shouldTailBend(animatable)) {
            this.applyDynamicTailBend(animatable, manager, animationState.getPartialTick());
        }
        if (animatable instanceof ISmoothSwim smoothSwim && animatable.isInWater() && !(animatable instanceof ICanFloat floater && floater.isFloating())) {
            EntityModelData data = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            GeoBone swim = this.getAnimationProcessor().getBone("swim");
            if (swim != null && (smoothSwim.babySmoothSwim() || !data.isChild())) {
                swim.setRotX(data.headPitch() * Mth.DEG_TO_RAD);
                swim.setRotZ(-data.netHeadYaw() * Mth.DEG_TO_RAD / 2);
                swim.resetStateChanges();
            }
        }
    }

    private List<GeoBone> getTailBones() {
        List<GeoBone> bones = new ArrayList<>();
        String name = "tail";
        GeoBone bone = this.getAnimationProcessor().getBone(name);
        for (int i = 2; bone != null; i++) {
            bones.add(bone);
            bone = this.getAnimationProcessor().getBone(name + i);
        }
        return bones;
    }

    private void applyDynamicTailBend(T animatable, AnimatableManager<T> manager, float partialTick) {
        if (!(animatable instanceof LivingEntity living)) {
            return;
        }
        List<GeoBone> chain = this.getTailBones();
        if (chain.isEmpty()) {
            return;
        }
        TailBend bend = manager.getData(TAIL_BEND);
        if (bend == null || bend.bend.length != chain.size()) {
            bend = new TailBend(chain.size(), living.yBodyRot);
            manager.setData(TAIL_BEND, bend);
        }
        if (living.tickCount != bend.lastTick) {
            float turn = living.isInWater() ? Mth.wrapDegrees(living.yBodyRot - bend.lastYaw) : 0.0F;
            bend.step(turn, this.getTailGain() / chain.size(), this.getTailStiffness(), this.getTailCap());
            bend.lastYaw = living.yBodyRot;
            bend.lastTick = living.tickCount;
        }
        for (int i = 0; i < chain.size(); i++) {
            GeoBone bone = chain.get(i);
            float base = bone.getRotY();
            if (base == bend.written[i]) {
                base -= bend.applied[i];
            }
            float offset = Mth.lerp(partialTick, bend.prevBend[i], bend.bend[i]) * Mth.DEG_TO_RAD;
            bone.setRotY(base + offset);
            bone.resetStateChanges();
            bend.written[i] = base + offset;
            bend.applied[i] = offset;
        }
    }

    private static class TailBend {
        final float[] bend;
        final float[] prevBend;
        final float[] written;
        final float[] applied;
        int lastTick = Integer.MIN_VALUE;
        float lastYaw;

        TailBend(int size, float yaw) {
            this.bend = new float[size];
            this.prevBend = new float[size];
            this.written = new float[size];
            this.applied = new float[size];
            this.lastYaw = yaw;
        }

        void step(float turn, float gainPerBone, float stiffness, float cap) {
            float target = Mth.clamp(turn * gainPerBone, -cap, cap);
            for (int i = 0; i < this.bend.length; i++) {
                this.prevBend[i] = this.bend[i];
                this.bend[i] += (target - this.bend[i]) * stiffness;
                target = this.bend[i];
            }
        }
    }

    private static class ExitBlends {
        final Map<String, Capture> byController = new Object2ObjectOpenHashMap<>(2);
    }

    private static class Capture {
        final Map<String, BoneCapture> bones = new Object2ObjectOpenHashMap<>(8);
        double blendStart = -1;
        int frame;

        void capture(Animation animation, AnimationProcessor<?> processor) {
            this.blendStart = -1;
            this.frame++;
            for (BoneAnimation boneAnimation : animation.boneAnimations()) {
                GeoBone bone = processor.getBone(boneAnimation.boneName());
                if (bone == null) {
                    continue;
                }
                BoneCapture bc = this.bones.computeIfAbsent(boneAnimation.boneName(), name -> new BoneCapture());
                bc.frame = this.frame;
                bc.rot = !boneAnimation.rotationKeyFrames().xKeyframes().isEmpty();
                bc.pos = !boneAnimation.positionKeyFrames().xKeyframes().isEmpty();
                bc.scale = !boneAnimation.scaleKeyFrames().xKeyframes().isEmpty();
                bc.values[0] = bone.getRotX();
                bc.values[1] = bone.getRotY();
                bc.values[2] = bone.getRotZ();
                bc.values[3] = bone.getPosX();
                bc.values[4] = bone.getPosY();
                bc.values[5] = bone.getPosZ();
                bc.values[6] = bone.getScaleX();
                bc.values[7] = bone.getScaleY();
                bc.values[8] = bone.getScaleZ();
            }
            this.bones.values().removeIf(bc -> bc.frame != this.frame);
        }

        void blend(AnimationProcessor<?> processor, float t) {
            for (Map.Entry<String, BoneCapture> entry : this.bones.entrySet()) {
                GeoBone bone = processor.getBone(entry.getKey());
                if (bone == null) {
                    continue;
                }
                BoneCapture bc = entry.getValue();
                if (bc.rot) {
                    bone.setRotX(Mth.lerp(t, bc.values[0], bone.getRotX()));
                    bone.setRotY(Mth.lerp(t, bc.values[1], bone.getRotY()));
                    bone.setRotZ(Mth.lerp(t, bc.values[2], bone.getRotZ()));
                }
                if (bc.pos) {
                    bone.setPosX(Mth.lerp(t, bc.values[3], bone.getPosX()));
                    bone.setPosY(Mth.lerp(t, bc.values[4], bone.getPosY()));
                    bone.setPosZ(Mth.lerp(t, bc.values[5], bone.getPosZ()));
                }
                if (bc.scale) {
                    bone.setScaleX(Mth.lerp(t, bc.values[6], bone.getScaleX()));
                    bone.setScaleY(Mth.lerp(t, bc.values[7], bone.getScaleY()));
                    bone.setScaleZ(Mth.lerp(t, bc.values[8], bone.getScaleZ()));
                }
            }
        }
    }

    public static final String GUI_DUMMY_TAG = "animalia_gui_dummy";

    private static class BoneCapture {
        final float[] values = new float[9];
        boolean rot;
        boolean pos;
        boolean scale;
        int frame;
    }
}