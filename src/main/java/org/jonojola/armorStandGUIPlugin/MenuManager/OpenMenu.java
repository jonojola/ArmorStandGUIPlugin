package org.jonojola.armorStandGUIPlugin.MenuManager;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jonojola.armorStandGUIPlugin.ArmorStandGUIPlugin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

        Inventory creat_menu = Bukkit.createInventory(p, 9, ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("create-menu-title", "&a创建盔甲架")));

        ItemStack armorstand = new ItemStack(Material.ARMOR_STAND);
        ItemStack glow = new ItemStack(Material.GLOW_BERRIES);
        ItemStack armor = new ItemStack(Material.IRON_CHESTPLATE);
        ItemStack base = new ItemStack(Material.SMOOTH_STONE_SLAB);
        ItemStack gravity = new ItemStack(Material.WIND_CHARGE);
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
        ItemMeta gravityMate = gravity.getItemMeta();
        gravityMate.setDisplayName(ChatColor.YELLOW + "重力");
        ItemMeta cencelMate = cencel.getItemMeta();
        cencelMate.setDisplayName(ChatColor.RED + "取消");
        ItemMeta completeMate = complete.getItemMeta();
        completeMate.setDisplayName(ChatColor.GREEN + "完成");

        armorstand.setItemMeta(armorstandMate);
        glow.setItemMeta(glowMate);
        armor.setItemMeta(armorMate);
        base.setItemMeta(baseMate);
        gravity.setItemMeta(gravityMate);
        cencel.setItemMeta(cencelMate);
        complete.setItemMeta(completeMate);

        creat_menu.setItem(0, armorstand);
        creat_menu.setItem(1, glow);
        creat_menu.setItem(2, armor);
        creat_menu.setItem(3, base);
        creat_menu.setItem(4, gravity);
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

            title = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-arms", "&b是否显示手臂?"));
            optionMate.setDisplayName(ChatColor.YELLOW + "是否显示手臂?");
            option.setItemMeta(optionMate);

        } else if (m == Material.GLOW_BERRIES) {

            title = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-glow", "&b是否发光?"));
            optionMate.setDisplayName(ChatColor.YELLOW + "是否发光?");
            option.setItemMeta(optionMate);

        } else if (m == Material.SMOOTH_STONE_SLAB) {

            title = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-base", "&b是否显示底座?"));
            optionMate.setDisplayName(ChatColor.YELLOW + "是否显示底座?");
            option.setItemMeta(optionMate);

        } else if (m == Material.WIND_CHARGE) {

            title = ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm-menu-title-gravity", "&b是否受重力影响?"));
            optionMate.setDisplayName(ChatColor.YELLOW + "是否受重力影响?");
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

        Inventory armor_menu = Bukkit.createInventory(p, 54, ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("armor-menu-title","&b编辑盔甲")));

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

//        plugin.PlayerArmorMenus.put(p, armor_menu);

//        p.openInventory(armor_menu);
        loadArmorPreviewItems(armor_menu, p);

        plugin.PlayerArmorMenus.put(p, armor_menu);
        p.openInventory(armor_menu);
    }

    //主副手确认界面
    public void OpenWeapenMenu(Player p){

        Inventory weapen_menu = Bukkit.createInventory(p, 9, ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("weapen-menu-title", "&b编辑武器")));

        ItemStack main_hand = new ItemStack(Material.DIAMOND_SWORD);
        ItemStack off_hand = new ItemStack(Material.SHIELD);
        ItemStack echantment = new ItemStack(Material.ENCHANTED_BOOK);
        ItemStack cencel = new ItemStack(Material.BARRIER);

        ItemMeta main_hand_meta = main_hand.getItemMeta();
        ItemMeta off_hand_meta = off_hand.getItemMeta();
        ItemMeta echantment_meta = echantment.getItemMeta();
        ItemMeta cencel_meta = cencel.getItemMeta();

        main_hand_meta.setDisplayName(ChatColor.GOLD + "主手");
        off_hand_meta.setDisplayName(ChatColor.GOLD + "副手");
        echantment_meta.setDisplayName(ChatColor.GOLD + "附魔");
        cencel_meta.setDisplayName(ChatColor.RED + "取消");

        main_hand.setItemMeta(main_hand_meta);
        off_hand.setItemMeta(off_hand_meta);
        echantment.setItemMeta(echantment_meta);
        cencel.setItemMeta(cencel_meta);

        weapen_menu.setItem(0,main_hand);
        weapen_menu.setItem(1,off_hand);
        weapen_menu.setItem(2,echantment);
        weapen_menu.setItem(8, cencel);

        p.openInventory(weapen_menu);
    }

    public void OpenArmorConfirmMenu(Player p){

        Inventory armor_confirm_menu = Bukkit.createInventory(p, 9, ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("Armor-confirm-menu-title", "&b确认盔甲")));

        ItemStack confirm = new ItemStack(Material.GREEN_WOOL);
        ItemStack cencel = new ItemStack(Material.RED_WOOL);
        ItemStack enchantment = new ItemStack(Material.ENCHANTED_BOOK);

        ItemMeta confirm_meta = confirm.getItemMeta();
        ItemMeta cencel_meta = cencel.getItemMeta();
        ItemMeta enchantment_meta = enchantment.getItemMeta();

        confirm_meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("confirm", "&a确认")));
        cencel_meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("cencel", "&c取消")));
        enchantment_meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchantment", "&6附魔")));

        confirm.setItemMeta(confirm_meta);
        cencel.setItemMeta(cencel_meta);
        enchantment.setItemMeta(enchantment_meta);

        armor_confirm_menu.setItem(0, confirm);
        armor_confirm_menu.setItem(4, enchantment);
        armor_confirm_menu.setItem(8, cencel);

        p.openInventory(armor_confirm_menu);

    }

    public void OpenEnchantmentMenu(Player p, ItemStack itemStack) {

        Inventory enchantment_menu = Bukkit.createInventory(p, 54, ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("echantment-menu-title", "&b编辑附魔")));

        //通用
        ItemStack mending = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta mending_meta = mending.getItemMeta();
        mending_meta.setDisplayName(ChatColor.GOLD + "经验修补");
        mending.setItemMeta(mending_meta);

        ItemStack unbreaking = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta unbreaking_meta = unbreaking.getItemMeta();
        unbreaking_meta.setDisplayName(ChatColor.GOLD + "耐久");
        unbreaking.setItemMeta(unbreaking_meta);

        ItemStack curseOfVanishing = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta curseOfVanishing_meta = curseOfVanishing.getItemMeta();
        curseOfVanishing_meta.setDisplayName(ChatColor.GOLD + "消失诅咒");
        curseOfVanishing.setItemMeta(curseOfVanishing_meta);

        ItemStack curseOfBinding = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta curseOfBinding_meta = curseOfBinding.getItemMeta();
        curseOfBinding_meta.setDisplayName(ChatColor.GOLD + "绑定诅咒");
        curseOfBinding.setItemMeta(curseOfBinding_meta);

        //剑
        ItemStack sharpness = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta sharpness_meta = sharpness.getItemMeta();
        sharpness_meta.setDisplayName(ChatColor.GOLD + "锋利");
        sharpness.setItemMeta(sharpness_meta);

        ItemStack looting = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta looting_meta = looting.getItemMeta();
        looting_meta.setDisplayName(ChatColor.GOLD + "抢夺");
        looting.setItemMeta(looting_meta);

        ItemStack fireAspect = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta fireAspect_meta = fireAspect.getItemMeta();
        fireAspect_meta.setDisplayName(ChatColor.GOLD + "火焰附加");
        fireAspect.setItemMeta(fireAspect_meta);

        ItemStack sweepingEdge = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta sweepingEdge_meta = sweepingEdge.getItemMeta();
        sweepingEdge_meta.setDisplayName(ChatColor.GOLD + "横扫之刃");
        sweepingEdge.setItemMeta(sweepingEdge_meta);

        ItemStack smite = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta smite_meta = smite.getItemMeta();
        smite_meta.setDisplayName(ChatColor.GOLD + "亡灵杀手");
        smite.setItemMeta(smite_meta);

        ItemStack baneOfArthropods = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta baneOfArthropods_meta = baneOfArthropods.getItemMeta();
        baneOfArthropods_meta.setDisplayName(ChatColor.GOLD + "节肢杀手");
        baneOfArthropods.setItemMeta(baneOfArthropods_meta);

        ItemStack knockback = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta knockback_meta = knockback.getItemMeta();
        knockback_meta.setDisplayName(ChatColor.GOLD + "击退");
        knockback.setItemMeta(knockback_meta);

        //工具
        ItemStack fortune = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta fortune_meta = fortune.getItemMeta();
        fortune_meta.setDisplayName(ChatColor.GOLD + "时运");
        fortune.setItemMeta(fortune_meta);

        ItemStack silkTouch = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta silkTouch_meta = silkTouch.getItemMeta();
        silkTouch_meta.setDisplayName(ChatColor.GOLD + "精准采集");
        silkTouch.setItemMeta(silkTouch_meta);

        ItemStack efficiency = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta efficiency_meta = efficiency.getItemMeta();
        efficiency_meta.setDisplayName(ChatColor.GOLD + "效率");
        efficiency.setItemMeta(efficiency_meta);

        //弓箭
        ItemStack power = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta power_meta = power.getItemMeta();
        power_meta.setDisplayName(ChatColor.GOLD + "力量");
        power.setItemMeta(power_meta);

        ItemStack punch = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta punch_meta = punch.getItemMeta();
        punch_meta.setDisplayName(ChatColor.GOLD + "冲击");
        punch.setItemMeta(power_meta);

        ItemStack flame = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta flame_meta = flame.getItemMeta();
        flame_meta.setDisplayName(ChatColor.GOLD + "火矢");
        flame.setItemMeta(flame_meta);

        ItemStack infinity = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta infinity_meta = infinity.getItemMeta();
        infinity_meta.setDisplayName(ChatColor.GOLD + "无限");
        infinity.setItemMeta(infinity_meta);

        //鱼竿
        ItemStack luckOfTheSea = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta luckOfTheSea_meta = luckOfTheSea.getItemMeta();
        luckOfTheSea_meta.setDisplayName(ChatColor.GOLD + "海之眷顾");
        luckOfTheSea.setItemMeta(luckOfTheSea_meta);

        ItemStack lure = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta lure_meta = lure.getItemMeta();
        lure_meta.setDisplayName(ChatColor.GOLD + "饵钓");
        lure.setItemMeta(lure_meta);

        //三叉戟
        ItemStack impaling = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta impaling_meta = impaling.getItemMeta();
        impaling_meta.setDisplayName(ChatColor.GOLD + "穿刺");
        impaling.setItemMeta(impaling_meta);

        ItemStack loyalty = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta loyalty_meta = loyalty.getItemMeta();
        loyalty_meta.setDisplayName(ChatColor.GOLD + "忠诚");
        loyalty.setItemMeta(loyalty_meta);

        ItemStack riptide = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta riptide_meta = riptide.getItemMeta();
        riptide_meta.setDisplayName(ChatColor.GOLD + "激流");
        riptide.setItemMeta(riptide_meta);

        ItemStack channeling = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta channeling_meta = channeling.getItemMeta();
        channeling_meta.setDisplayName(ChatColor.GOLD + "引雷");
        channeling.setItemMeta(channeling_meta);

        //装备
        ItemStack protection = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta protection_meta = protection.getItemMeta();
        protection_meta.setDisplayName(ChatColor.GOLD + "保护");
        protection.setItemMeta(protection_meta);

        ItemStack fireProtection = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta fireProtection_meta = fireProtection.getItemMeta();
        fireProtection_meta.setDisplayName(ChatColor.GOLD + "火焰保护");
        fireProtection.setItemMeta(fireProtection_meta);

        ItemStack blastProtection = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta blastProtection_meta = blastProtection.getItemMeta();
        blastProtection_meta.setDisplayName(ChatColor.GOLD + "爆炸保护");
        blastProtection.setItemMeta(blastProtection_meta);

        ItemStack projectileProtection = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta projectileProtection_meta = projectileProtection.getItemMeta();
        projectileProtection_meta.setDisplayName(ChatColor.GOLD + "弹射物保护");
        projectileProtection.setItemMeta(projectileProtection_meta);

        ItemStack featherFalling = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta featherFalling_meta = featherFalling.getItemMeta();
        featherFalling_meta.setDisplayName(ChatColor.GOLD + "摔落保护");
        featherFalling.setItemMeta(featherFalling_meta);

        ItemStack respiration = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta respiration_meta = respiration.getItemMeta();
        respiration_meta.setDisplayName(ChatColor.GOLD + "水下呼吸");
        respiration.setItemMeta(respiration_meta);

        ItemStack aquaAffinity = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta aquaAffinity_meta = aquaAffinity.getItemMeta();
        aquaAffinity_meta.setDisplayName(ChatColor.GOLD + "水下速掘");
        aquaAffinity.setItemMeta(aquaAffinity_meta);

        ItemStack depthStrider = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta depthStrider_meta = depthStrider.getItemMeta();
        depthStrider_meta.setDisplayName(ChatColor.GOLD + "深海探索者");
        depthStrider.setItemMeta(depthStrider_meta);

        ItemStack thorns = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta thorns_meta = thorns.getItemMeta();
        thorns_meta.setDisplayName(ChatColor.GOLD + "荆棘");
        thorns.setItemMeta(thorns_meta);

        ItemStack frostWalker = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta frostWalker_meta = frostWalker.getItemMeta();
        frostWalker_meta.setDisplayName(ChatColor.GOLD + "冰霜行者");
        frostWalker.setItemMeta(frostWalker_meta);

        ItemStack soulSpeed = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta soulSpeed_meta = soulSpeed.getItemMeta();
        soulSpeed_meta.setDisplayName(ChatColor.GOLD + "灵魂疾行");
        soulSpeed.setItemMeta(soulSpeed_meta);

        ItemStack swiftSneak = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta swiftSneak_meta = swiftSneak.getItemMeta();
        swiftSneak_meta.setDisplayName(ChatColor.GOLD + "迅捷潜行");
        swiftSneak.setItemMeta(swiftSneak_meta);

        ItemStack piercing = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta piercing_meta = piercing.getItemMeta();
        piercing_meta.setDisplayName(ChatColor.GOLD + "穿透");
        piercing.setItemMeta(piercing_meta);

        ItemStack multishoot = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta multishoot_meta = multishoot.getItemMeta();
        multishoot_meta.setDisplayName(ChatColor.GOLD + "多重射击");
        multishoot.setItemMeta(multishoot_meta);

        ItemStack quickCharge = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta quickCharge_meta = quickCharge.getItemMeta();
        quickCharge_meta.setDisplayName(ChatColor.GOLD + "快速装填");
        quickCharge.setItemMeta(quickCharge_meta);


            ItemStack preview = itemStack.clone();
            ItemMeta previewmeta = preview.getItemMeta();
            previewmeta.setDisplayName(ChatColor.GOLD + "预览");
            preview.setItemMeta(previewmeta);



        ItemStack confirm = new ItemStack(Material.GREEN_WOOL);
        ItemMeta confirm_meta = confirm.getItemMeta();
        confirm_meta.setDisplayName(ChatColor.GREEN + "确定");
        confirm.setItemMeta(confirm_meta);

        ItemStack cencel = new ItemStack(Material.RED_WOOL);
        ItemMeta cencel_meta = cencel.getItemMeta();
        cencel_meta.setDisplayName(ChatColor.RED + "取消");
        cencel.setItemMeta(cencel_meta);

        ItemStack remove = new ItemStack(Material.BARRIER);
        ItemMeta remove_meta = remove.getItemMeta();
        remove_meta.setDisplayName(ChatColor.RED + "移除附魔");
        remove.setItemMeta(remove_meta);

        enchantment_menu.setItem(0, mending);
        enchantment_menu.setItem(1, unbreaking);
        enchantment_menu.setItem(2, curseOfVanishing);
        enchantment_menu.setItem(3, curseOfBinding);

        enchantment_menu.setItem(9, sharpness);
        enchantment_menu.setItem(10, looting);
        enchantment_menu.setItem(11, fireAspect);
        enchantment_menu.setItem(12, sweepingEdge);
        enchantment_menu.setItem(13, smite);
        enchantment_menu.setItem(14, baneOfArthropods);
        enchantment_menu.setItem(15, knockback);

        enchantment_menu.setItem(18, protection);
        enchantment_menu.setItem(19, fireProtection);
        enchantment_menu.setItem(20, blastProtection);
        enchantment_menu.setItem(21, projectileProtection);
        enchantment_menu.setItem(22, featherFalling);
        enchantment_menu.setItem(23, respiration);
        enchantment_menu.setItem(24, aquaAffinity);
        enchantment_menu.setItem(25, thorns);
        enchantment_menu.setItem(26, depthStrider);
        enchantment_menu.setItem(27, frostWalker);
        enchantment_menu.setItem(28, soulSpeed);
        enchantment_menu.setItem(29, swiftSneak);

        enchantment_menu.setItem(31, loyalty);
        enchantment_menu.setItem(32, riptide);
        enchantment_menu.setItem(33, channeling);
        enchantment_menu.setItem(34, impaling);

        enchantment_menu.setItem(36, power);
        enchantment_menu.setItem(37, punch);
        enchantment_menu.setItem(38, flame);
        enchantment_menu.setItem(39, infinity);

        enchantment_menu.setItem(41, multishoot);
        enchantment_menu.setItem(42, quickCharge);
        enchantment_menu.setItem(43, piercing);

        enchantment_menu.setItem(45, efficiency);
        enchantment_menu.setItem(46, fortune);
        enchantment_menu.setItem(47, silkTouch);

        enchantment_menu.setItem(49, luckOfTheSea);
        enchantment_menu.setItem(50, lure);


        enchantment_menu.setItem(52, confirm);
        enchantment_menu.setItem(53, cencel);
        enchantment_menu.setItem(8, remove);

        enchantment_menu.setItem(44, preview);
//        loadEnchantmentPreviewMenu(enchantment_menu, p, 9);
        plugin.PlayerEnchantmentMenu.put(p, enchantment_menu);

        p.openInventory(enchantment_menu);

    }

    public void OpenEnchantLevelMenu(Player p) {

        Inventory enchant_level_menu = Bukkit.createInventory(p, 18, ChatColor.translateAlternateColorCodes('&', plugin.getConfig().getString("enchtment-level-menu-title", "&b选择附魔等级")));

        ItemStack level1 = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta level1_meta = level1.getItemMeta();
        level1_meta.setDisplayName(ChatColor.GREEN + "Ⅰ");
        level1.setItemMeta(level1_meta);

        ItemStack level2 = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta level2_meta = level2.getItemMeta();
        level2_meta.setDisplayName(ChatColor.GREEN + "Ⅱ");
        level2.setAmount(2);
        level2.setItemMeta(level2_meta);

        ItemStack level3 = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta level3_meta = level3.getItemMeta();
        level3_meta.setDisplayName(ChatColor.GREEN + "Ⅲ");
        level3.setAmount(3);
        level3.setItemMeta(level3_meta);

        ItemStack level4 = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta level4_meta = level4.getItemMeta();
        level4_meta.setDisplayName(ChatColor.GREEN + "Ⅳ");
        level4.setAmount(4);
        level4.setItemMeta(level4_meta);

        ItemStack level5 = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta level5_meta = level5.getItemMeta();
        level5_meta.setDisplayName(ChatColor.GREEN + "Ⅴ");
        level5.setAmount(5);
        level5.setItemMeta(level5_meta);

        ItemStack level6 = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta level6_meta = level6.getItemMeta();
        level6_meta.setDisplayName(ChatColor.GREEN + "Ⅵ");
        level6.setAmount(6);
        level6.setItemMeta(level6_meta);

        ItemStack level7 = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta level7_meta = level7.getItemMeta();
        level7_meta.setDisplayName(ChatColor.GREEN + "Ⅶ");
        level7.setAmount(7);
        level7.setItemMeta(level7_meta);

        ItemStack level8 = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta level8_meta = level8.getItemMeta();
        level8_meta.setDisplayName(ChatColor.GREEN + "Ⅷ");
        level8.setAmount(8);
        level8.setItemMeta(level8_meta);

        ItemStack level9 = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta level9_meta = level9.getItemMeta();
        level9_meta.setDisplayName(ChatColor.GREEN + "Ⅸ");
        level9.setAmount(9);
        level9.setItemMeta(level9_meta);

        ItemStack level10 = new ItemStack(Material.ENCHANTED_BOOK);
        ItemMeta level10_meta = level10.getItemMeta();
        level10_meta.setDisplayName(ChatColor.GREEN + "Ⅹ");
        level10.setAmount(10);
        level10.setItemMeta(level10_meta);

        ItemStack cencel = new ItemStack(Material.BARRIER);
        ItemMeta cencel_meta = cencel.getItemMeta();
        cencel_meta.setDisplayName("取消");
        cencel.setItemMeta(cencel_meta);

        enchant_level_menu.setItem(0, level1);
        enchant_level_menu.setItem(1, level2);
        enchant_level_menu.setItem(2, level3);
        enchant_level_menu.setItem(3, level4);
        enchant_level_menu.setItem(4, level5);
        enchant_level_menu.setItem(9, level6);
        enchant_level_menu.setItem(10, level7);
        enchant_level_menu.setItem(11, level8);
        enchant_level_menu.setItem(12, level9);
        enchant_level_menu.setItem(13, level10);

        enchant_level_menu.setItem(17, cencel);

        p.openInventory(enchant_level_menu);

    }

    public void OpenEnchantmentRemoveMenu(Player p){

        Inventory enchantment_remove_menu = Bukkit.createInventory(p, 54, ChatColor.AQUA + "移除附魔");
        ItemStack currentItem = plugin.PlayerHandItem.get(p);

        // 检查物品是否有附魔
        if (currentItem != null && currentItem.hasItemMeta()) {
            ItemMeta meta = currentItem.getItemMeta();

            if (meta.hasEnchants()) {
                int slot = 0;

                // 遍历所有附魔
                for (Map.Entry<Enchantment, Integer> entry : meta.getEnchants().entrySet()) {
                    Enchantment enchant = entry.getKey();
                    int level = entry.getValue();

                    // 创建附魔书按钮
                    ItemStack enchantBook = new ItemStack(Material.ENCHANTED_BOOK);
                    ItemMeta bookMeta = enchantBook.getItemMeta();

                    // 设置附魔书显示名称
                    String enchantName = getEnchantmentDisplayName(enchant);
                    bookMeta.setDisplayName(ChatColor.GOLD + enchantName);

                    // 设置附魔书描述
                    List<String> lore = new ArrayList<>();
                    lore.add(ChatColor.GRAY + "等级: " + level);
                    lore.add(ChatColor.RED + "点击移除该附魔");
                    bookMeta.setLore(lore);

                    enchantBook.setItemMeta(bookMeta);

                    // 将附魔书放入菜单
                    if (slot < 45) { // 前45个槽位用于显示附魔
                        enchantment_remove_menu.setItem(slot, enchantBook);
                        slot++;
                    }
                }
            } else {
                // 没有附魔的情况
                ItemStack noEnchantItem = new ItemStack(Material.BARRIER);
                ItemMeta noEnchantMeta = noEnchantItem.getItemMeta();
                noEnchantMeta.setDisplayName(ChatColor.RED + "该物品没有附魔");
                noEnchantItem.setItemMeta(noEnchantMeta);
                enchantment_remove_menu.setItem(22, noEnchantItem);
            }
        }

        // 添加返回按钮
        ItemStack backButton = new ItemStack(Material.ARROW);
        ItemMeta backMeta = backButton.getItemMeta();
        backMeta.setDisplayName(ChatColor.YELLOW + "返回");
        backButton.setItemMeta(backMeta);
        enchantment_remove_menu.setItem(49, backButton);

        p.openInventory(enchantment_remove_menu);
    }

    //盔甲菜单添加物品
    public void addToArmorMeum(Player p, int slot, ItemStack itemStack){

        Inventory armor_menu = plugin.PlayerArmorMenus.get(p);
        armor_menu.setItem(slot, itemStack);

    }

    //盔甲菜单移除物品
    public void removeFromArmorMeum(Player p, int slot){

        Inventory armor_menu = plugin.PlayerArmorMenus.get(p);
        armor_menu.setItem(slot, null);

    }

    //装备预览菜单添加物品
    private void loadArmorPreviewItems(Inventory menu, Player p) {
        if (plugin.PlayerArmerList.containsKey(p)) {
            ArrayList<ItemStack> armor = plugin.PlayerArmerList.get(p);

            // 头盔预览 - 槽位16
            if (armor.size() > 0 && armor.get(0) != null) {
                menu.setItem(16, armor.get(0));
            }

            // 胸甲预览 - 槽位25
            if (armor.size() > 1 && armor.get(1) != null) {
                menu.setItem(25, armor.get(1));
            }

            // 护腿预览 - 槽位34
            if (armor.size() > 2 && armor.get(2) != null) {
                menu.setItem(34, armor.get(2));
            }

            // 靴子预览 - 槽位43
            if (armor.size() > 3 && armor.get(3) != null) {
                menu.setItem(43, armor.get(3));
            }

            // 主手武器预览 - 槽位26
            if (armor.size() > 4 && armor.get(4) != null) {
                menu.setItem(26, armor.get(4));
            }

            // 副手武器预览 - 槽位35
            if (armor.size() > 5 && armor.get(5) != null) {
                menu.setItem(35, armor.get(5));
            }
        }
    }

    // 辅助方法：获取附魔显示名称
    public String getEnchantmentDisplayName(Enchantment enchant) {
        Map<Enchantment, String> nameMap = new HashMap<>();

        // 通用附魔
        nameMap.put(Enchantment.MENDING, "经验修补");
        nameMap.put(Enchantment.UNBREAKING, "耐久");
        nameMap.put(Enchantment.VANISHING_CURSE, "消失诅咒");
        nameMap.put(Enchantment.BINDING_CURSE, "绑定诅咒");

        // 武器附魔
        nameMap.put(Enchantment.SHARPNESS, "锋利");
        nameMap.put(Enchantment.LOOTING, "抢夺");
        nameMap.put(Enchantment.FIRE_ASPECT, "火焰附加");
        nameMap.put(Enchantment.KNOCKBACK, "击退");
        nameMap.put(Enchantment.SMITE, "亡灵杀手");
        nameMap.put(Enchantment.BANE_OF_ARTHROPODS, "节肢杀手");
        nameMap.put(Enchantment.SWEEPING_EDGE, "横扫之刃");

        // 盔甲附魔
        nameMap.put(Enchantment.PROTECTION, "保护");
        nameMap.put(Enchantment.FIRE_PROTECTION, "火焰保护");
        nameMap.put(Enchantment.BLAST_PROTECTION, "爆炸保护");
        nameMap.put(Enchantment.PROJECTILE_PROTECTION, "弹射物保护");
        nameMap.put(Enchantment.FEATHER_FALLING, "摔落保护");
        nameMap.put(Enchantment.RESPIRATION, "水下呼吸");
        nameMap.put(Enchantment.AQUA_AFFINITY, "水下速掘");
        nameMap.put(Enchantment.THORNS, "荆棘");
        nameMap.put(Enchantment.DEPTH_STRIDER, "深海探索者");
        nameMap.put(Enchantment.FROST_WALKER, "冰霜行者");
        nameMap.put(Enchantment.SOUL_SPEED, "灵魂疾行");
        nameMap.put(Enchantment.SWIFT_SNEAK, "迅捷潜行");

        // 弓附魔
        nameMap.put(Enchantment.POWER, "力量");
        nameMap.put(Enchantment.PUNCH, "冲击");
        nameMap.put(Enchantment.FLAME, "火矢");
        nameMap.put(Enchantment.INFINITY, "无限");

        // 工具附魔
        nameMap.put(Enchantment.EFFICIENCY, "效率");
        nameMap.put(Enchantment.FORTUNE, "时运");
        nameMap.put(Enchantment.SILK_TOUCH, "精准采集");

        // 钓鱼竿附魔
        nameMap.put(Enchantment.LUCK_OF_THE_SEA, "海之眷顾");
        nameMap.put(Enchantment.LURE, "饵钓");

        // 三叉戟附魔
        nameMap.put(Enchantment.LOYALTY, "忠诚");
        nameMap.put(Enchantment.RIPTIDE, "激流");
        nameMap.put(Enchantment.IMPALING, "穿刺");
        nameMap.put(Enchantment.CHANNELING, "引雷");

        // 弩附魔
        nameMap.put(Enchantment.MULTISHOT, "多重射击");
        nameMap.put(Enchantment.PIERCING, "穿透");
        nameMap.put(Enchantment.QUICK_CHARGE, "快速装填");

        return nameMap.getOrDefault(enchant, enchant.getKey().getKey());
    }

}
