package net.industria.industria.common.multiblock.alloyer;

import net.industria.industria.common.multiblock.utils.MultiblockFormer;
import net.industria.industria.common.registration.IndustriaBlocks;
import net.industria.industria.common.registration.Registration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class AlloyerMultiblockFormer extends MultiblockFormer {
    public static final AlloyerMultiblockFormer FORMER = new AlloyerMultiblockFormer();

    private static final int X_SIZE = 3;
    private static final int Y_SIZE = 2;
    private static final int Z_SIZE = 2;


    // checks +x -> +y -> +z
    private static final Block[] BLOCK_LIST = {
            // 0,0,0
            IndustriaBlocks.STEEL_SCAFFOLDING.get(),
            IndustriaBlocks.BASIC_CONTROLLER.get(),
            IndustriaBlocks.STEEL_SCAFFOLDING.get(),
            // 0,1,0
            IndustriaBlocks.STEEL_SCAFFOLDING.get(),
            IndustriaBlocks.STEEL_SCAFFOLDING.get(),
            IndustriaBlocks.STEEL_SCAFFOLDING.get(),
            // 0,0,1
            IndustriaBlocks.STEEL_SCAFFOLDING.get(),
            IndustriaBlocks.STEEL_SCAFFOLDING.get(),
            IndustriaBlocks.STEEL_SCAFFOLDING.get(),
            // 0,1,1
            IndustriaBlocks.STEEL_SCAFFOLDING.get(),
            IndustriaBlocks.STEEL_BLOCK.get(),
            IndustriaBlocks.STEEL_SCAFFOLDING.get(),
    };

    private AlloyerMultiblockFormer() {
        super(
                X_SIZE, Y_SIZE, Z_SIZE,
                BLOCK_LIST,
                new BlockPos(1, 0, 0)
        );
    }

    @Override
    protected boolean formStructure(
            Level world, Direction facing,
            BlockPos origin) {

        // TODO: Replace blocks with formed Alloyer parts.

        return true;
    }
}
