package org.jonojola.armorStandGUIPlugin.Event;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.jonojola.armorStandGUIPlugin.ArmorStandGUIPlugin;
import org.jonojola.armorStandGUIPlugin.MenuManager.OpenMenu;

public class CreateArmorstandUseListener implements Listener {

    private final ArmorStandGUIPlugin plugin;
    private final OpenMenu menu;

    public CreateArmorstandUseListener(ArmorStandGUIPlugin plugin, OpenMenu menu) {
        this.plugin = plugin;
        this.menu = menu;
    }


    @EventHandler
    public void onCreateArmorstandUse(PlayerInteractEvent e) {

        Player p = e.getPlayer();
        if (p.hasPermission("ArmorStandGUIPlugin.open")){

            if (e.getAction().equals(Action.RIGHT_CLICK_AIR) || e.getAction().equals(Action.RIGHT_CLICK_BLOCK)){

                ItemStack createArmorstand = e.getItem();
                String s = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("create-armorstand-item-name"));

                if (createArmorstand == null) {
                    return;
                }

                if (!createArmorstand.hasItemMeta()) {
                    return;
                }

                if (createArmorstand.getItemMeta().getDisplayName().equals(s)){

                    e.setCancelled(true);
                    menu.OpenCreatMenu(p);

                }

            }

        }

    }

}
