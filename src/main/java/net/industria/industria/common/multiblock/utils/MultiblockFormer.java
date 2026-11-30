package net.industria.industria.common.multiblock.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public abstract class MultiblockFormer {

    protected final int X_SIZE;
    protected final int Y_SIZE;
    protected final int Z_SIZE;

    protected final Block[] BLOCK_LIST;
    protected final BlockPos CONTROLLER_OFFSET;

    protected MultiblockFormer(
            int xSize,
            int ySize,
            int zSize,
            Block[] blocks,
            BlockPos controllerOffset) {

        this.X_SIZE = xSize;
        this.Y_SIZE = ySize;
        this.Z_SIZE = zSize;

        if (blocks.length != xSize * ySize * zSize) {
            throw new IllegalArgumentException(
                    "Invalid multiblock dimensions"
            );
        }

        this.BLOCK_LIST = blocks.clone();
        this.CONTROLLER_OFFSET = controllerOffset;
    }

    protected int getIndex(int x, int y, int z) {
        return x + y * X_SIZE + z * X_SIZE * Y_SIZE;
    }

    protected BlockPos getWorldPos(
            BlockPos origin, Direction facing,
            int x, int y, int z) {

        return origin
                .relative(facing.getClockWise(), x)
                .above(y)
                .relative(facing.getOpposite(), z);
    }

    protected BlockPos getOrigin(
            BlockPos controllerPos, Direction facing) {

        return getWorldPos(
                controllerPos,
                facing,
                -CONTROLLER_OFFSET.getX(),
                -CONTROLLER_OFFSET.getY(),
                -CONTROLLER_OFFSET.getZ()
        );
    }

    protected boolean isValidStructure(
            Level world, Direction facing,
            BlockPos origin) {

        for (int z = 0; z < Z_SIZE; z++) {
            for (int y = 0; y < Y_SIZE; y++) {
                for (int x = 0; x < X_SIZE; x++) {

                    BlockPos pos = getWorldPos(
                            origin, facing, x, y, z
                    );

                    Block required =
                            BLOCK_LIST[getIndex(x, y, z)];

                    if (!world.hasChunkAt(pos)) {
                        return false;
                    }

                    if (!world.getBlockState(pos).is(required)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    public final boolean form(
            Level world, BlockPos controllerPos) {

        if (world.isClientSide) return false;

        for (Direction facing : Direction.Plane.HORIZONTAL) {

            BlockPos origin = getOrigin(
                    controllerPos, facing
            );

            if (isValidStructure(world, facing, origin)) {
                return formStructure(world, facing, origin);
            }
        }

        return false;
    }

    protected abstract boolean formStructure(
            Level world, Direction facing,
            BlockPos origin
    );
}