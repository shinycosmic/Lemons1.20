package net.lemon.animalia.registry;

import net.lemon.animalia.Animalia;
import net.lemon.animalia.block.*;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Animalia.MODID);

//    public static final DeferredBlock<Block> FILTER_TRAP = registerBlock("filter_trap", () -> new FilterTrapBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion()));
//    public static final DeferredBlock<Block> MOUND_NEST = registerBlock("mound_nest", () -> new MoundNestBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.SAND).noOcclusion().noLootTable()));
    public static final DeferredBlock<Block> TERMITE_MOUND = registerBlock("termite_mound", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.SAND)));
    public static final DeferredBlock<Block> RED_TERMITE_MOUND = registerBlock("red_termite_mound", () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.RED_SAND)));


    //Plants
    public static final DeferredBlock<Block> ALGAE_MAT = registerBlock("algae_mat", () -> new AlgaeMatBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.GLOW_LICHEN).noOcclusion().noCollission().sound(SoundType.VINE).lightLevel(state -> 0)));
    public static final DeferredBlock<Block> KAEMPFERIA_PULCHRA = registerFlowerBlock("kaempferia_pulchra", MobEffects.FIRE_RESISTANCE);
    public static final DeferredBlock<Block> SAGITTARIA = registerBlock("sagittaria", () -> new SemiaquaticPlantBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TALL_GRASS).noOcclusion().noCollission()));

    //Statics
    public static final DeferredBlock<Block> BLUE_MUSSEL = registerBlock("blue_mussel", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
    public static final DeferredBlock<Block> SWAN_MUSSEL = registerBlock("swan_mussel", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
    public static final DeferredBlock<Block> ALGAE_CRUSTED_MUSSEL = registerBlock("algae_crusted_mussel", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
    public static final DeferredBlock<Block> CREAM_MUSSEL = registerBlock("cream_mussel", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
    public static final DeferredBlock<Block> YELLOW_MUSSEL = registerBlock("yellow_mussel", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
    public static final DeferredBlock<Block> BLACK_MUSSEL = registerBlock("black_mussel", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
    public static final DeferredBlock<Block> PING_PONG_TREE_SPONGE = registerBlock("ping_pong_tree_sponge", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));
    public static final DeferredBlock<Block> HARP_SPONGE = registerBlock("harp_sponge", () -> new AnyAttachWaterStaticBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.TUBE_CORAL).noOcclusion().noCollission()));





    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> DeferredBlock<Block> registerFlowerBlock(String name, Holder<MobEffect> effect) {
        DeferredBlock<Block> toReturn = BLOCKS.register(name, () -> new FlowerBlock(effect, 5, BlockBehaviour.Properties.ofFullCopy(Blocks.ALLIUM).noOcclusion().noCollission()));
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    public static <T extends Block> DeferredItem<Item> registerBlockItem(String name, DeferredBlock<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}