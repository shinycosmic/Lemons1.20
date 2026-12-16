package net.lemon.animalia.entity.model.field;

import net.lemon.animalia.Animalia;
import net.lemon.animalia.entity.custom.land.MillipedeEntity;
import net.lemon.animalia.entity.custom.water.PelagicInvertSwimmerEntity;
import net.lemon.animalia.entity.model.AnimaliaCustomModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.data.EntityModelData;

public class MillipedeModel extends AnimaliaCustomModel<MillipedeEntity> {
    public ResourceLocation getModelResource(MillipedeEntity object) {
        return new ResourceLocation(Animalia.MODID, "geo/" + ForgeRegistries.ENTITY_TYPES.getKey(object.getType()).getPath() + ".geo.json");
    }

    public ResourceLocation getTextureResource(MillipedeEntity object) {
        return new ResourceLocation(Animalia.MODID, "textures/entity/" + ForgeRegistries.ENTITY_TYPES.getKey(object.getType()).getPath() + ".png");
    }

    public ResourceLocation getAnimationResource(MillipedeEntity animatable) {
        return new ResourceLocation(Animalia.MODID, "animations/" + ForgeRegistries.ENTITY_TYPES.getKey(animatable.getType()).getPath() + ".animation.json");
    }
}
