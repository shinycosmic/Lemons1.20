//package net.lemon.animalia.datagen;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.registry.ModItems;
//import net.lemon.animalia.util.AddItemModifier;
//import net.minecraft.data.PackOutput;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
//import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
//import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
//import net.neoforged.neoforge.common.loot.LootTableIdCondition;
//
//public class ModGlobalLootModifiersProvider extends GlobalLootModifierProvider {
//    public ModGlobalLootModifiersProvider(PackOutput output) {
//        super(output, Animalia.MODID);
//    }
//
//    @Override
//    protected void start() {
//        add("tadpole_from_tadpole", new AddItemModifier(new LootItemCondition[]{
//                new LootTableIdCondition.Builder(ResourceLocation.fromNamespaceAndPath("entities/tadpole")).build() }, ModItems.TADPOLE.get()));
//    }
//}
