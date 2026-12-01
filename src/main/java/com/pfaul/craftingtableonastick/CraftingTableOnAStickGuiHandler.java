package com.pfaul.craftingtableonastick;

import cpw.mods.fml.common.network.IGuiHandler;
import net.minecraft.client.gui.Gui;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class CraftingTableOnAStickGuiHandler implements IGuiHandler {
    public static int CRAFTING_TABLE_ON_A_STICK_GUI_ID = 0;

    @Override
    public Object getServerGuiElement(int modGuiID, EntityPlayer player, World world, int var4, int var5, int var6) {
        if (modGuiID == CRAFTING_TABLE_ON_A_STICK_GUI_ID) {
            return new ContainerCraftingTableOnAStick(player.inventory, world);
        }

        return null;
    }

    @Override
    public Object getClientGuiElement(int modGuiID, EntityPlayer player, World world, int x, int y, int z) {
        if (modGuiID == CRAFTING_TABLE_ON_A_STICK_GUI_ID) {
            return new GuiCraftingTableOnAStick(player.inventory, world);
        }

        return null;
    }
}
