package com.pfaul.craftingtableonastick;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class LockedSlot extends Slot {

    public LockedSlot(IInventory inventory, int slotIndex, int displayX, int displayY) {
        super(inventory, slotIndex, displayX, displayY);
    }

    public LockedSlot(Slot slot) {
        super(slot.inventory, slot.getSlotIndex(), slot.xDisplayPosition, slot.yDisplayPosition);
    }

    @Override
    public boolean canTakeStack(EntityPlayer player) {
        return false;
    }
}
