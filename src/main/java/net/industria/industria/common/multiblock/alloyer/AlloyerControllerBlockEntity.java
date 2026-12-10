package net.industria.industria.common.multiblock.alloyer;

import net.industria.industria.common.multiblock.MultiblockModelProperties;
import net.industria.industria.common.registration.Registration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.neoforged.neoforge.common.util.Lazy;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;

import javax.annotation.Nonnull;

public class AlloyerControllerBlockEntity extends BlockEntity {

    public static final String ITEMS_TAG = "Inventory";

    public static final int SLOT_COUNT = 5;

    public static final int INPUT_1_SLOT = 0;
    public static final int INPUT_2_SLOT = 1;
    public static final int INPUT_3_SLOT = 2;
    public static final int OUTPUT_1_SLOT = 3;
    public static final int OUTPUT_2_SLOT = 4;

    private ItemStackHandler items = createItemHandler();
    private Lazy<IItemHandler> itemHandler = Lazy.of(() -> items);


    public AlloyerControllerBlockEntity(BlockPos pos, BlockState blockState) {
        super(Registration.ALLOYER_CONTROLLER_BLOCK_ENTITY.get(), pos, blockState);
    }

    public void tickServer() {
        // nothing yet
    }

    @Override
    public ModelData getModelData() {
        // The saved controller position is sufficient even when its chunk is absent.
        return MultiblockModelProperties.forOffset(getRelativePos());
    }

    private BlockPos getRelativePos() {

        Direction facing = getBlockState()
                .getValue(BlockStateProperties.HORIZONTAL_FACING);

        BlockPos offset = AlloyerMultiblockFormer.OFFSET;


        return AlloyerMultiblockFormer.getRotatedOffset(facing, offset);
    }

    @Override
    public void onLoad() {
        super.onLoad();

        if (level != null && level.isClientSide) {
            requestModelDataUpdate();

            level.sendBlockUpdated(
                    worldPosition,
                    getBlockState(),
                    getBlockState(),
                    Block.UPDATE_ALL
            );
        }
    }


    @Nonnull
    private ItemStackHandler createItemHandler() {
        return new ItemStackHandler(SLOT_COUNT) {

            @Override
            public boolean isItemValid(int slot, ItemStack stack) {
                return slot != OUTPUT_1_SLOT && slot != OUTPUT_2_SLOT;
            }

            @Override
            protected void onContentsChanged(int slot) {
                setChanged();
            }
        };
    }

    public IItemHandler getItems() {
        return itemHandler.get();
    }
}
