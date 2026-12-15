package net.lemon.animalia.entity.bases.helpers;

import net.lemon.animalia.entity.bases.AnimaliaGenericEgg;
import net.lemon.animalia.registry.ModEntities;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.RegistryObject;

public enum AnimaliaEntityEggVar {
    MEDIUM(ModEntities.MEDIUM_EGG);

    private final RegistryObject<EntityType<AnimaliaGenericEgg>> type;

    AnimaliaEntityEggVar(RegistryObject<EntityType<AnimaliaGenericEgg>> type) {
        this.type = type;
    }

    public EntityType<AnimaliaGenericEgg> getType() {
        return this.type.get();
    }
}