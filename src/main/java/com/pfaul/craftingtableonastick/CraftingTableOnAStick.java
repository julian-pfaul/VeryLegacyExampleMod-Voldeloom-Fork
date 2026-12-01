package com.pfaul.craftingtableonastick;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.network.NetworkMod;
import cpw.mods.fml.common.network.NetworkRegistry;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.common.registry.LanguageRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.BlockWorkbench;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.Configuration;
import net.minecraftforge.common.ForgeInternalHandler;
import net.minecraftforge.common.network.ForgeNetworkHandler;

import static net.minecraft.block.Block.soundWoodFootstep;

@Mod(modid = CraftingTableOnAStick.MODID, useMetadata = true)
@NetworkMod
public class CraftingTableOnAStick {
    public static final String MODID = "craftingtableonastick";

    @Mod.Instance
    public static CraftingTableOnAStick INSTANCE;

    private Configuration config;

    public static final int DEFAULT_CRAFTING_TABLE_ON_A_STICK_ID = 9216;
    private static final String CRAFTING_TABLE_ON_A_STICK_ITEM_INTERNAL_NAME = "craftingtableonastick";
    private static final String CRAFTING_TABLE_ON_A_STICK_ITEM_DISPLAY_NAME = "Crafting Table on a Stick";
    private int craftingTableOnAStickID;
    private Item craftingTableOnAStickItem;

    public static final String TAB_NAME = "Crafting Table on a Stick";
    private CreativeTabs tab;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        INSTANCE.config = new Configuration(event.getSuggestedConfigurationFile());
        INSTANCE.config.load();

        INSTANCE.craftingTableOnAStickID = INSTANCE.config.get("ids", "craftingtableonastick", DEFAULT_CRAFTING_TABLE_ON_A_STICK_ID).getInt();

        INSTANCE.config.save();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        INSTANCE.tab = new CraftingTableOnAStickTab(TAB_NAME);
        LanguageRegistry.instance().addStringLocalization("itemGroup." + TAB_NAME, TAB_NAME);

        NetworkRegistry networkRegistry = NetworkRegistry.instance();
        networkRegistry.registerGuiHandler(INSTANCE, new CraftingTableOnAStickGuiHandler());

        INSTANCE.craftingTableOnAStickItem = new CraftingTableOnAStickItem(INSTANCE.craftingTableOnAStickID);
        INSTANCE.craftingTableOnAStickItem.setMaxStackSize(1);
        INSTANCE.craftingTableOnAStickItem.setFull3D();
        INSTANCE.craftingTableOnAStickItem.setUnlocalizedName(CRAFTING_TABLE_ON_A_STICK_ITEM_INTERNAL_NAME);
        INSTANCE.craftingTableOnAStickItem.setTextureName("craftingtableonastick:crafting_table");
        INSTANCE.craftingTableOnAStickItem.setCreativeTab(INSTANCE.tab);

        GameRegistry.registerItem(INSTANCE.craftingTableOnAStickItem, CRAFTING_TABLE_ON_A_STICK_ITEM_INTERNAL_NAME);
        LanguageRegistry.instance().addStringLocalization("item." + CRAFTING_TABLE_ON_A_STICK_ITEM_INTERNAL_NAME + ".name", CRAFTING_TABLE_ON_A_STICK_ITEM_DISPLAY_NAME);

        GameRegistry.addRecipe(new ItemStack(INSTANCE.craftingTableOnAStickItem, 1, 0), " C", "S ", 'C', Block.workbench, 'S', Item.stick);
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {

    }

    public Item getTabIconItem() {
        return INSTANCE.craftingTableOnAStickItem;
    }
}
