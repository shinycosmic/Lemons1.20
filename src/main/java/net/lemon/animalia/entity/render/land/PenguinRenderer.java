package net.lemon.animalia.entity.render.land;

import net.lemon.animalia.entity.custom.land.PenguinEntity;
import net.lemon.animalia.entity.model.AnimaliaCustomModel;
import net.lemon.animalia.entity.render.AnimaliaCustomRenderer;
import net.lemon.animalia.entity.render.layer.HeldItemGeoLayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemDisplayContext;
import org.joml.Vector3f;

public class PenguinRenderer extends AnimaliaCustomRenderer<PenguinEntity> {
    public PenguinRenderer(EntityRendererProvider.Context context) {
        super(context, new AnimaliaCustomModel<>());
        addRenderLayer(new HeldItemGeoLayer<>(this, "fish", EquipmentSlot.MAINHAND, ItemDisplayContext.GROUND,
                penguin -> penguin.isFeeding() || HeldItemGeoLayer.isPlaying(penguin, "eat_controller", "grab")
                        || HeldItemGeoLayer.isPlaying(penguin, "eat_controller", "eat"), new Vector3f(-90.0F, 0.0F, 0.0F), 0.5F));
    }
}