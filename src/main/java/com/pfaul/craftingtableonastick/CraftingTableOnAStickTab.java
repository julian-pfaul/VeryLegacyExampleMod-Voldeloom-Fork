package com.pfaul.craftingtableonastick;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class CraftingTableOnAStickTab extends CreativeTabs {
    public CraftingTableOnAStickTab(String label) {
        super(label);
    }

    @Override
    public Item getTabIconItem() {
        return CraftingTableOnAStick.INSTANCE.getTabIconItem();
    }
}
