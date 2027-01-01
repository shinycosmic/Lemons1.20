//package net.lemon.animalia.entity.model.fish;//package net.lemon.animalia.entity.model;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.RegSchoolingEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.lemon.animalia.registry.ModEntities;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.constant.DataTickets;
//import software.bernie.geckolib.animation.AnimationState;
//import software.bernie.geckolib.model.data.EntityModelData;
//
//public class AcanthurusModel extends AnimaliaCustomModel<RegSchoolingEntity> {
//    public ResourceLocation getModelResource(RegSchoolingEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babyreeffish.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/acanthurus.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(RegSchoolingEntity object) {
//        if(object.isBaby()) {
//            if(object.getType() == ModEntities.ACANTHURUS_LEUCOSTERNON.get()) {
//                return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babyacanthurus_leucosternon.png");
//            } else if(object.getType() == ModEntities.ACANTHURUS_COERULEUS.get()) {
//                return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babyacanthurus_coeruleus.png");
//            }
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babysiganus.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".png");
//    }
//
//    public ResourceLocation getAnimationResource(RegSchoolingEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babyreeffish.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/acanthurus.animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(RegSchoolingEntity animatable, long instanceId, AnimationState<RegSchoolingEntity> animationState) {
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
