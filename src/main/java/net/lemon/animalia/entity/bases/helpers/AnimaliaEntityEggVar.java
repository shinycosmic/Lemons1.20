//package net.lemon.animalia.entity.bases.helpers;
//
//import net.lemon.animalia.entity.bases.AnimaliaGenericEgg;
//import net.lemon.animalia.registry.ModEntities;
//import net.minecraft.world.entity.EntityType;
//
//import java.util.function.Supplier;
//
//public enum AnimaliaEntityEggVar {
//    MEDIUM(ModEntities.MEDIUM_EGG);
//
//    private final Supplier<EntityType<AnimaliaGenericEgg>> type;
//
//    AnimaliaEntityEggVar(Supplier<EntityType<AnimaliaGenericEgg>> type) {
//        this.type = type;
//    }
//
//    public EntityType<AnimaliaGenericEgg> getType() {
//        return this.type.get();
//    }
//}