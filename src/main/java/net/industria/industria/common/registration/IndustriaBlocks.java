package net.industria.industria.common.registration;

import net.industria.industria.common.block.CokeBrickBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static net.industria.industria.Industria.MODID;

public class IndustriaBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);


    // Blocks
    public static final DeferredBlock<CokeBrickBlock> COKE_BRICK = BLOCKS.registerBlock("coke_brick", CokeBrickBlock::new,
            BlockBehaviour.Properties.of().sound(SoundType.DEEPSLATE_BRICKS).explosionResistance(6.0f).strength(2.0f));
    public static final DeferredBlock<Block> STEEL_SCAFFOLDING = BLOCKS.registerBlock("steel_scaffolding", Block::new,
            BlockBehaviour.Properties.of().noOcclusion().sound(SoundType.METAL));
    public static final DeferredBlock<Block> BASIC_CONTROLLER = BLOCKS.registerBlock("basic_controller", Block::new,
            BlockBehaviour.Properties.of().sound(SoundType.METAL));
    public static final DeferredBlock<Block> STEEL_BLOCK = BLOCKS.registerBlock("steel_block", Block::new,
            BlockBehaviour.Properties.of());
    public static final DeferredBlock<Block> SILVER_ORE = BLOCKS.registerBlock("silver_ore", Block::new,
            BlockBehaviour.Properties.of());

    // Block Items
    public static final DeferredItem<BlockItem> COKE_BRICK_ITEM = ITEMS.register("coke_brick",
            () -> new BlockItem(COKE_BRICK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> STELL_SCAFFOLDING_ITEM = ITEMS.register("steel_scaffolding",
            () -> new BlockItem(STEEL_SCAFFOLDING.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> BASIC_CONTROLLER_ITEM = ITEMS.register("basic_controller",
            () -> new BlockItem(BASIC_CONTROLLER.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> STEEL_BLOCK_ITEM = ITEMS.register("steel_block",
            () -> new BlockItem(STEEL_BLOCK.get(), new Item.Properties()));
    public static final DeferredItem<BlockItem> SILVER_ORE_ITEM = ITEMS.register("silver_ore",
            () -> new BlockItem(SILVER_ORE.get(), new Item.Properties()));

    public static void init(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
    }
}
