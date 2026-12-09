package net.industria.industria.common.multiblock.alloyer;

import net.industria.industria.common.multiblock.MultiblockModelProperties;
import net.industria.industria.common.registration.Registration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.data.ModelData;

import java.util.Objects;

public class AlloyerDummyBlockEntity extends BlockEntity {
    private BlockPos controllerPos;

    private static final int X_SIZE = 3;
    private static final int Y_SIZE = 2;
    private static final int Z_SIZE = 2;


    public AlloyerDummyBlockEntity(BlockPos pos, BlockState blockState) {
        super(Registration.ALLOYER_BLOCK_ENTITY.get(), pos, blockState);
    }

    public void setControllerPos(BlockPos controllerPos) {
        this.controllerPos = controllerPos.immutable();
        setChanged();
        if (level != null && !level.isClientSide) {
            BlockState state = getBlockState();
            level.sendBlockUpdated(worldPosition, state, state, Block.UPDATE_CLIENTS);
        }
    }

    public BlockPos getControllerPos() {
        return controllerPos;
    }

    @Override
    public ModelData getModelData() {
        // The saved controller position is sufficient even when its chunk is absent.
        return controllerPos == null ? ModelData.EMPTY : MultiblockModelProperties.forOffset(getRelativePos());
    }
    public BlockPos getRelativePos() {
        if (controllerPos == null) {
            return BlockPos.ZERO;
        }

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

        return getBlockPos()
                .subtract(controllerPos)
                .offset(rotatedOffset);
    }

    @Override
    protected void saveAdditional(
            CompoundTag tag,
            HolderLookup.Provider registries
    ) {
        super.saveAdditional(tag, registries);

        if (controllerPos != null) {
            tag.putLong("ControllerPos", controllerPos.asLong());
        }
    }

    @Override
    protected void loadAdditional(
            CompoundTag tag,
            HolderLookup.Provider registries
    ) {
        super.loadAdditional(tag, registries);

        BlockPos previous = controllerPos;
        controllerPos = tag.contains("ControllerPos")
                ? BlockPos.of(tag.getLong("ControllerPos"))
                : null;
        if (level != null && level.isClientSide && !Objects.equals(previous, controllerPos)) {
            // Both the chunk tag and live update packet reach this method.
            requestModelDataUpdate();
            BlockState state = getBlockState();
            level.sendBlockUpdated(worldPosition, state, state, Block.UPDATE_CLIENTS);
        }
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveWithoutMetadata(registries);
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }


}
