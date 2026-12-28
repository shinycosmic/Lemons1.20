//package net.lemon.animalia.entity.model.fish;//package net.lemon.animalia.entity.model;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.SeahorseEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.constant.DataTickets;
//import software.bernie.geckolib.animation.AnimationState;
//import software.bernie.geckolib.model.data.EntityModelData;
//
//public class HippocampusIngensModel extends AnimaliaCustomModel<SeahorseEntity> {
//    public ResourceLocation getModelResource(SeahorseEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babyseahorse.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/hippocampus.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(SeahorseEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babyseahorse.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".png");
//    }
//
//    public ResourceLocation getAnimationResource(SeahorseEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babyseahorse.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/hippocampus.animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(SeahorseEntity animatable, long instanceId, AnimationState<SeahorseEntity> animationState) {
//        super.setCustomAnimations(animatable, instanceId, animationState);
//        if(!animatable.isInWater() || animatable.isBaby()) return;
//
//        GeoBone whole = this.getAnimationProcessor().getBone("swim");
//
//        EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
//        float yaw = entityData.netHeadYaw() * ((float) Math.PI / 180F);
//        float pitch = entityData.headPitch() * ((float) Math.PI / 180F);
//
//        whole.setRotX(pitch);
//        whole.setRotZ(-yaw/2);
//
//    }
//
//    @Override
//    protected boolean shouldTailBend(SeahorseEntity animatable) {
//        return false;
//    }
//}
