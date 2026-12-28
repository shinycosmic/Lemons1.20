//package net.lemon.animalia.entity.model.fish;//package net.lemon.animalia.entity.model;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.CavefishEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.lemon.animalia.registry.ModEntities;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.constant.DataTickets;
//import software.bernie.geckolib.animation.AnimationState;
//import software.bernie.geckolib.model.data.EntityModelData;
//
//public class CavefishModel extends AnimaliaCustomModel<CavefishEntity> {
//    public ResourceLocation getModelResource(CavefishEntity object) {
//        if(object.getType() == ModEntities.SINOCYCLOCHEILUS_LONGICORNUS.get() || object.getType() == ModEntities.SINOCYCLOCHEILUS_HYALINUS.get() || object.getType() == ModEntities.SINOCYCLOCHEILUS_ANATIROSTRIS.get()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/sinocyclocheilus.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".geo.json");
//    }
//
//    public ResourceLocation getTextureResource(CavefishEntity object) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".png");
//    }
//
//    public ResourceLocation getAnimationResource(CavefishEntity animatable) {
//        if(animatable.getType() == ModEntities.SINOCYCLOCHEILUS_LONGICORNUS.get() || animatable.getType() == ModEntities.SINOCYCLOCHEILUS_HYALINUS.get() || animatable.getType() == ModEntities.SINOCYCLOCHEILUS_ANATIROSTRIS.get()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/sinocyclocheilus.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/" + BuiltInRegistries.ENTITY_TYPE.getKey(animatable.getType()).getPath() + ".animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(CavefishEntity animatable, long instanceId, AnimationState<CavefishEntity> animationState) {
//        super.setCustomAnimations(animatable, instanceId, animationState);
//        if(!animatable.isInWater()) return;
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
