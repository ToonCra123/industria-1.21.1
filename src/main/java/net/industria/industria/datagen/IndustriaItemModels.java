package net.industria.industria.datagen;

import net.industria.industria.Industria;
import net.industria.industria.common.registration.IndustriaBlocks;
import net.industria.industria.common.registration.IndustriaItems;
import net.industria.industria.common.registration.Registration;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class IndustriaItemModels extends ItemModelProvider {

    public IndustriaItemModels(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Industria.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        // Items
        basicItem(IndustriaItems.STEEL_INGOT.get());
        basicItem(IndustriaItems.WRENCH.get());
        basicItem(IndustriaItems.SILVER_INGOT.get());
        basicItem(IndustriaItems.BRONZE_INGOT.get());
        basicItem(IndustriaItems.STEEL_ROD.get());
        basicItem(IndustriaItems.TIN_INGOT.get());

        // Block Items
        withExistingParent(IndustriaBlocks.COKE_BRICK.getId().getPath(), modLoc("block/coke_brick"));
        withExistingParent(IndustriaBlocks.STEEL_SCAFFOLDING.getId().getPath(), modLoc("block/steel_scaffolding"));
        withExistingParent(IndustriaBlocks.STEEL_BLOCK.getId().getPath(), modLoc("block/steel_block"));
        withExistingParent(IndustriaBlocks.SILVER_ORE.getId().getPath(), modLoc("block/silver_ore"));
        withExistingParent(IndustriaBlocks.BASIC_CONTROLLER.getId().getPath(), modLoc("block/basic_controller"));
    }
}
