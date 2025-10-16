package org.jonojola.armorStandGUIPlugin.MenuManager;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jonojola.armorStandGUIPlugin.ArmorStandGUIPlugin;

import java.util.ArrayList;

public class OpenMenu{

    private final ArmorStandGUIPlugin plugin;

    public OpenMenu(ArmorStandGUIPlugin plugin) {
        this.plugin = plugin;
    }

//    public void OpenMainMenu(Player p){
//
//        Inventory main_menu = Bukkit.createInventory(p, 9, ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("main-menu-title")));
//
//        ItemStack creat = new ItemStack(Material.ARMOR_STAND);
//        ItemMeta creatMate = creat.getItemMeta();
//        creatMate.setDisplayName(ChatColor.GREEN + "创建");
//        creatMate.setLore(List.of(ChatColor.GRAY + "创建一个盔甲架"));
//        creat.setItemMeta(creatMate);
//
//        ItemStack close = new ItemStack(Material.BARRIER);
//        ItemMeta closeMate = close.getItemMeta();
//        closeMate.setDisplayName(ChatColor.RED + "关闭");
//        creatMate.setLore(List.of(ChatColor.GRAY + "关闭界面"));
//        close.setItemMeta(closeMate);
//
//        main_menu.setItem(2, creat);
//        main_menu.setItem(6, close);
//
//        p.openInventory(main_menu);
//
//
//    }

    //创建主界面
    public void OpenCreatMenu(Player p){

        Inventory creat_menu = Bukkit.createInventory(p, 9, ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("create-menu-title")));

        ItemStack armorstand = new ItemStack(Material.ARMOR_STAND);
        ItemStack glow = new ItemStack(Material.GLOW_BERRIES);
        ItemStack armor = new ItemStack(Material.IRON_CHESTPLATE);
        ItemStack base = new ItemStack(Material.SMOOTH_STONE_SLAB);
        ItemStack cencel = new ItemStack(Material.RED_WOOL);
        ItemStack complete = new ItemStack(Material.GREEN_WOOL);

        ItemMeta armorstandMate = armorstand.getItemMeta();
        armorstandMate.setDisplayName(ChatColor.YELLOW + "添加手臂");
        ItemMeta glowMate = glow.getItemMeta();
        glowMate.setDisplayName(ChatColor.YELLOW + "发光");
        ItemMeta armorMate = armor.getItemMeta();
        armorMate.setDisplayName(ChatColor.YELLOW + "编辑装备");
        ItemMeta baseMate = base.getItemMeta();
        baseMate.setDisplayName(ChatColor.YELLOW + "底座");
        ItemMeta cencelMate = cencel.getItemMeta();
        cencelMate.setDisplayName(ChatColor.RED + "取消");
        ItemMeta completeMate = complete.getItemMeta();
        completeMate.setDisplayName(ChatColor.GREEN + "完成");

        armorstand.setItemMeta(armorstandMate);
        glow.setItemMeta(glowMate);
        armor.setItemMeta(armorMate);
        base.setItemMeta(baseMate);
        cencel.setItemMeta(cencelMate);
        complete.setItemMeta(completeMate);

        creat_menu.setItem(0, armorstand);
        creat_menu.setItem(1, glow);
        creat_menu.setItem(2, armor);
        creat_menu.setItem(3, base);
        creat_menu.setItem(7, complete);
        creat_menu.setItem(8, cencel);

        p.openInventory(creat_menu);

    }

    // 特殊属性确认菜单
    public void OpenConfirmMenu(Player p, Material m){

        String title = null;
        ItemStack option = new ItemStack(m);
        ItemMeta optionMate = option.getItemMeta();

        if (m == Material.ARMOR_STAND){

            title = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-arms"));
            optionMate.setDisplayName(ChatColor.YELLOW + "是否显示手臂?");
            option.setItemMeta(optionMate);

        } else if (m == Material.GLOW_BERRIES) {

            title = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-glow"));
            optionMate.setDisplayName(ChatColor.YELLOW + "是否发光?");
            option.setItemMeta(optionMate);

        } else if (m == Material.SMOOTH_STONE_SLAB) {

            title = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-base"));
            optionMate.setDisplayName(ChatColor.YELLOW + "是否显示底座?");
            option.setItemMeta(optionMate);

        }

        ItemStack confirm = new ItemStack(Material.GREEN_TERRACOTTA);
        ItemMeta confirmMate = confirm.getItemMeta();
        confirmMate.setDisplayName(ChatColor.GREEN + "是");
        confirm.setItemMeta(confirmMate);
        ItemStack cencel = new ItemStack(Material.RED_TERRACOTTA);
        ItemMeta cencelMate = cencel.getItemMeta();
        cencelMate.setDisplayName(ChatColor.RED + "否");
        cencel.setItemMeta(cencelMate);

        Inventory config_menu = Bukkit.createInventory(null, 9, title);
        config_menu.setItem(2,confirm);
        config_menu.setItem(4,option);
        config_menu.setItem(6,cencel);

        p.openInventory(config_menu);

    }

    //装备确认
    public void OpenArmorMenu(Player p){

        Inventory armor_menu = Bukkit.createInventory(p, 54, ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("armor-menu-title")));

        ItemStack confirm = new ItemStack(Material.GREEN_TERRACOTTA);
        ItemMeta confirmMate = confirm.getItemMeta();
        confirmMate.setDisplayName(ChatColor.GREEN + "确认");
        confirm.setItemMeta(confirmMate);

        ItemStack cencel = new ItemStack(Material.RED_TERRACOTTA);
        ItemMeta cencelMate = cencel.getItemMeta();
        cencelMate.setDisplayName(ChatColor.RED + "取消");
        cencel.setItemMeta(cencelMate);

        ItemStack leather_helmet = new ItemStack(Material.LEATHER_HELMET);
        ItemStack leather_chestplate = new ItemStack(Material.LEATHER_CHESTPLATE);
        ItemStack leather_leggings = new ItemStack(Material.LEATHER_LEGGINGS);
        ItemStack leather_boots = new ItemStack(Material.LEATHER_BOOTS);

        ItemStack chainmail_helmet = new ItemStack(Material.CHAINMAIL_HELMET);
        ItemStack chainmail_chestplate = new ItemStack(Material.CHAINMAIL_CHESTPLATE);
        ItemStack chainmail_leggings = new ItemStack(Material.CHAINMAIL_LEGGINGS);
        ItemStack chainmail_boots = new ItemStack(Material.CHAINMAIL_BOOTS);

        ItemStack iron_helmet = new ItemStack(Material.IRON_HELMET);
        ItemStack iron_chestplate = new ItemStack(Material.IRON_CHESTPLATE);
        ItemStack iron_leggings = new ItemStack(Material.IRON_LEGGINGS);
        ItemStack iron_boots = new ItemStack(Material.IRON_BOOTS);

        ItemStack gold_helmet = new ItemStack(Material.GOLDEN_HELMET);
        ItemStack gold_chestplate = new ItemStack(Material.GOLDEN_CHESTPLATE);
        ItemStack gold_leggings = new ItemStack(Material.GOLDEN_LEGGINGS);
        ItemStack gold_boots = new ItemStack(Material.GOLDEN_BOOTS);

        ItemStack diamond_helmet = new ItemStack(Material.DIAMOND_HELMET);
        ItemStack diamond_chestplate = new ItemStack(Material.DIAMOND_CHESTPLATE);
        ItemStack diamond_leggings = new ItemStack(Material.DIAMOND_LEGGINGS);
        ItemStack diamond_boots = new ItemStack(Material.DIAMOND_BOOTS);

        ItemStack netherite_helmet = new ItemStack(Material.NETHERITE_HELMET);
        ItemStack netherite_chestplate = new ItemStack(Material.NETHERITE_CHESTPLATE);
        ItemStack netherite_leggings = new ItemStack(Material.NETHERITE_LEGGINGS);
        ItemStack netherite_boots = new ItemStack(Material.NETHERITE_BOOTS);

        //移除装备按键
        ItemStack cencel_helmet = new ItemStack(Material.RED_WOOL);
        ItemStack cencel_chestplate = new ItemStack(Material.RED_WOOL);
        ItemStack cencel_leggings = new ItemStack(Material.RED_WOOL);
        ItemStack cencel_boots = new ItemStack(Material.RED_WOOL);
        ItemStack cencel_main_hand = new ItemStack(Material.RED_WOOL);
        ItemStack cencel_off_hand = new ItemStack(Material.RED_WOOL);

        ItemMeta cencel_helmet_meta = cencel_helmet.getItemMeta();
        cencel_helmet_meta.setDisplayName(ChatColor.RED + "卸下头盔");
        cencel_helmet.setItemMeta(cencel_helmet_meta);

        ItemMeta cencel_chestplate_meta = cencel_chestplate.getItemMeta();
        cencel_chestplate_meta.setDisplayName(ChatColor.RED + "卸下胸甲");
        cencel_chestplate.setItemMeta(cencel_chestplate_meta);

        ItemMeta cencel_leggings_meta = cencel_leggings.getItemMeta();
        cencel_leggings_meta.setDisplayName(ChatColor.RED + "卸下护腿");
        cencel_leggings.setItemMeta(cencel_leggings_meta);

        ItemMeta cencel_boots_meta = cencel_boots.getItemMeta();
        cencel_boots_meta.setDisplayName(ChatColor.RED + "卸下靴子");
        cencel_boots.setItemMeta(cencel_boots_meta);

        ItemMeta cencel_main_hand_meta = cencel_main_hand.getItemMeta();
        cencel_main_hand_meta.setDisplayName(ChatColor.RED + "卸下主手");
        cencel_main_hand.setItemMeta(cencel_main_hand_meta);

        ItemMeta cencel_off_hand_meta = cencel_off_hand.getItemMeta();
        cencel_off_hand_meta.setDisplayName(ChatColor.RED + "卸下副手");
        cencel_off_hand.setItemMeta(cencel_off_hand_meta);

        //武器
        ItemStack wooden_sword = new ItemStack(Material.WOODEN_SWORD);
        ItemStack stone_sword = new ItemStack(Material.STONE_SWORD);
        ItemStack iron_sword = new ItemStack(Material.IRON_SWORD);
        ItemStack gold_sword = new ItemStack(Material.GOLDEN_SWORD);
        ItemStack diamond_sword = new ItemStack(Material.DIAMOND_SWORD);
        ItemStack netherite_sword = new ItemStack(Material.NETHERITE_SWORD);
        ItemStack bow = new ItemStack(Material.BOW);
        ItemStack trident = new ItemStack(Material.TRIDENT);
        ItemStack shield = new ItemStack(Material.SHIELD);
        ItemStack crossbow = new ItemStack(Material.CROSSBOW);

        ItemStack barrierleft = new ItemStack(Material.GREEN_STAINED_GLASS_PANE);
        ItemMeta barrierleft_meta = barrierleft.getItemMeta();
        barrierleft_meta.setDisplayName(ChatColor.YELLOW + "预览→");
        barrierleft.setItemMeta(barrierleft_meta);

        ItemStack barriertop = new ItemStack(Material.GREEN_STAINED_GLASS_PANE);
        ItemMeta barriertop_meta = barriertop.getItemMeta();
        barriertop_meta.setDisplayName(ChatColor.YELLOW + "预览↓");
        barriertop.setItemMeta(barriertop_meta);


        armor_menu.setItem(0, leather_helmet);
        armor_menu.setItem(1, leather_chestplate);
        armor_menu.setItem(2, leather_leggings);
        armor_menu.setItem(3, leather_boots);

        armor_menu.setItem(9, chainmail_helmet);
        armor_menu.setItem(10, chainmail_chestplate);
        armor_menu.setItem(11, chainmail_leggings);
        armor_menu.setItem(12, chainmail_boots);

        armor_menu.setItem(18, iron_helmet);
        armor_menu.setItem(19, iron_chestplate);
        armor_menu.setItem(20, iron_leggings);
        armor_menu.setItem(21, iron_boots);

        armor_menu.setItem(27, gold_helmet);
        armor_menu.setItem(28, gold_chestplate);
        armor_menu.setItem(29, gold_leggings);
        armor_menu.setItem(30, gold_boots);

        armor_menu.setItem(36, diamond_helmet);
        armor_menu.setItem(37, diamond_chestplate);
        armor_menu.setItem(38, diamond_leggings);
        armor_menu.setItem(39, diamond_boots);

        armor_menu.setItem(45, netherite_helmet);
        armor_menu.setItem(46, netherite_chestplate);
        armor_menu.setItem(47, netherite_leggings);
        armor_menu.setItem(48, netherite_boots);

        //武器
        armor_menu.setItem(5,wooden_sword);
        armor_menu.setItem(14,stone_sword);
        armor_menu.setItem(23,iron_sword);
        armor_menu.setItem(32,gold_sword);
        armor_menu.setItem(41,diamond_sword);
        armor_menu.setItem(50,netherite_sword);
        armor_menu.setItem(4, bow);
        armor_menu.setItem(6, crossbow);
        armor_menu.setItem(49, trident);
        armor_menu.setItem(51, shield);

        //移除装备
        armor_menu.setItem(13, cencel_helmet);
        armor_menu.setItem(22, cencel_chestplate);
        armor_menu.setItem(31, cencel_leggings);
        armor_menu.setItem(40, cencel_boots);
        armor_menu.setItem(17, cencel_main_hand);
        armor_menu.setItem(44, cencel_off_hand);

        //预览框
        armor_menu.setItem(15, barrierleft);
        armor_menu.setItem(24, barrierleft);
        armor_menu.setItem(33, barrierleft);
        armor_menu.setItem(42, barrierleft);
        armor_menu.setItem(7,barriertop);
        armor_menu.setItem(8,barriertop);

        armor_menu.setItem(52, confirm);
        armor_menu.setItem(53, cencel);

        plugin.PlayerArmorMenus.put(p, armor_menu);

        p.openInventory(armor_menu);loadPreviewItems(armor_menu, p);

        plugin.PlayerArmorMenus.put(p, armor_menu);
        p.openInventory(armor_menu);
    }

    //主副手确认界面
    public void OpenWeapenMenu(Player p){

        Inventory weapen_menu = Bukkit.createInventory(p, 9, ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("weapen-menu-title")));

        ItemStack main_hand = new ItemStack(Material.DIAMOND_SWORD);
        ItemStack off_hand = new ItemStack(Material.SHIELD);
        ItemStack cencel = new ItemStack(Material.BARRIER);

        ItemMeta main_hand_meta = main_hand.getItemMeta();
        ItemMeta off_hand_meta = off_hand.getItemMeta();
        ItemMeta cencel_meta = cencel.getItemMeta();
        main_hand_meta.setDisplayName(ChatColor.GOLD + "主手");
        off_hand_meta.setDisplayName(ChatColor.GOLD + "副手");
        cencel_meta.setDisplayName(ChatColor.RED + "取消");
        main_hand.setItemMeta(main_hand_meta);
        off_hand.setItemMeta(off_hand_meta);
        cencel.setItemMeta(cencel_meta);

        weapen_menu.setItem(2,main_hand);
        weapen_menu.setItem(6,off_hand);
        weapen_menu.setItem(8, cencel);

        p.openInventory(weapen_menu);
    }

    //盔甲菜单添加物品
    public void addToArmorMeum(Player p, int slot, Material material){

        ItemStack itemStack = new ItemStack(material);
        Inventory armor_menu = plugin.PlayerArmorMenus.get(p);
        armor_menu.setItem(slot, itemStack);

    }

    //盔甲菜单移除物品
    public void removeFromArmorMeum(Player p, int slot){

        Inventory armor_menu = plugin.PlayerArmorMenus.get(p);
        armor_menu.setItem(slot, null);

    }

    //装备预览菜单添加物品
    private void loadPreviewItems(Inventory menu, Player p) {
        if (plugin.PlayerArmerList.containsKey(p)) {
            ArrayList<Material> armor = plugin.PlayerArmerList.get(p);

            // 头盔预览 - 槽位16
            if (armor.size() > 0 && armor.get(0) != null) {
                menu.setItem(16, new ItemStack(armor.get(0)));
            }

            // 胸甲预览 - 槽位25
            if (armor.size() > 1 && armor.get(1) != null) {
                menu.setItem(25, new ItemStack(armor.get(1)));
            }

            // 护腿预览 - 槽位34
            if (armor.size() > 2 && armor.get(2) != null) {
                menu.setItem(34, new ItemStack(armor.get(2)));
            }

            // 靴子预览 - 槽位43
            if (armor.size() > 3 && armor.get(3) != null) {
                menu.setItem(43, new ItemStack(armor.get(3)));
            }

            // 主手武器预览 - 槽位26
            if (armor.size() > 4 && armor.get(4) != null) {
                menu.setItem(26, new ItemStack(armor.get(4)));
            }

            // 副手武器预览 - 槽位35
            if (armor.size() > 5 && armor.get(5) != null) {
                menu.setItem(35, new ItemStack(armor.get(5)));
            }
        }
    }

}
