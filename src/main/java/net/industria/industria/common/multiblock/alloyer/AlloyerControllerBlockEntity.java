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
}
