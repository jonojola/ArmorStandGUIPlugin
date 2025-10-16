package org.jonojola.armorStandGUIPlugin.Commands;

import org.bukkit.ChatColor;
import org.bukkit.World;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class CleanArmorstandCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (commandSender instanceof Player p){

            int i = 0;

            for (World w : p.getServer().getWorlds()){

                for (Entity a : w.getEntities()){

                    if (a instanceof ArmorStand && !((ArmorStand) a).isVisible()){

                        a.remove();
                        i++;

                    }

                }

            }

            p.sendMessage(ChatColor.GREEN + "已清理 " + i + " 个隐形盔甲架");

        }


        return true;
    }
}
