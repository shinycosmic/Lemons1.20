package net.lemon.animalia.entity.model.field;

import net.lemon.animalia.Animalia;
import net.lemon.animalia.entity.custom.land.HyemoschusEntity;
import net.lemon.animalia.entity.custom.land.PenguinEntity;
import net.lemon.animalia.entity.model.AnimaliaCustomModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.data.EntityModelData;

public class EudyptulaMinorModel extends AnimaliaCustomModel<PenguinEntity> {
    public ResourceLocation getModelResource(PenguinEntity object) {
//        if(object.isBaby()) {
//            return new ResourceLocation(Animalia.MODID, "geo/babypenguin.geo.json");
//        }
        return new ResourceLocation(Animalia.MODID, "geo/eudyptula_minor.geo.json");
    }

    public ResourceLocation getTextureResource(PenguinEntity object) {
//        if(object.isBaby()) {
//            return new ResourceLocation(Animalia.MODID, "textures/entity/babyeudyptula_minor.png");
//        }
        return new ResourceLocation(Animalia.MODID, "textures/entity/eudyptula_minor.png");
    }

    public ResourceLocation getAnimationResource(PenguinEntity animatable) {
        if(animatable.isBaby()) {
//            return new ResourceLocation(Animalia.MODID, "animations/babypenguin.animation.json");
        }
        return new ResourceLocation(Animalia.MODID, "animations/eudyptula_minor.animation.json");
    }

    @Override
    public void setCustomAnimations(PenguinEntity animatable, long instanceId, AnimationState<PenguinEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        CoreGeoBone swim = this.getAnimationProcessor().getBone("swim");

        EntityModelData data = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
        swim.setRotX(data.headPitch() * Mth.DEG_TO_RAD);
    }
}
