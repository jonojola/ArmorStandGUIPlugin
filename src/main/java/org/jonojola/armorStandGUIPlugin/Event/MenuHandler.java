package org.jonojola.armorStandGUIPlugin.Event;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.jonojola.armorStandGUIPlugin.ArmorStandGUIPlugin;
import org.jonojola.armorStandGUIPlugin.MenuManager.OpenMenu;

import java.util.ArrayList;

public class MenuHandler implements Listener {

    private final ArmorStandGUIPlugin plugin;
    private final OpenMenu menu;


    public MenuHandler(ArmorStandGUIPlugin plugin, OpenMenu menu) {
        this.plugin = plugin;
        this.menu = menu;
    }

    @EventHandler
    public void onMenuClick(InventoryClickEvent e) {

        Player p = (Player) e.getWhoClicked();
//        String MainTital = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("main-menu-title"));
        String CreatTital = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("create-menu-title", "&a创建盔甲架"));
        String ConfirmArmTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-arms","&b是否显示手臂?"));
        String ConfirmGlowTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-glow", "&b是否发光?"));
        String ConfirmBaseTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-base", "&b是否显示底座?"));
        String ArmorTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("armor-menu-title", "&b编辑盔甲"));
        String WeapenTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("weapen-menu-title", "&b确认主副手"));

//        if(e.getView().getTitle().equals(MainTital)){
//
//            switch (e.getCurrentItem().getType()){
//
//                case ARMOR_STAND:
//
//                    menu.OpenCreatMenu(p);
//                    break;
//
//                case BARRIER:
//                    p.closeInventory();
//                    break;
//
//            }
//
//        }
        //创建的主界面
        if (e.getView().getTitle().equals(CreatTital)){

//            if (!plugin.ArmorStandHashMap.containsKey(p)){
//
//                ArmorStand stand = (ArmorStand) p.getWorld().spawnEntity(p.getLocation(), EntityType.ARMOR_STAND);
//                stand.setVisible(false);
//                plugin.ArmorStandHashMap.put(p, stand);
//
//            }

            ArrayList<Boolean> value = new ArrayList<>();
            value.add(false);
            value.add(false);
            value.add(true);

            if (!plugin.PlayerCharacteristicValue.containsKey(p)){

                plugin.PlayerCharacteristicValue.put(p, value);

            }

            switch (e.getCurrentItem().getType()){

                case ARMOR_STAND:
                    menu.OpenConfirmMenu(p, Material.ARMOR_STAND);
                    break;

                case GLOW_BERRIES:
                    menu.OpenConfirmMenu(p, Material.GLOW_BERRIES);
                    break;

                case SMOOTH_STONE_SLAB:
                    menu.OpenConfirmMenu(p, Material.SMOOTH_STONE_SLAB);
                    break;

                case IRON_CHESTPLATE:
                    menu.OpenArmorMenu(p);
                    break;

                case GREEN_WOOL:
//                    if (plugin.ArmorStandHashMap.containsKey(p)){
//                        ArmorStand stand = plugin.ArmorStandHashMap.get(p);
//                        if (plugin.PlayerArmerList.containsKey(p)){
//
//                            ArrayList<Material> armor = plugin.PlayerArmerList.get(p);
//                            if (armor != null && armor.size() >= 7) {
//
//                                // 逐个检查并设置盔甲
//                                if (armor.get(0) != null) {
//                                    stand.getEquipment().setHelmet(new ItemStack(armor.get(0)));
//                                }
//                                if (armor.get(1) != null) {
//                                    stand.getEquipment().setChestplate(new ItemStack(armor.get(1)));
//                                }
//                                if (armor.get(2) != null) {
//                                    stand.getEquipment().setLeggings(new ItemStack(armor.get(2)));
//                                }
//                                if (armor.get(3) != null) {
//                                    stand.getEquipment().setBoots(new ItemStack(armor.get(3)));
//                                }
//                                if (armor.get(4) != null) {
//                                    stand.getEquipment().setItemInMainHand(new ItemStack(armor.get(4)));
//                                }
//                                if (armor.get(5) != null) {
//                                    stand.getEquipment().setItemInOffHand(new ItemStack(armor.get(5)));
//                                }
//
//                            }
//                        }
//
//                        stand.setVisible(true);
//                        plugin.ArmorStandHashMap.remove(p);
//                        plugin.PlayerArmerList.remove(p);
//
//                    }
                        ArmorStand stand = (ArmorStand) p.getWorld().spawnEntity(p.getLocation(), EntityType.ARMOR_STAND);
                        if (plugin.PlayerArmerList.containsKey(p)){

                            ArrayList<Material> armor = plugin.PlayerArmerList.get(p);
                            if (armor != null && armor.size() >= 7) {

                                // 逐个检查并设置盔甲
                                if (armor.get(0) != null) {
                                    stand.getEquipment().setHelmet(new ItemStack(armor.get(0)));
                                }
                                if (armor.get(1) != null) {
                                    stand.getEquipment().setChestplate(new ItemStack(armor.get(1)));
                                }
                                if (armor.get(2) != null) {
                                    stand.getEquipment().setLeggings(new ItemStack(armor.get(2)));
                                }
                                if (armor.get(3) != null) {
                                    stand.getEquipment().setBoots(new ItemStack(armor.get(3)));
                                }
                                if (armor.get(4) != null) {
                                    stand.getEquipment().setItemInMainHand(new ItemStack(armor.get(4)));
                                }
                                if (armor.get(5) != null) {
                                    stand.getEquipment().setItemInOffHand(new ItemStack(armor.get(5)));
                                }

                            }
                        }

                        stand.setArms(plugin.PlayerCharacteristicValue.get(p).get(0));
                        stand.setGlowing(plugin.PlayerCharacteristicValue.get(p).get(1));
                        stand.setBasePlate(plugin.PlayerCharacteristicValue.get(p).get(2));

//                        plugin.ArmorStandHashMap.remove(p);
                        plugin.PlayerArmerList.remove(p);
                        plugin.PlayerCharacteristicValue.remove(p);

                    p.closeInventory();
                    break;

                case RED_WOOL:
                    if (plugin.PlayerArmerList.containsKey(p)){

                        plugin.PlayerArmorMenus.remove(p);
                        plugin.PlayerArmerList.remove(p);

                    }

//                    if (plugin.ArmorStandHashMap.get(p) != null && !plugin.ArmorStandHashMap.get(p).isDead()) {
//                        plugin.ArmorStandHashMap.get(p).remove();
//                        p.sendMessage(ChatColor.RED + "已删除正在编辑的盔甲架");
//                    }

//                    plugin.ArmorStandHashMap.remove(p);
                    plugin.PlayerCharacteristicValue.remove(p);
                    p.closeInventory();
                    break;

            }
        }

        //特殊属性确认界面
        else if (e.getView().getTitle().equals(ConfirmArmTitle) || e.getView().getTitle().equals(ConfirmGlowTitle) || e.getView().getTitle().equals(ConfirmBaseTitle)) {

            e.setCancelled(true);
            if (e.getClickedInventory().contains(Material.ARMOR_STAND)){

                switch (e.getCurrentItem().getType()){

                    case GREEN_TERRACOTTA:
//                        if (plugin.ArmorStandHashMap.containsKey(p)){
//                            ArmorStand stand = plugin.ArmorStandHashMap.get(p);
//                            stand.setArms(true);
//                            menu.OpenCreatMenu(p);
//                        }
                        if (plugin.PlayerCharacteristicValue.containsKey(p)){
                            ArrayList<Boolean> value = plugin.PlayerCharacteristicValue.get(p);
                            value.set(0, true);
                            plugin.PlayerCharacteristicValue.put(p, value);
                            menu.OpenCreatMenu(p);
                        }
                        break;

                    case RED_TERRACOTTA:
//                        if (plugin.ArmorStandHashMap.containsKey(p)){
//                            ArmorStand stand = plugin.ArmorStandHashMap.get(p);
//                            stand.setArms(false);
//                            menu.OpenCreatMenu(p);
//                        }
                        if (plugin.PlayerCharacteristicValue.containsKey(p)){
                            ArrayList<Boolean> value = plugin.PlayerCharacteristicValue.get(p);
                            value.set(0, false);
                            plugin.PlayerCharacteristicValue.put(p, value);
                            menu.OpenCreatMenu(p);
                        }
                        break;

                }

            } else if (e.getClickedInventory().contains(Material.GLOW_BERRIES)) {

                switch (e.getCurrentItem().getType()) {

                    case GREEN_TERRACOTTA:
//                        if (plugin.ArmorStandHashMap.containsKey(p)) {
//
//                            ArmorStand stand = plugin.ArmorStandHashMap.get(p);
//                            stand.setGlowing(true);
//                            menu.OpenCreatMenu(p);
//
//                        }
                        if (plugin.PlayerCharacteristicValue.containsKey(p)){
                            ArrayList<Boolean> value = plugin.PlayerCharacteristicValue.get(p);
                            value.set(1, true);
                            plugin.PlayerCharacteristicValue.put(p, value);
                            menu.OpenCreatMenu(p);
                        }
                        break;

                    case RED_TERRACOTTA:
//                        if (plugin.ArmorStandHashMap.containsKey(p)) {
//
//                            ArmorStand stand = plugin.ArmorStandHashMap.get(p);
//                            stand.setGlowing(false);
//                            menu.OpenCreatMenu(p);
//
//                        }
                        if (plugin.PlayerCharacteristicValue.containsKey(p)){
                            ArrayList<Boolean> value = plugin.PlayerCharacteristicValue.get(p);
                            value.set(1, false);
                            plugin.PlayerCharacteristicValue.put(p,value);
                            menu.OpenCreatMenu(p);
                        }
                        break;
                }

            } else if (e.getClickedInventory().contains(Material.SMOOTH_STONE_SLAB)) {

                switch (e.getCurrentItem().getType()) {

                    case GREEN_TERRACOTTA:
//                        if (plugin.ArmorStandHashMap.containsKey(p)) {
//
//                            ArmorStand stand = plugin.ArmorStandHashMap.get(p);
//                            stand.setBasePlate(true);
//                            menu.OpenCreatMenu(p);
//
//                        }
                        if (plugin.PlayerCharacteristicValue.containsKey(p)){
                            ArrayList<Boolean> value = plugin.PlayerCharacteristicValue.get(p);
                            value.set(2, true);
                            plugin.PlayerCharacteristicValue.put(p,value);
                            menu.OpenCreatMenu(p);
                        }
                        break;

                    case RED_TERRACOTTA:
//                        if (plugin.ArmorStandHashMap.containsKey(p)){
//
//                            ArmorStand stand = plugin.ArmorStandHashMap.get(p);
//                            stand.setBasePlate(false);
//                            menu.OpenCreatMenu(p);
//
//                        }
                        if (plugin.PlayerCharacteristicValue.containsKey(p)){
                            ArrayList<Boolean> value = plugin.PlayerCharacteristicValue.get(p);
                            value.set(2, false);
                            plugin.PlayerCharacteristicValue.put(p,value);
                            menu.OpenCreatMenu(p);
                        }
                        break;

                }

            }

        }

        //装备编辑界面
        else if (e.getView().getTitle().equals(ArmorTitle)) {

            e.setCancelled(true);
            int clickedSlot = e.getSlot();

//            if (plugin.ArmorStandHashMap.containsKey(p)){

                ArrayList<Material> armor;
                int helmetslot = 16;
                int chestplateslot = 25;
                int leggingsslot = 34;
                int bootsslot = 43;

                if (plugin.PlayerArmerList.containsKey(p)){

                    armor = plugin.PlayerArmerList.get(p);

                }else {

                    armor = new ArrayList<>(java.util.Arrays.asList(null, null, null, null));

                }

                switch (clickedSlot){

                    //确认取消
                    case 53:
                        if (plugin.PlayerArmerList.containsKey(p)){

                            plugin.PlayerArmorMenus.remove(p);
                            plugin.PlayerArmerList.remove(p);

                        }
                        menu.OpenCreatMenu(p);
                        break;

                    case 52:
                        if (plugin.PlayerArmerList.containsKey(p)){

                            plugin.PlayerArmerList.remove(p);

                        }
                        plugin.PlayerArmerList.put(p, armor);
                        menu.OpenCreatMenu(p);
                        break;

                    //装备
                    case 0:
                        setArmor(p, Material.LEATHER_HELMET, helmetslot, 0);
//                        menu.addToArmorMeum(p, 6, Material.LEATHER_HELMET);
//                        armor.set(0, Material.LEATHER_HELMET);
//                        plugin.PlayerArmerList.put(p, armor);
                        break;
                    case 1:
                        setArmor(p, Material.LEATHER_CHESTPLATE, chestplateslot, 1);
                        break;
                    case 2:
                        setArmor(p, Material.LEATHER_LEGGINGS, leggingsslot, 2);
                        break;
                    case 3:
                        setArmor(p, Material.LEATHER_BOOTS, bootsslot, 3);
                        break;
                    case 9:
                        setArmor(p, Material.CHAINMAIL_HELMET, helmetslot, 0);
                        break;
                    case 10:
                        setArmor(p, Material.CHAINMAIL_CHESTPLATE, chestplateslot, 1);
                        break;
                    case 11:
                        setArmor(p, Material.CHAINMAIL_LEGGINGS, leggingsslot, 2);
                        break;
                    case 12:
                        setArmor(p, Material.CHAINMAIL_BOOTS, bootsslot, 3);
                        break;
                    case 18:
                        setArmor(p, Material.IRON_HELMET, helmetslot, 0);
                        break;
                    case 19:
                        setArmor(p, Material.IRON_CHESTPLATE, chestplateslot, 1);
                        break;
                    case 20:
                        setArmor(p, Material.IRON_LEGGINGS, leggingsslot, 2);
                        break;
                    case 21:
                        setArmor(p, Material.IRON_BOOTS, bootsslot, 3);
                        break;
                    case 27:
                        setArmor(p, Material.GOLDEN_HELMET, helmetslot, 0);
                        break;
                    case 28:
                        setArmor(p, Material.GOLDEN_CHESTPLATE, chestplateslot, 1);
                        break;
                    case 29:
                        setArmor(p, Material.GOLDEN_LEGGINGS, leggingsslot, 2);
                        break;
                    case 30:
                        setArmor(p, Material.GOLDEN_BOOTS, bootsslot, 3);
                        break;
                    case 36:
                        setArmor(p, Material.DIAMOND_HELMET, helmetslot, 0);
                        break;
                    case 37:
                        setArmor(p, Material.DIAMOND_CHESTPLATE, chestplateslot, 1);
                        break;
                    case 38:
                        setArmor(p, Material.DIAMOND_LEGGINGS, leggingsslot, 2);
                        break;
                    case 39:
                        setArmor(p, Material.DIAMOND_BOOTS, bootsslot, 3);
                        break;
                    case 45:
                        setArmor(p, Material.NETHERITE_HELMET, helmetslot, 0);
                        break;
                    case 46:
                        setArmor(p, Material.NETHERITE_CHESTPLATE, chestplateslot, 1);
                        break;
                    case 47:
                        setArmor(p, Material.NETHERITE_LEGGINGS, leggingsslot, 2);
                        break;
                    case 48:
                        setArmor(p, Material.NETHERITE_BOOTS, bootsslot, 3);
                        break;

                    //武器
                    case 5:
                        menu.OpenWeapenMenu(p);
                        addinweapen(p, Material.WOODEN_SWORD);
                        break;
                    case 14:
                        menu.OpenWeapenMenu(p);
                        addinweapen(p, Material.STONE_SWORD);
                        break;
                    case 23:
                        menu.OpenWeapenMenu(p);
                        addinweapen(p, Material.IRON_SWORD);
                        break;
                    case 32:
                        menu.OpenWeapenMenu(p);
                        addinweapen(p, Material.GOLDEN_SWORD);
                        break;
                    case 41:
                        menu.OpenWeapenMenu(p);
                        addinweapen(p, Material.DIAMOND_SWORD);
                        break;
                    case 50:
                        menu.OpenWeapenMenu(p);
                        addinweapen(p, Material.NETHERITE_SWORD);
                        break;

                    //其他武器
                    case 4:
                        menu.OpenWeapenMenu(p);
                        addinweapen(p, Material.BOW);
                        break;
                    case 6:
                        menu.OpenWeapenMenu(p);
                        addinweapen(p, Material.CROSSBOW);
                        break;
                    case 49:
                        menu.OpenWeapenMenu(p);
                        addinweapen(p, Material.TRIDENT);
                        break;
                    case 51:
                        menu.OpenWeapenMenu(p);
                        addinweapen(p, Material.SHIELD);
                        break;

                    //移除装备
                    case 13:
                        removeArmor(p, helmetslot, 0);
                        break;
                    case 22:
                        removeArmor(p, chestplateslot, 1);
                        break;
                    case 31:
                        removeArmor(p, leggingsslot, 2);
                        break;
                    case 40:
                        removeArmor(p, bootsslot, 3);
                        break;
                    case 17:
                        removeArmor(p, 26, 4);
                        break;
                    case 44:
                        removeArmor(p, 35, 5);
                        break;

                }

//            }

        }

        //武器确认主副手界面
        else if (e.getView().getTitle().equals(WeapenTitle)) {

            e.setCancelled(true);

            ArrayList<Material> weapenList = plugin.PlayerArmerList.get(p);

            switch (e.getCurrentItem().getType()){

                case DIAMOND_SWORD:
//                    weapenList.set(4, weapenList.get(6));
                    setArmor(p, weapenList.get(6), 26, 4);
                    menu.OpenArmorMenu(p);
                    break;

                case SHIELD:
                    setArmor(p, weapenList.get(6), 35, 5);
                    menu.OpenArmorMenu(p);
                    break;

                case BARRIER:
                    menu.OpenArmorMenu(p);
                    break;

            }

        }

    }

    //添加装备函数
    private void setArmor(Player p, Material material, int slot, int arrslot){

        ArrayList<Material> armor;

        if (plugin.PlayerArmerList.containsKey(p)) {
            armor = plugin.PlayerArmerList.get(p);
        } else {
            armor = new ArrayList<>();
            for (int i = 0; i < 7; i++) {
                armor.add(null);
            }
        }

        menu.addToArmorMeum(p, slot, material);
        armor.set(arrslot, material);
        plugin.PlayerArmerList.put(p, armor);

    }

    //删除装备函数
    private void removeArmor(Player p, int slot, int arrslot){

        ArrayList<Material> armor;

        if (plugin.PlayerArmerList.containsKey(p)) {
            armor = plugin.PlayerArmerList.get(p);
        } else {
            armor = new ArrayList<>();
            for (int i = 0; i < 7; i++) {
                armor.add(null);
            }
        }

        menu.removeFromArmorMeum(p, slot);
        armor.set(arrslot, null);
        plugin.PlayerArmerList.put(p, armor);

    }

    //把拿到的待定武器添加到装备表的第七项
    private void addinweapen(Player p, Material material){

        ArrayList<Material> armor;

        if (plugin.PlayerArmerList.containsKey(p)) {
            armor = plugin.PlayerArmerList.get(p);
        } else {
            armor = new ArrayList<>();
            for (int i = 0; i < 7; i++) {
                armor.add(null);
            }
        }

        armor.set(6, material);
        plugin.PlayerArmerList.put(p, armor);

    }

}
