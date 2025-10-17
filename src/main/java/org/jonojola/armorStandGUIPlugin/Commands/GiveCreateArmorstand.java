package org.jonojola.armorStandGUIPlugin.Commands;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jonojola.armorStandGUIPlugin.ArmorStandGUIPlugin;

import java.util.List;

public class GiveCreateArmorstand implements CommandExecutor {

    private final ArmorStandGUIPlugin plugin;

    public GiveCreateArmorstand(ArmorStandGUIPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (commandSender instanceof Player p){

            if (p.hasPermission("ArmorStandGUIPlugin.give")){

                if (p.getInventory().firstEmpty() == -1) {
                    p.sendMessage(ChatColor.RED + "背包已满，无法给予物品");
                    return true;
                }

                ItemStack createarmorstand = new ItemStack(Material.ARMOR_STAND);
                ItemMeta createarmorstandItemMeta = createarmorstand.getItemMeta();
                createarmorstandItemMeta.setDisplayName(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("create-armorstand-item-name")));
                createarmorstandItemMeta.setLore(List.of("右键开启自定义盔甲架界面"));
                createarmorstand.setItemMeta(createarmorstandItemMeta);

                p.getInventory().addItem(createarmorstand);

            }

        }

        return true;
    }
}
