package net.industria.industria.common.container.blastfurnace;

import net.industria.industria.common.registration.Registration;
import net.industria.industria.common.multiblock.cokeoven.CokeOvenMultiblockController;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.SlotItemHandler;

import java.util.function.IntSupplier;

import static net.industria.industria.common.multiblock.cokeoven.CokeOvenMultiblockController.*;

public class CokeOvenContainer extends AbstractContainerMenu {
    private final BlockPos pos;

    private DataSlot progress;
    private DataSlot maxProgress;
    private DataSlot burnTime;
    private DataSlot maxBurnTime;

    public CokeOvenContainer(int windowId, Player player, BlockPos pos) {
        super(Registration.COKE_OVEN_CONTAINER.get(), windowId);
        this.pos = pos;
        if (player.level().getBlockEntity(pos) instanceof CokeOvenMultiblockController oven) {
            addSlot(new SlotItemHandler(oven.getItems(), IO_1_SLOT, 46, 16));
            addSlot(new SlotItemHandler(oven.getItems(), IO_2_SLOT, 64, 16));
            addSlot(new SlotItemHandler(oven.getItems(), FUEL_SLOT, 56, 53));
            addSlot(new SlotItemHandler(oven.getItems(), OUTPUT_SLOT, 115, 35));

            progress = syncData(player, oven::getProgress);
            maxProgress = syncData(player, oven::getMaxProgress);
            burnTime = syncData(player, oven::getBurnTime);
            maxBurnTime = syncData(player, oven::getMaxBurnTime);
        }
        layoutPlayerInventorySlots(player.getInventory(), 8, 84);
    }

    private int addSlotRange(Container playerInventory, int index, int x, int y, int amount, int dx) {
        for (int i = 0 ; i < amount ; i++) {
            addSlot(new Slot(playerInventory, index, x, y));
            x += dx;
            index++;
        }
        return index;
    }

    private int addSlotBox(Container playerInventory, int index, int x, int y, int horAmount, int dx, int verAmount, int dy) {
        for (int j = 0 ; j < verAmount ; j++) {
            index = addSlotRange(playerInventory, index, x, y, horAmount, dx);
            y += dy;
        }
        return index;
    }

    private void layoutPlayerInventorySlots(Container playerInventory, int leftCol, int topRow) {
        // Player inventory
        addSlotBox(playerInventory, 9, leftCol, topRow, 9, 18, 3, 18);

        // Hotbar
        topRow += 58;
        addSlotRange(playerInventory, 0, leftCol, topRow, 9, 18);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem()) {
            ItemStack stack = slot.getItem();
            itemstack = stack.copy();
            if (index < SLOT_COUNT) {
                if (!this.moveItemStackTo(stack, SLOT_COUNT, Inventory.INVENTORY_SIZE + SLOT_COUNT, true)) {
                    return ItemStack.EMPTY;
                }
            }
            if (!this.moveItemStackTo(stack, IO_1_SLOT, IO_1_SLOT+1, false)) {
                if (index < 27 + SLOT_COUNT) {
                    if (!this.moveItemStackTo(stack, 27 + SLOT_COUNT, 36 + SLOT_COUNT, false)) {
                        return ItemStack.EMPTY;
                    }
                } else if (index < Inventory.INVENTORY_SIZE + SLOT_COUNT && !this.moveItemStackTo(stack, SLOT_COUNT, 27 + SLOT_COUNT, false)) {
                    return ItemStack.EMPTY;
                }
            }

            if (stack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }

            if (stack.getCount() == itemstack.getCount()) {
                return ItemStack.EMPTY;
            }

            slot.onTake(player, stack);
        }

        return itemstack;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(
                ContainerLevelAccess.create(player.level(), pos),
                player,
                Registration.COKE_OVEN_CONTROLLER_BLOCK.get()
        );
    }

    private DataSlot syncData(Player player, IntSupplier getter) {
        return addDataSlot(player.level().isClientSide
                ? DataSlot.standalone()
                : new DataSlot() {
            @Override
            public int get() {
                return getter.getAsInt();
            }

            @Override
            public void set(int value) {}
        });
    }

    public int getScaledProgress(int pixels) {
        return maxProgress.get() > 0
                ? progress.get() * pixels / maxProgress.get()
                : 0;
    }

    public int getScaledBurnTime(int pixels) {
        return maxBurnTime.get() > 0
                ? burnTime.get() * pixels / maxBurnTime.get()
                : 0;
    }

    public boolean isBurning() {
        return burnTime.get() > 0;
    }
}
