package com.pfaul.craftingtableonastick;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class CraftingTableOnAStickItem extends Item {
    public static final int METADATA_TABLE_CLOSED = 0;
    public static final int METADATA_TABLE_OPEN = 1;

    public CraftingTableOnAStickItem(int id) {
        super(id);
    }

    @Override
    public String getItemDisplayName(ItemStack itemStack) {
        int metadata = this.getDamage(itemStack);

        if (metadata == METADATA_TABLE_OPEN) {
            return "Opened " + super.getItemDisplayName(itemStack);
        }

        return super.getItemDisplayName(itemStack);
    }

    @Override
    public ItemStack onItemRightClick(ItemStack itemStack, World world, EntityPlayer player) {
        setDamage(itemStack, METADATA_TABLE_OPEN);
        player.openGui(CraftingTableOnAStick.INSTANCE, CraftingTableOnAStickGuiHandler.CRAFTING_TABLE_ON_A_STICK_GUI_ID, world, 0, 0, 0);

        return itemStack;
    }
}
