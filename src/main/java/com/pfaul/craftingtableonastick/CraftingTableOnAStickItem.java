package com.pfaul.craftingtableonastick;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class CraftingTableOnAStickItem extends Item {
    public static final int METADATA_TABLE_CLOSED = 0;
    public static final int METADATA_TABLE_ATTEMPT_OPEN = 1;
    public static final int METADATA_TABLE_OPENED = 2;

    public CraftingTableOnAStickItem(int par1) {
        super(par1);

        this.setMaxDamage(2);
    }

    @Override
    public String getItemDisplayName(ItemStack itemStack) {
        int metadata = this.getDamage(itemStack);

        switch (metadata) {
            case METADATA_TABLE_ATTEMPT_OPEN:
                return "Opening " + super.getItemDisplayName(itemStack);
            case METADATA_TABLE_OPENED:
                return "Opened " + super.getItemDisplayName(itemStack);
            default:
                return super.getItemDisplayName(itemStack);
        }
    }

    @Override
    public ItemStack onItemRightClick(ItemStack itemStack, World world, EntityPlayer player) {
        setDamage(itemStack, METADATA_TABLE_ATTEMPT_OPEN);
        player.openGui(CraftingTableOnAStick.INSTANCE, CraftingTableOnAStickGuiHandler.CRAFTING_TABLE_ON_A_STICK_GUI_ID, world, 0, 0, 0);

        return itemStack;
    }
}
