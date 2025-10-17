package org.jonojola.armorStandGUIPlugin.Commands;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jonojola.armorStandGUIPlugin.ArmorStandGUIPlugin;
import org.jonojola.armorStandGUIPlugin.MenuManager.OpenMenu;

public class ArmorStandMenuCommand implements CommandExecutor {

    private final ArmorStandGUIPlugin plugin;

    public ArmorStandMenuCommand(ArmorStandGUIPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (commandSender instanceof Player p){

            if (p.hasPermission("ArmorStandGUIPlugin.open")){

                OpenMenu menu = new OpenMenu(plugin);
                menu.OpenCreatMenu(p);

            }

        }

        return true;
    }
}
