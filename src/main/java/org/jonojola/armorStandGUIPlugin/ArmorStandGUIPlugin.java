package org.jonojola.armorStandGUIPlugin;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.jonojola.armorStandGUIPlugin.Commands.ArmorStandMenuCommand;
import org.jonojola.armorStandGUIPlugin.Commands.CleanArmorstandCommand;
import org.jonojola.armorStandGUIPlugin.Commands.GiveCreateArmorstand;
import org.jonojola.armorStandGUIPlugin.Event.CreateArmorstandUseListener;
import org.jonojola.armorStandGUIPlugin.Event.EnchantmentMenuHandler;
import org.jonojola.armorStandGUIPlugin.Event.MenuHandler;
import org.jonojola.armorStandGUIPlugin.MenuManager.OpenMenu;

import java.util.ArrayList;
import java.util.HashMap;

public final class ArmorStandGUIPlugin extends JavaPlugin {

//    public HashMap<Player, ArmorStand> ArmorStandHashMap = new HashMap<>();
    public HashMap<Player, Inventory> PlayerArmorMenus = new HashMap<>();
    public HashMap<Player, ArrayList<ItemStack>> PlayerArmerList = new HashMap<>();
    public HashMap<Player, ArrayList<Boolean>> PlayerCharacteristicValue = new HashMap<>();
    public HashMap<Player, ItemStack> PlayerHandItem = new HashMap<>();
    public HashMap<Player, Enchantment> PlayerHandEnchantment = new HashMap<>();
    public HashMap<Player, Inventory> PlayerEnchantmentMenu = new HashMap<>();

    @Override
    public void onEnable() {
        // Plugin startup logic

        getCommand("armorstandmenu").setExecutor(new ArmorStandMenuCommand(this));
        getCommand("cleaninvisiblearmorstand").setExecutor(new CleanArmorstandCommand());
        getCommand("givecreatearmorstanditem").setExecutor(new GiveCreateArmorstand(this));
        getServer().getPluginManager().registerEvents(new MenuHandler(this,new OpenMenu(this)), this);
        getServer().getPluginManager().registerEvents(new CreateArmorstandUseListener(this, new OpenMenu(this)), this);
        getServer().getPluginManager().registerEvents(new EnchantmentMenuHandler(this, new OpenMenu(this)), this);

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
