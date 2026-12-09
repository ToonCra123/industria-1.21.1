package net.industria.industria.common.multiblock.alloyer;

import net.industria.industria.common.multiblock.MultiblockModelProperties;
import net.industria.industria.common.registration.Registration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.data.ModelData;

public class AlloyerControllerBlockEntity extends BlockEntity {

    private static final int X_SIZE = 3;
    private static final int Y_SIZE = 2;
    private static final int Z_SIZE = 2;

    public AlloyerControllerBlockEntity(BlockPos pos, BlockState blockState) {
        super(Registration.ALLOYER_CONTROLLER_BLOCK_ENTITY.get(), pos, blockState);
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

        int x = offset.getX();
        int y = offset.getY();
        int z = offset.getZ();

        BlockPos rotatedOffset = switch (facing) {
            case EAST  -> new BlockPos(Z_SIZE - 1 - z, y, x);
            case SOUTH -> new BlockPos(X_SIZE - 1 - x, y, Z_SIZE - 1 - z);
            case WEST  -> new BlockPos(z, y, X_SIZE - 1 - x);
            default    -> offset;
        };

        return rotatedOffset;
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
}
