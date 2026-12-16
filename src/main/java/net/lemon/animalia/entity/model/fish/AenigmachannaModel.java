package net.lemon.animalia.entity.model.fish;//package net.lemon.animalia.entity.model;

import net.lemon.animalia.Animalia;
import net.lemon.animalia.entity.custom.water.AenigmachannaEntity;
import net.lemon.animalia.entity.model.AnimaliaCustomModel;
import net.minecraft.resources.ResourceLocation;

public class AenigmachannaModel extends AnimaliaCustomModel<AenigmachannaEntity> {
    public ResourceLocation getModelResource(AenigmachannaEntity object) {
        return new ResourceLocation(Animalia.MODID, "geo/aenigmachanna.geo.json");
    }

    public ResourceLocation getTextureResource(AenigmachannaEntity object) {
//        if(object.getType() == ModEntities.AENIGMACHANNA_MAHABALI.get()) {
//            return new ResourceLocation(Animalia.MODID, "textures/entity/aenigmachanna_mahabali.png");
//        }
        return new ResourceLocation(Animalia.MODID, "textures/entity/aenigmachanna_gollum.png");
    }

    public ResourceLocation getAnimationResource(AenigmachannaEntity animatable) {
        return new ResourceLocation(Animalia.MODID, "animations/aenigmachanna.animation.json");
    }

}
