package net.industria.industria.common.registration;

import net.industria.industria.Industria;
import net.industria.industria.common.container.blastfurnace.CokeOvenContainer;
import net.industria.industria.common.multiblock.alloyer.AlloyerControllerBlock;
import net.industria.industria.common.multiblock.alloyer.AlloyerControllerBlockEntity;
import net.industria.industria.common.multiblock.alloyer.AlloyerDummyBlock;
import net.industria.industria.common.multiblock.alloyer.AlloyerDummyBlockEntity;
import net.industria.industria.common.multiblock.cokeoven.CokeOvenBlock;
import net.industria.industria.common.multiblock.cokeoven.CokeOvenControllerBlock;
import net.industria.industria.common.multiblock.cokeoven.CokeOvenMultiblockController;
import net.industria.industria.common.multiblock.cokeoven.CokeOvenMultiblockDummy;
import net.industria.industria.common.recipe.blast.BlastFurnaceRecipe;
import net.industria.industria.common.recipe.blast.BlastFurnaceRecipeSerializer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.*;

import java.util.function.Supplier;

import static net.industria.industria.Industria.MODID;

public class Registration {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(BuiltInRegistries.ENTITY_TYPE, MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(BuiltInRegistries.MENU, MODID);
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
            DeferredRegister.create(
                    Registries.RECIPE_TYPE,
                    Industria.MODID
            );
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(
                    Registries.RECIPE_SERIALIZER,
                    Industria.MODID
            );


    /*
     ***********************************************************
     *
     *
     *                     Multiblocks
     *
     *
     ***********************************************************
     */
    // Blast Furnace TODO: Rename from coke oven to blast furnace
    public static final DeferredBlock<CokeOvenControllerBlock> COKE_OVEN_CONTROLLER_BLOCK = BLOCKS.registerBlock("coke_oven_controller", CokeOvenControllerBlock::new,
            BlockBehaviour.Properties.of().strength(2.0f).noOcclusion());
    public static final Supplier<BlockEntityType<CokeOvenMultiblockController>> COKE_OVEN_CONTROLLER_BLOCK_ENTITY = BLOCK_ENTITIES.register("coke_oven_controller_block_entity",
            () -> BlockEntityType.Builder.of(CokeOvenMultiblockController::new, COKE_OVEN_CONTROLLER_BLOCK.get()).build(null));
    public static final DeferredBlock<CokeOvenBlock> COKE_OVEN_BLOCK = BLOCKS.registerBlock("coke_oven_block", CokeOvenBlock::new,
            BlockBehaviour.Properties.of().strength(2.0f).noOcclusion());
    public static final Supplier<BlockEntityType<CokeOvenMultiblockDummy>> COKE_OVEN_BLOCK_ENTITY = BLOCK_ENTITIES.register("coke_oven_dummy_block_entity",
            () -> BlockEntityType.Builder.of(CokeOvenMultiblockDummy::new, COKE_OVEN_BLOCK.get()).build(null));

    // Alloyer
    public static final DeferredBlock<AlloyerControllerBlock> ALLOYER_CONTROLLER_BLOCK = BLOCKS.registerBlock("alloyer_controller", AlloyerControllerBlock::new,
            BlockBehaviour.Properties.of().sound(SoundType.METAL).noOcclusion());
    public static final Supplier<BlockEntityType<AlloyerControllerBlockEntity>> ALLOYER_CONTROLLER_BLOCK_ENTITY = BLOCK_ENTITIES.register("alloyer_controller_block_entity",
            () -> BlockEntityType.Builder.of(AlloyerControllerBlockEntity::new, ALLOYER_CONTROLLER_BLOCK.get()).build(null));
    public static final DeferredBlock<AlloyerDummyBlock> ALLOYER_BLOCK = BLOCKS.registerBlock("alloyer_block", AlloyerDummyBlock::new,
            BlockBehaviour.Properties.of().sound(SoundType.METAL).noOcclusion());
    public static final Supplier<BlockEntityType<AlloyerDummyBlockEntity>> ALLOYER_BLOCK_ENTITY = BLOCK_ENTITIES.register("alloyer_dummy_block_entity",
            () -> BlockEntityType.Builder.of(AlloyerDummyBlockEntity::new, ALLOYER_BLOCK.get()).build(null));

    // Displays for MB
    public static final DeferredItem<Item> BLAST_FURNACE_DISPLAY =
            ITEMS.register("coke_oven_display",
                    () -> new Item(new Item.Properties()));

    /*
     ***********************************************************
     *
     *
     *                     Menus
     *
     *
     ***********************************************************
     */
    public static final Supplier<MenuType<CokeOvenContainer>> COKE_OVEN_CONTAINER = MENU_TYPES.register("coke_oven_block",
            () -> IMenuTypeExtension.create((windowId, inv, data) -> new CokeOvenContainer(windowId, inv.player, data.readBlockPos())));



    /*
     ***********************************************************
     *
     *
     *                     Recipes
     *
     *
     ***********************************************************
     */
    public static final Supplier<RecipeType<BlastFurnaceRecipe>>
            BLAST_FURNACE_RECIPE_TYPE =
            RECIPE_TYPES.register("blast_furnace",
                    () -> new RecipeType<BlastFurnaceRecipe>() {});

    public static final Supplier<RecipeSerializer<BlastFurnaceRecipe>>
            BLAST_FURNACE_RECIPE_SERIALIZER =
            RECIPE_SERIALIZERS.register("blast_furnace",
                    BlastFurnaceRecipeSerializer::new);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> INDUSTRIA_TAB = CREATIVE_MODE_TABS.register("industria_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.industria"))
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(() -> IndustriaItems.SILVER_INGOT.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(IndustriaItems.STEEL_INGOT.get());
                output.accept(IndustriaBlocks.STEEL_BLOCK_ITEM.get());
                output.accept(IndustriaItems.SILVER_INGOT.get());
                output.accept(IndustriaItems.STEEL_ROD.get());
                output.accept(IndustriaItems.BRONZE_INGOT.get());
                output.accept(IndustriaItems.TIN_INGOT.get());
                output.accept(IndustriaItems.WRENCH.get());

                output.accept(IndustriaBlocks.SILVER_ORE_ITEM.get());

                output.accept(IndustriaBlocks.COKE_BRICK_ITEM.get());
                output.accept(IndustriaBlocks.BASIC_CONTROLLER_ITEM.get());
                output.accept(IndustriaBlocks.STELL_SCAFFOLDING_ITEM.get());

            }
            ).build());

    public static void init(IEventBus modEventBus) {
        IndustriaBlocks.init(modEventBus);
        IndustriaItems.init(modEventBus);
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        ENTITY_TYPES.register(modEventBus);
        BLOCK_ENTITIES.register(modEventBus);
        MENU_TYPES.register(modEventBus);
        CREATIVE_MODE_TABS.register(modEventBus);
        RECIPE_SERIALIZERS.register(modEventBus);
        RECIPE_TYPES.register(modEventBus);
    }
}
