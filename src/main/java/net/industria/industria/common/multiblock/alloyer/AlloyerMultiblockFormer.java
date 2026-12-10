package net.industria.industria.common.multiblock.alloyer;

import net.industria.industria.common.multiblock.utils.MultiblockFormer;
import net.industria.industria.common.registration.IndustriaBlocks;
import net.industria.industria.common.registration.Registration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class AlloyerMultiblockFormer extends MultiblockFormer {
    public static final BlockPos OFFSET = new BlockPos(1,0,0);

    public static final AlloyerMultiblockFormer FORMER = new AlloyerMultiblockFormer();


    private AlloyerMultiblockFormer() {
        super(
                3, 2, 2,
                new Block[] {
                        // Bottom front
                        IndustriaBlocks.STEEL_SCAFFOLDING.get(),
                        IndustriaBlocks.BASIC_CONTROLLER.get(),
                        IndustriaBlocks.STEEL_SCAFFOLDING.get(),

                        // Top front
                        IndustriaBlocks.STEEL_SCAFFOLDING.get(),
                        IndustriaBlocks.STEEL_SCAFFOLDING.get(),
                        IndustriaBlocks.STEEL_SCAFFOLDING.get(),

                        // Bottom back
                        IndustriaBlocks.STEEL_SCAFFOLDING.get(),
                        IndustriaBlocks.STEEL_SCAFFOLDING.get(),
                        IndustriaBlocks.STEEL_SCAFFOLDING.get(),

                        // Top back
                        IndustriaBlocks.STEEL_SCAFFOLDING.get(),
                        IndustriaBlocks.STEEL_BLOCK.get(),
                        IndustriaBlocks.STEEL_SCAFFOLDING.get()
                },
                OFFSET
        );
    }

    @Override
    protected boolean formStructure(
            Level world, Direction facing,
            BlockPos origin) {

        BlockPos controllerPos = getWorldPos(
                origin, facing, 1, 0, 0
        );

        // Place the controller first.
        world.setBlock(
                controllerPos,
                Registration.ALLOYER_CONTROLLER_BLOCK.get()
                        .defaultBlockState()
                        .setValue(BlockStateProperties.HORIZONTAL_FACING, facing),
                Block.UPDATE_ALL
        );

        if (!(world.getBlockEntity(controllerPos)
                instanceof AlloyerControllerBlockEntity controller)) {
            return false;
        }

        // Replace the remaining blocks with dummies.
        for (int z = 0; z < Z_SIZE; z++) {
            for (int y = 0; y < Y_SIZE; y++) {
                for (int x = 0; x < X_SIZE; x++) {

                    BlockPos pos = getWorldPos(
                            origin, facing, x, y, z
                    );

                    if (pos.equals(controllerPos)) {
                        continue;
                    }

                    world.setBlock(
                            pos,
                            Registration.ALLOYER_BLOCK.get()
                                    .defaultBlockState()
                                    .setValue(
                                            BlockStateProperties.HORIZONTAL_FACING,
                                            facing
                                    ),
                            Block.UPDATE_ALL
                    );

                    if (world.getBlockEntity(pos)
                            instanceof AlloyerDummyBlockEntity dummy) {

                        dummy.setControllerPos(controllerPos);
                        dummy.setChanged();
                    }
                }
            }
        }

        controller.setChanged();

        return true;
    }

    public static BlockPos getRotatedOffset(Direction facing, BlockPos offset) {
        int x = offset.getX();
        int y = offset.getY();
        int z = offset.getZ();

        return switch (facing) {
            case EAST  -> new BlockPos(AlloyerMultiblockFormer.FORMER.Z_SIZE - 1 - z, y, x);
            case SOUTH -> new BlockPos(AlloyerMultiblockFormer.FORMER.X_SIZE - 1 - x, y, AlloyerMultiblockFormer.FORMER.Z_SIZE - 1 - z);
            case WEST  -> new BlockPos(z, y, AlloyerMultiblockFormer.FORMER.X_SIZE - 1 - x);
            default    -> offset;
        };
    }
}
