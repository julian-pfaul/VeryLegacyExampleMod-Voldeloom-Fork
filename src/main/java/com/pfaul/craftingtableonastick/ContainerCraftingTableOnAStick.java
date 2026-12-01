package com.pfaul.craftingtableonastick;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerWorkbench;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ContainerCraftingTableOnAStick extends ContainerWorkbench {
    public ContainerCraftingTableOnAStick(InventoryPlayer inventory, World world) {
        super(inventory, world, 0, 0, 0);
    }

    @Override
    protected Slot addSlotToContainer(Slot slot) {
        if (!(slot instanceof LockedSlot)) {
            if (slot.getHasStack()) {
                ItemStack itemStack = slot.getStack();

                if (itemStack.getItem() instanceof CraftingTableOnAStickItem) {
                    int metadata = itemStack.getItemDamage();

                    if (metadata == CraftingTableOnAStickItem.METADATA_TABLE_OPEN) {
                        Slot lockedSlot = new LockedSlot(slot);

                        return super.addSlotToContainer(lockedSlot);
                    }
                }
            }
        }

        return super.addSlotToContainer(slot);
    }

    @Override
    public void onContainerClosed(EntityPlayer player) {
        if (!player.isClientWorld()) {
            @SuppressWarnings("UnnecessaryLocalVariable")
            EntityPlayer serverPlayer = player;

            ItemStack cursorItemStack = serverPlayer.inventory.getItemStack();

            if (cursorItemStack != null && !serverPlayer.inventory.addItemStackToInventory(cursorItemStack)) {
                serverPlayer.dropPlayerItem(cursorItemStack);
            }

            serverPlayer.inventory.setItemStack(null);

            for (int index = 0; index < 9; ++index) {
                ItemStack stack = this.craftMatrix.getStackInSlotOnClosing(index);

                if (stack != null && !serverPlayer.inventory.addItemStackToInventory(stack)) {
                    serverPlayer.dropPlayerItem(stack);
                }
            }

            for (Object s : this.inventorySlots) {
                if (s instanceof LockedSlot) {
                    LockedSlot slot = (LockedSlot) s;
                    int index = slot.getSlotIndex();

                    ItemStack stack = serverPlayer.inventory.getStackInSlot(index);
                    stack.setItemDamage(CraftingTableOnAStickItem.METADATA_TABLE_CLOSED);

                    serverPlayer.inventory.setInventorySlotContents(index, stack);
                }
            }

            if (player instanceof EntityPlayerMP) {
                EntityPlayerMP entityPlayerMP = (EntityPlayerMP) serverPlayer;

                entityPlayerMP.sendContainerToPlayer(serverPlayer.inventoryContainer);
            }
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer var1) {
        return true;
    }
}
