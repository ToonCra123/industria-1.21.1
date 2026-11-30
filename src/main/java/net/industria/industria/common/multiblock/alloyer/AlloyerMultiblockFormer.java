package net.industria.industria.common.multiblock.alloyer;

import net.industria.industria.common.multiblock.utils.MultiblockFormer;
import net.industria.industria.common.registration.Registration;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class AlloyerMultiblockFormer extends MultiblockFormer {
    public static final AlloyerMultiblockFormer FORMER = new AlloyerMultiblockFormer();

    private int X_SIZE = 3;
    private int Y_SIZE = 2;
    private int Z_SIZE = 2;


    // checks +x -> +y -> +z
    private static final Block[] BLOCK_LIST = {
            // 0,0,0
            Registration.STEEL_SCAFFOLDING.get(),
            Registration.BASIC_CONTROLLER.get(),
            Registration.STEEL_SCAFFOLDING.get(),
            // 0,1,0
            Registration.STEEL_SCAFFOLDING.get(),
            Registration.STEEL_SCAFFOLDING.get(),
            Registration.STEEL_SCAFFOLDING.get(),
            // 0,0,1
            Registration.STEEL_SCAFFOLDING.get(),
            Registration.STEEL_SCAFFOLDING.get(),
            Registration.STEEL_SCAFFOLDING.get(),
            // 0,1,1
            Registration.STEEL_SCAFFOLDING.get(),
            Registration.STEEL_BLOCK.get(),
            Registration.STEEL_SCAFFOLDING.get(),
    };

    private AlloyerMultiblockFormer() {
        super(
                3, 2, 2,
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
