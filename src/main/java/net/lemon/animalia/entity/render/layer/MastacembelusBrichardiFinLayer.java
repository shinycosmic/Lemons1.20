package net.lemon.animalia.entity.render.layer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.lemon.animalia.Animalia;
import net.lemon.animalia.entity.custom.water.MastacembelusEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FastColor;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

public class MastacembelusBrichardiFinLayer extends GeoRenderLayer<MastacembelusEntity> {
    private static final ResourceLocation FIN = ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/mastacembelus_brichardi_fins.png");

    public MastacembelusBrichardiFinLayer(GeoRenderer<MastacembelusEntity> renderer) {
        super(renderer);
    }

    @Override
    public void render(PoseStack poseStack, MastacembelusEntity animatable, BakedGeoModel bakedModel, RenderType renderType,
                       MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
        RenderType transparentType = RenderType.entityTranslucent(FIN);
        VertexConsumer vc = bufferSource.getBuffer(transparentType);

        this.getRenderer().reRender(bakedModel, poseStack, bufferSource, animatable, transparentType, vc, partialTick, packedLight, packedOverlay, FastColor.ARGB32.colorFromFloat(0.5f, 1.0f, 1.0f, 1.0f));
    }

}
