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
import java.util.Arrays;
import java.util.HashSet;

public class MenuHandler implements Listener {

    private final ArmorStandGUIPlugin plugin;
    private final OpenMenu menu;


    public MenuHandler(ArmorStandGUIPlugin plugin, OpenMenu menu) {
        this.plugin = plugin;
        this.menu = menu;
    }

    public static final HashSet<Material> helmets = new HashSet<>(Arrays.asList(
            Material.LEATHER_HELMET,
            Material.CHAINMAIL_HELMET,
            Material.IRON_HELMET,
            Material.GOLDEN_HELMET,
            Material.DIAMOND_HELMET,
            Material.NETHERITE_HELMET
    ));

    public static final HashSet<Material> chestplates = new HashSet<>(Arrays.asList(
            Material.LEATHER_CHESTPLATE,
            Material.CHAINMAIL_CHESTPLATE,
            Material.IRON_CHESTPLATE,
            Material.GOLDEN_CHESTPLATE,
            Material.DIAMOND_CHESTPLATE,
            Material.NETHERITE_CHESTPLATE
    ));

    public static final HashSet<Material> leggings = new HashSet<>(Arrays.asList(
            Material.LEATHER_LEGGINGS,
            Material.CHAINMAIL_LEGGINGS,
            Material.IRON_LEGGINGS,
            Material.GOLDEN_LEGGINGS,
            Material.DIAMOND_LEGGINGS,
            Material.NETHERITE_LEGGINGS
    ));

    public static final HashSet<Material> boots = new HashSet<>(Arrays.asList(
            Material.LEATHER_BOOTS,
            Material.CHAINMAIL_BOOTS,
            Material.IRON_BOOTS,
            Material.GOLDEN_BOOTS,
            Material.DIAMOND_BOOTS,
            Material.NETHERITE_BOOTS
    ));

    public static final HashSet<Material> weapons = new HashSet<>(Arrays.asList(
            // 剑
            Material.WOODEN_SWORD,
            Material.STONE_SWORD,
            Material.IRON_SWORD,
            Material.GOLDEN_SWORD,
            Material.DIAMOND_SWORD,
            Material.NETHERITE_SWORD,

            // 弓
            Material.BOW,

            // 弩
            Material.CROSSBOW,

            // 三叉戟
            Material.TRIDENT,

            // 盾牌
            Material.SHIELD
    ));

    int helmetslot = 16;
    int chestplateslot = 25;
    int leggingsslot = 34;
    int bootsslot = 43;


    @EventHandler
    public void onMenuClick(InventoryClickEvent e) {

        Player p = (Player) e.getWhoClicked();
//        String MainTital = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("main-menu-title"));
        String CreatTital = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("create-menu-title", "&a创建盔甲架"));
        String ConfirmArmTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-arms","&b是否显示手臂?"));
        String ConfirmGlowTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-glow", "&b是否发光?"));
        String ConfirmBaseTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-base", "&b是否显示底座?"));
        String ConfirmGravityTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-gravity", "&b是否受重力影响?"));
        String ArmorTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("armor-menu-title", "&b编辑盔甲"));
        String WeapenTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("weapen-menu-title", "&b编辑武器"));
        String ArmorConfirmTitle = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("armor-confirm-menu-title", "&b确认盔甲"));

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

            e.setCancelled(true);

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

                case WIND_CHARGE:
                    menu.OpenConfirmMenu(p, Material.WIND_CHARGE);
                    break;

                case IRON_CHESTPLATE:
                    menu.OpenArmorMenu(p);
                    break;

                case GREEN_WOOL:

                        ArmorStand stand = (ArmorStand) p.getWorld().spawnEntity(p.getLocation(), EntityType.ARMOR_STAND);
                        if (plugin.PlayerArmerList.containsKey(p)){

                            ArrayList<ItemStack> armor = plugin.PlayerArmerList.get(p);
                            if (armor != null && armor.size() >= 7) {

                                // 逐个检查并设置盔甲
                                if (armor.get(0) != null) {
                                    stand.getEquipment().setHelmet(armor.get(0));
                                }
                                if (armor.get(1) != null) {
                                    stand.getEquipment().setChestplate(armor.get(1));
                                }
                                if (armor.get(2) != null) {
                                    stand.getEquipment().setLeggings(armor.get(2));
                                }
                                if (armor.get(3) != null) {
                                    stand.getEquipment().setBoots(armor.get(3));
                                }
                                if (armor.get(4) != null) {
                                    stand.getEquipment().setItemInMainHand(armor.get(4));
                                }
                                if (armor.get(5) != null) {
                                    stand.getEquipment().setItemInOffHand(armor.get(5));
                                }

                            }
                        }

                        stand.setArms(plugin.PlayerCharacteristicValue.get(p).get(0));
                        stand.setGlowing(plugin.PlayerCharacteristicValue.get(p).get(1));
                        stand.setBasePlate(plugin.PlayerCharacteristicValue.get(p).get(2));
                        stand.setGravity(!plugin.PlayerCharacteristicValue.get(p).get(3));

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

                    plugin.PlayerCharacteristicValue.remove(p);
                    p.closeInventory();
                    break;

            }
        }

        //特殊属性确认界面
        else if (e.getView().getTitle().equals(ConfirmArmTitle) || e.getView().getTitle().equals(ConfirmGlowTitle) || e.getView().getTitle().equals(ConfirmBaseTitle) || e.getView().getTitle().equals(ConfirmGravityTitle)) {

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

                        if (plugin.PlayerCharacteristicValue.containsKey(p)){
                            ArrayList<Boolean> value = plugin.PlayerCharacteristicValue.get(p);
                            value.set(1, true);
                            plugin.PlayerCharacteristicValue.put(p, value);
                            menu.OpenCreatMenu(p);
                        }
                        break;

                    case RED_TERRACOTTA:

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

                        if (plugin.PlayerCharacteristicValue.containsKey(p)){
                            ArrayList<Boolean> value = plugin.PlayerCharacteristicValue.get(p);
                            value.set(2, true);
                            plugin.PlayerCharacteristicValue.put(p,value);
                            menu.OpenCreatMenu(p);
                        }
                        break;

                    case RED_TERRACOTTA:

                        if (plugin.PlayerCharacteristicValue.containsKey(p)){
                            ArrayList<Boolean> value = plugin.PlayerCharacteristicValue.get(p);
                            value.set(2, false);
                            plugin.PlayerCharacteristicValue.put(p,value);
                            menu.OpenCreatMenu(p);
                        }
                        break;

                }

            } else if (e.getClickedInventory().contains(Material.WIND_CHARGE)) {

                switch (e.getCurrentItem().getType()) {

                    case GREEN_TERRACOTTA:

                        if (plugin.PlayerCharacteristicValue.containsKey(p)){
                            ArrayList<Boolean> value = plugin.PlayerCharacteristicValue.get(p);
                            value.set(3, true);
                            plugin.PlayerCharacteristicValue.put(p,value);
                            menu.OpenCreatMenu(p);
                        }
                        break;

                    case RED_TERRACOTTA:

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

                ArrayList<ItemStack> armor;

                if (plugin.PlayerArmerList.containsKey(p)){

                    armor = plugin.PlayerArmerList.get(p);

                }else {

                    armor = new ArrayList<>(Arrays.asList(null, null, null, null, null, null, null));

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
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.LEATHER_HELMET));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 1:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.LEATHER_CHESTPLATE));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 2:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.LEATHER_LEGGINGS));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 3:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.LEATHER_BOOTS));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 9:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.CHAINMAIL_HELMET));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 10:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.CHAINMAIL_CHESTPLATE));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 11:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.CHAINMAIL_LEGGINGS));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 12:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.CHAINMAIL_BOOTS));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 18:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.IRON_HELMET));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 19:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.IRON_CHESTPLATE));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 20:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.IRON_LEGGINGS));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 21:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.IRON_BOOTS));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 27:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.GOLDEN_HELMET));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 28:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.GOLDEN_CHESTPLATE));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 29:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.GOLDEN_LEGGINGS));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 30:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.GOLDEN_BOOTS));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 36:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.DIAMOND_HELMET));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 37:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.DIAMOND_CHESTPLATE));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 38:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.DIAMOND_LEGGINGS));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 39:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.DIAMOND_BOOTS));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 45:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.NETHERITE_HELMET));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 46:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.NETHERITE_CHESTPLATE));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 47:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.NETHERITE_LEGGINGS));
                        menu.OpenArmorConfirmMenu(p);
                        break;
                    case 48:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.NETHERITE_BOOTS));
                        menu.OpenArmorConfirmMenu(p);
                        break;

                    //武器
                    case 5:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.WOODEN_SWORD));
                        menu.OpenWeapenMenu(p);
                        break;
                    case 14:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.STONE_SWORD));
                        menu.OpenWeapenMenu(p);
                        break;
                    case 23:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.IRON_SWORD));
                        menu.OpenWeapenMenu(p);
                        break;
                    case 32:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.GOLDEN_SWORD));
                        menu.OpenWeapenMenu(p);
                        break;
                    case 41:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.DIAMOND_SWORD));
                        menu.OpenWeapenMenu(p);
                        break;
                    case 50:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.NETHERITE_SWORD));
                        menu.OpenWeapenMenu(p);
                        break;

                    //其他武器
                    case 4:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.BOW));
                        menu.OpenWeapenMenu(p);
                        break;
                    case 6:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.CROSSBOW));
                        menu.OpenWeapenMenu(p);
                        break;
                    case 49:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.TRIDENT));
                        menu.OpenWeapenMenu(p);
                        break;
                    case 51:
                        plugin.PlayerHandItem.put(p, new ItemStack(Material.SHIELD));
                        menu.OpenWeapenMenu(p);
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

        //装备确认界面
        else if (e.getView().getTitle().equals(ArmorConfirmTitle)) {

            if (plugin.PlayerHandItem.containsKey(p)){

                ItemStack currentItem = plugin.PlayerHandItem.get(p);

                switch (e.getCurrentItem().getType()){

                    case GREEN_WOOL:
                        for (Material helmet : helmets){
                            if (currentItem.getType().equals(helmet)){
                                setArmor(p, currentItem, helmetslot, 0);
                            }
                        }
                        for (Material chestplate : chestplates){
                            if (currentItem.getType().equals(chestplate)){
                                setArmor(p, currentItem, chestplateslot, 1);
                            }
                        }
                        for (Material legging : leggings){
                            if (currentItem.getType().equals(legging)){
                                setArmor(p, currentItem, leggingsslot, 2);
                            }
                        }
                        for (Material boot : boots){
                            if (currentItem.getType().equals(boot)){
                                setArmor(p, currentItem, bootsslot, 3);
                            }
                        }
                        plugin.PlayerHandItem.remove(p);
                        menu.OpenArmorMenu(p);
                        break;

                    case RED_WOOL:
                        plugin.PlayerHandItem.remove(p);
                        menu.OpenArmorMenu(p);
                        break;

                    case ENCHANTED_BOOK:
                        menu.OpenEnchantmentMenu(p, plugin.PlayerHandItem.get(p));
                        break;

                }

            }

        }

        //武器编辑界面
        else if (e.getView().getTitle().equals(WeapenTitle)) {

            e.setCancelled(true);

            ItemStack currentItem = plugin.PlayerHandItem.get(p);

            ArrayList<ItemStack> weapenList = plugin.PlayerArmerList.get(p);

            switch (e.getCurrentItem().getType()){

                case DIAMOND_SWORD:
//                    weapenList.set(4, weapenList.get(6));
                    setArmor(p, plugin.PlayerHandItem.get(p), 26, 4);
                    plugin.PlayerHandItem.remove(p);
                    menu.OpenArmorMenu(p);
                    break;

                case SHIELD:
                    setArmor(p, plugin.PlayerHandItem.get(p), 35, 5);;
                    plugin.PlayerHandItem.remove(p);
                    menu.OpenArmorMenu(p);
                    break;

                case ENCHANTED_BOOK:
                    menu.OpenEnchantmentMenu(p, plugin.PlayerHandItem.get(p));
                    break;

                case BARRIER:
                    plugin.PlayerHandItem.remove(p);
                    menu.OpenArmorMenu(p);
                    break;

            }

        }

    }



    //添加装备函数
    private void setArmor(Player p, ItemStack itemStack, int slot, int arrslot){

        ArrayList<ItemStack> armor;

        if (plugin.PlayerArmerList.containsKey(p)) {
            armor = plugin.PlayerArmerList.get(p);
        } else {
            armor = new ArrayList<>();
            for (int i = 0; i < 7; i++) {
                armor.add(null);
            }
        }

        menu.addToArmorMeum(p, slot, itemStack);
        armor.set(arrslot, itemStack);
        plugin.PlayerArmerList.put(p, armor);

    }

    //删除装备函数
    private void removeArmor(Player p, int slot, int arrslot){

        ArrayList<ItemStack> armor;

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

}
