//package net.lemon.animalia.entity.model.field;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.PelagicInvertSwimmerEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.constant.DataTickets;
//import software.bernie.geckolib.animation.AnimationState;
//import software.bernie.geckolib.model.data.EntityModelData;
//
//public class PelagicInvertSwimmerModel extends AnimaliaCustomModel<PelagicInvertSwimmerEntity> {
//    public ResourceLocation getModelResource(PelagicInvertSwimmerEntity object) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".geo.json");
//    }
//
//    public ResourceLocation getTextureResource(PelagicInvertSwimmerEntity object) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".png");
//    }
//
//    public ResourceLocation getAnimationResource(PelagicInvertSwimmerEntity animatable) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/" + BuiltInRegistries.ENTITY_TYPE.getKey(animatable.getType()).getPath() + ".animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(PelagicInvertSwimmerEntity animatable, long instanceId, AnimationState<PelagicInvertSwimmerEntity> animationState) {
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
//}
