package net.lemon.animalia.entity.render.water;

import net.lemon.animalia.entity.custom.water.MastacembelusEntity;
import net.lemon.animalia.entity.model.AnimaliaCustomModel;
import net.lemon.animalia.entity.render.AnimaliaCustomRenderer;
import net.lemon.animalia.entity.render.layer.MastacembelusBrichardiFinLayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

public class MastacembelusBrichardiRenderer extends AnimaliaCustomRenderer<MastacembelusEntity> {
    public MastacembelusBrichardiRenderer(EntityRendererProvider.Context context) {
        super(context, new AnimaliaCustomModel<>());
        this.addRenderLayer(new MastacembelusBrichardiFinLayer(this));
    }
}