package org.jonojola.armorStandGUIPlugin.Event;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jonojola.armorStandGUIPlugin.ArmorStandGUIPlugin;
import org.jonojola.armorStandGUIPlugin.MenuManager.OpenMenu;

import java.util.Iterator;
import java.util.Map;

public class EnchantmentMenuHandler implements Listener {

    private final ArmorStandGUIPlugin plugin;
    private final OpenMenu menu;

    public EnchantmentMenuHandler(ArmorStandGUIPlugin plugin, OpenMenu menu) {
        this.plugin = plugin;
        this.menu = menu;
    }


    @EventHandler
    public void Onmenuclick(InventoryClickEvent e){

        Player p = (Player) e.getWhoClicked();

        final String EnchantmentTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-menu-title", "&b编辑附魔"));
        final String EnchantmentLevelTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-level-menu-title", "&b选择附魔等级"));
        final String EnchantmentRemoveTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-remove-menu-title", "&b移除附魔"));

        final String confirm = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm", "&a确定"));
        final String cencel = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("cencel", "&c取消"));
        final String remove = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("remove", "&c移除附魔"));

        final String mending = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-mending", "&6经验修补"));
        final String unbreaking = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-unbreaking", "&6耐久"));
        final String curse_of_vanishing = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-curse_of_vanishing", "&6消失诅咒"));
        final String curse_of_binding = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-curse_of_binding", "&6绑定诅咒"));

        final String sharpness = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-sharpness", "&6锋利"));
        final String looting = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-looting", "&6抢夺"));
        final String fire_aspect = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-fire_aspect", "&6火焰附加"));
        final String knockback = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-knockback", "&6击退"));
        final String smite = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-smite", "&6亡灵杀手"));
        final String bane_of_arthropods = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-bane_of_arthropods", "&6节肢杀手"));
        final String sweeping_edge = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-sweeping_edge", "&6横扫之刃"));

        final String protection = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-protection", "&6保护"));
        final String fire_protection = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-fire_protection", "&6火焰保护"));
        final String blast_protection = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-blast_protection", "&6爆炸保护"));
        final String projectile_protection = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-projectile_protection", "&6弹射物保护"));
        final String feather_falling = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-feather_falling", "&6摔落保护"));
        final String respiration = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-respiration", "&6水下呼吸"));
        final String aqua_affinity = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-aqua_affinity", "&6水下速掘"));
        final String thorns = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-thorns", "&6荆棘"));
        final String depth_strider = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-depth_strider", "&6深海探索者"));
        final String frost_walker = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-frost_walker", "&6冰霜行者"));
        final String soul_speed = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-soul_speed", "&6灵魂疾行"));
        final String swift_sneak = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-swift_sneak", "&6迅捷潜行"));

        final String power = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-power", "&6力量"));
        final String punch = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-punch", "&6冲击"));
        final String flame = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-flame", "&6火矢"));
        final String infinity = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-infinity", "&6无限"));

        final String efficiency = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-efficiency", "&6效率"));
        final String fortune = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-fortune", "&6时运"));
        final String silk_touch = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-silk_touch", "&6精准采集"));

        final String luck_of_the_sea = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-luck_of_the_sea", "&6海之眷顾"));
        final String lure = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-lure", "&6饵钓"));

        final String loyalty = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-loyalty", "&6忠诚"));
        final String riptide = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-riptide", "&6激流"));
        final String impaling = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-impaling", "&6穿刺"));
        final String channeling = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-channeling", "&6引雷"));

        final String multishot = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-multishoot", "&6多重射击"));
        final String piercing = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-piercing", "&6穿透"));
        final String quick_charge = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment-quick_charge", "&6快速装填"));


        //附魔界面
        if (e.getView().getTitle().equals(EnchantmentTitle)) {

            e.setCancelled(true);

            String displayName = e.getCurrentItem().getItemMeta().getDisplayName();

            if (displayName.equals(confirm)) {

                backToTheConfirmMenu(p);

            } else if (displayName.equals(cencel)) {
                //删除附魔
                ItemStack currentItem = plugin.PlayerHandItem.get(p);
                ItemMeta currentItemMeta = currentItem.getItemMeta();

                Iterator<Enchantment> iterator = currentItemMeta.getEnchants().keySet().iterator();
                while (iterator.hasNext()) {
                    Enchantment enchant = iterator.next();
                    currentItemMeta.removeEnchant(enchant);
                }
                currentItem.setItemMeta(currentItemMeta);

                //返回界面
                backToTheConfirmMenu(p);

            }else if(displayName.equals(remove)){
                menu.OpenEnchantmentRemoveMenu(p);
            }
              else if (displayName.equals(mending)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.MENDING);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(unbreaking)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.UNBREAKING);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(curse_of_vanishing)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.VANISHING_CURSE);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(curse_of_binding)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.BINDING_CURSE);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(sharpness)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.SHARPNESS);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(looting)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.LOOTING);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(fire_aspect)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.FIRE_ASPECT);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(knockback)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.KNOCKBACK);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(smite)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.SMITE);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(bane_of_arthropods)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.BANE_OF_ARTHROPODS);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(sweeping_edge)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.SWEEPING_EDGE);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(protection)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.PROTECTION);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(fire_protection)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.FIRE_PROTECTION);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(blast_protection)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.BLAST_PROTECTION);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(projectile_protection)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.PROJECTILE_PROTECTION);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(feather_falling)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.FEATHER_FALLING);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(respiration)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.RESPIRATION);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(aqua_affinity)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.AQUA_AFFINITY);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(thorns)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.THORNS);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(depth_strider)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.DEPTH_STRIDER);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(frost_walker)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.FROST_WALKER);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(soul_speed)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.SOUL_SPEED);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(swift_sneak)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.SWIFT_SNEAK);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(power)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.POWER);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(punch)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.PUNCH);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(flame)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.FLAME);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(infinity)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.INFINITY);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(efficiency)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.EFFICIENCY);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(fortune)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.FORTUNE);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(silk_touch)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.SILK_TOUCH);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(luck_of_the_sea)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.LUCK_OF_THE_SEA);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(lure)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.LURE);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(loyalty)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.LOYALTY);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(riptide)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.RIPTIDE);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(impaling)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.IMPALING);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(channeling)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.CHANNELING);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(multishot)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.MULTISHOT);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(piercing)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.PIERCING);
                menu.OpenEnchantLevelMenu(p);
            } else if (displayName.equals(quick_charge)) {
                plugin.PlayerHandEnchantment.put(p, Enchantment.QUICK_CHARGE);
                menu.OpenEnchantLevelMenu(p);

            }


        } else if (e.getView().getTitle().equals(EnchantmentLevelTitle)) {

            e.setCancelled(true);

            switch (e.getSlot()){

                case 17:
                    plugin.PlayerHandEnchantment.remove(p);
                    menu.OpenEnchantmentMenu(p, plugin.PlayerHandItem.get(p));

                case 0:
                    setEnchantment(p, 1);
                    break;

                case 1:
                    setEnchantment(p, 2);
                    break;

                case 2:
                    setEnchantment(p, 3);
                    break;

                case 3:
                    setEnchantment(p, 4);
                    break;

                case 4:
                    setEnchantment(p, 5);
                    break;

                case 9:
                    setEnchantment(p, 6);
                    break;

                case 10:
                    setEnchantment(p, 7);
                    break;

                case 11:
                    setEnchantment(p, 8);
                    break;

                case 12:
                    setEnchantment(p, 9);
                    break;

                case 13:
                    setEnchantment(p, 10);
                    break;

            }

        } else if (e.getView().getTitle().equals(EnchantmentRemoveTitle)) {

            e.setCancelled(true);

            String currentEnchantmentName = e.getCurrentItem().getItemMeta().getDisplayName();

            if (currentEnchantmentName.equals(mending)) {
                removeEnchantment(p, "mending", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(unbreaking)) {
                removeEnchantment(p, "unbreaking", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(curse_of_vanishing)) {
                removeEnchantment(p, "vanishing_curse", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(curse_of_binding)) {
                removeEnchantment(p, "binding_curse", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(sharpness)) {
                removeEnchantment(p, "sharpness", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(looting)) {
                removeEnchantment(p, "looting", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(fire_aspect)) {
                removeEnchantment(p, "fire_aspect", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(knockback)) {
                removeEnchantment(p, "knockback", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(smite)) {
                removeEnchantment(p, "smite", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(bane_of_arthropods)) {
                removeEnchantment(p, "bane_of_arthropods", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(sweeping_edge)) {
                removeEnchantment(p, "sweeping_edge", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(protection)) {
                removeEnchantment(p, "protection", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(fire_protection)) {
                removeEnchantment(p, "fire_protection", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(blast_protection)) {
                removeEnchantment(p, "blast_protection", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(projectile_protection)) {
                removeEnchantment(p, "projectile_protection", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(feather_falling)) {
                removeEnchantment(p, "feather_falling", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(respiration)) {
                removeEnchantment(p, "respiration", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(aqua_affinity)) {
                removeEnchantment(p, "aqua_affinity", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(thorns)) {
                removeEnchantment(p, "thorns", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(depth_strider)) {
                removeEnchantment(p, "depth_strider", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(frost_walker)) {
                removeEnchantment(p, "frost_walker", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(soul_speed)) {
                removeEnchantment(p, "soul_speed", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(swift_sneak)) {
                removeEnchantment(p, "swift_sneak", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(power)) {
                removeEnchantment(p, "power", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(punch)) {
                removeEnchantment(p, "punch", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(flame)) {
                removeEnchantment(p, "flame", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(infinity)) {
                removeEnchantment(p, "infinity", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(efficiency)) {
                removeEnchantment(p, "efficiency", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(fortune)) {
                removeEnchantment(p, "fortune", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(silk_touch)) {
                removeEnchantment(p, "silk_touch", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(luck_of_the_sea)) {
                removeEnchantment(p, "luck_of_the_sea", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(lure)) {
                removeEnchantment(p, "lure", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(loyalty)) {
                removeEnchantment(p, "loyalty", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(riptide)) {
                removeEnchantment(p, "riptide", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(impaling)) {
                removeEnchantment(p, "impaling", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(channeling)) {
                removeEnchantment(p, "channeling", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(multishot)) {
                removeEnchantment(p, "multishot", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(piercing)) {
                removeEnchantment(p, "piercing", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(quick_charge)) {
                removeEnchantment(p, "quick_charge", plugin.PlayerHandItem.get(p));
            } else if (currentEnchantmentName.equals(ChatColor.YELLOW + "返回")) {
                menu.OpenEnchantmentMenu(p, plugin.PlayerHandItem.get(p));
            }

        }

    }

    private void setEnchantment(Player p , int level){

        ItemStack currentItem = plugin.PlayerHandItem.get(p);
        ItemMeta currentItemMeta = currentItem.getItemMeta();
        currentItemMeta.addEnchant(plugin.PlayerHandEnchantment.get(p), level, true);
        currentItem.setItemMeta(currentItemMeta);
        plugin.PlayerHandItem.put(p, currentItem);
//        plugin.PlayerEnchantmentList.get(p).put(plugin.PlayerHandEnchantment.get(p), level);
        plugin.PlayerHandEnchantment.remove(p);
        menu.OpenEnchantmentMenu(p, plugin.PlayerHandItem.get(p));

    }

    private void backToTheConfirmMenu(Player p){

        boolean isweapon = false;

        for (Material weapon : MenuHandler.weapons){
            if (plugin.PlayerHandItem.get(p).getType().equals(weapon)) {
                isweapon = true;
                break;
            }
        }
        if (isweapon){
            menu.OpenWeapenMenu(p);
        }else {
            menu.OpenArmorConfirmMenu(p);
        }

    }

    private void removeEnchantment(Player p, String enchantmentName, ItemStack itemStack){

        ItemMeta meta = itemStack.getItemMeta();

        for (Map.Entry<Enchantment, Integer> entry : meta.getEnchants().entrySet()) {
            Enchantment enchant = entry.getKey();
            NamespacedKey key = enchant.getKey();

            // 使用 key.value() 获取附魔ID
            if (key.getKey().equals(enchantmentName)) {
                meta.removeEnchant(enchant);
                itemStack.setItemMeta(meta);
                menu.OpenEnchantmentMenu(p, plugin.PlayerHandItem.get(p));
                return;
            }
        }

    }

}
