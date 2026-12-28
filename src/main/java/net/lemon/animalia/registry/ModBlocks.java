//package net.lemon.animalia.registry;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.block.*;
//import net.minecraft.core.registries.Registries;
//import net.minecraft.world.effect.MobEffect;
//import net.minecraft.world.effect.MobEffects;
//import net.minecraft.world.item.BlockItem;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.level.block.*;
//import net.minecraft.world.level.block.state.BlockBehaviour;
//import net.minecraft.world.level.block.state.properties.BlockSetType;
//import net.neoforged.bus.api.IEventBus;
//import net.neoforged.neoforge.registries.DeferredRegister;
//import net.neoforged.neoforge.registries.DeferredHolder;
//
//import java.util.function.Supplier;
//
//public class ModBlocks {
//    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, Animalia.MODID);
//
//    public static final DeferredHolder<Block, Block> FILTER_TRAP = registerBlock("filter_trap", () -> new FilterTrapBlock(BlockBehaviour.Properties.copy(Blocks.OAK_PLANKS).noOcclusion()));
//    public static final DeferredHolder<Block, Block> MOUND_NEST = registerBlock("mound_nest", () -> new MoundNestBlock(BlockBehaviour.Properties.copy(Blocks.SAND).noOcclusion().noLootTable()));
//    public static final DeferredHolder<Block, Block> TERMITE_MOUND = registerBlock("termite_mound", () -> new Block(BlockBehaviour.Properties.copy(Blocks.SAND)));
//    public static final DeferredHolder<Block, Block> RED_TERMITE_MOUND = registerBlock("red_termite_mound", () -> new Block(BlockBehaviour.Properties.copy(Blocks.RED_SAND)));
//
//
//    //Plants
//    public static final DeferredHolder<Block, Block> ALGAE_MAT = registerBlock("algae_mat", () -> new AlgaeMatBlock(BlockBehaviour.Properties.copy(Blocks.GLOW_LICHEN).noOcclusion().noCollission().sound(SoundType.VINE).lightLevel(state -> 0)));
//    public static final DeferredHolder<Block, Block> KAEMPFERIA_PULCHRA = registerFlowerBlock("kaempferia_pulchra", MobEffects.FIRE_RESISTANCE);
//    public static final DeferredHolder<Block, Block> SAGITTARIA = registerBlock("sagittaria", () -> new SemiaquaticPlantBlock(BlockBehaviour.Properties.copy(Blocks.TALL_GRASS).noOcclusion().noCollission()));
//
//    //Statics
//    public static final DeferredHolder<Block, Block> BLUE_MUSSEL = registerBlock("blue_mussel", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.copy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
//    public static final DeferredHolder<Block, Block> SWAN_MUSSEL = registerBlock("swan_mussel", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.copy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
//    public static final DeferredHolder<Block, Block> ALGAE_CRUSTED_MUSSEL = registerBlock("algae_crusted_mussel", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.copy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
//    public static final DeferredHolder<Block, Block> CREAM_MUSSEL = registerBlock("cream_mussel", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.copy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
//    public static final DeferredHolder<Block, Block> YELLOW_MUSSEL = registerBlock("yellow_mussel", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.copy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
//    public static final DeferredHolder<Block, Block> BLACK_MUSSEL = registerBlock("black_mussel", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.copy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
//    public static final DeferredHolder<Block, Block> PING_PONG_TREE_SPONGE = registerBlock("ping_pong_tree_sponge", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.copy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
//    public static final DeferredHolder<Block, Block> HARP_SPONGE = registerBlock("harp_sponge", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.copy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
//
//
//
//
//
//
//
//    private static <T extends Block> DeferredHolder<T, T> registerBlock(String name, Supplier<T> block) {
//        DeferredHolder<T, T> toReturn = BLOCKS.register(name, block);
//        registerBlockItem(name, toReturn);
//        return toReturn;
//    }
//
//    private static <T extends Block> DeferredHolder<Block, Block> registerFlowerBlock(String name, MobEffect effect) {
//        DeferredHolder<Block, Block> toReturn = BLOCKS.register(name, () -> new FlowerBlock(() -> effect, 5, BlockBehaviour.Properties.copy(Blocks.ALLIUM).noOcclusion().noCollission()));
//        registerBlockItem(name, toReturn);
//        return toReturn;
//    }
//
//    public static <T extends Block> DeferredHolder<Item, Item> registerBlockItem(String name, DeferredHolder<T, T> block) {
//        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
//    }
//
//    public static void register(IEventBus bus) {
//        BLOCKS.register(bus);
//    }
//}
