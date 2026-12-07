package com.custompotions;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class PotionCommand implements CommandExecutor, TabCompleter {

    private final CustomPotionsPlugin plg;

    public PotionCommand(CustomPotionsPlugin p) {
        plg = p;
    }

    @Override
    public boolean onCommand(CommandSender snd, Command cmd, String lbl, String[] args) {
        if (!snd.hasPermission("custompotions.admin")) {
            snd.sendMessage(Component.text("You do not have permission.").color(NamedTextColor.RED));
            return true;
        }

        if (!(snd instanceof Player)) {
            snd.sendMessage(Component.text("Only players can use this command.").color(NamedTextColor.RED));
            return true;
        }

        Player p = (Player) snd;

        if (args.length == 0 || args[0].equalsIgnoreCase("gui")) {
            openPotionGui(p);
            return true;
        }

        if (args[0].equalsIgnoreCase("help")) {
            p.sendMessage(Component.text("=== CustomPotions Help ===").color(NamedTextColor.GOLD));
            p.sendMessage(Component.text("/potion - Open the custom potion GUI").color(NamedTextColor.YELLOW));
            p.sendMessage(Component.text("/potion give <potion> - Give yourself a specific potion").color(NamedTextColor.YELLOW));
            p.sendMessage(Component.text("/potion gui - Open the custom potion GUI").color(NamedTextColor.YELLOW));
            p.sendMessage(Component.text("/potion help - Show this help menu").color(NamedTextColor.YELLOW));
            return true;
        }

        if (args[0].equalsIgnoreCase("give")) {
            if (args.length < 2) {
                openPotionGui(p);
                return true;
            }

            String potKey = args[1].toLowerCase(Locale.ROOT);
            boolean valid = false;
            for (String k : PotionUtil.POTION_KEYS) {
                if (k.equals(potKey)) {
                    valid = true;
                    break;
                }
            }

            if (!valid) {
                p.sendMessage(Component.text("Unknown potion type!").color(NamedTextColor.RED));
                return true;
            }

            ItemStack pot = PotionUtil.createPotion(plg, potKey, Material.POTION);
            p.getInventory().addItem(pot);
            p.sendMessage(Component.text("Given custom potion successfully!").color(NamedTextColor.GREEN));
            return true;
        }

        openPotionGui(p);
        return true;
    }

    private void openPotionGui(Player p) {
        Inventory inv = Bukkit.createInventory(null, 27, Component.text("Custom Potions GUI").color(NamedTextColor.DARK_BLUE));

        ItemStack splashStar = new ItemStack(Material.NETHER_STAR);
        ItemMeta starMeta = splashStar.getItemMeta();
        starMeta.displayName(Component.text("Get All Splash Potions").color(NamedTextColor.GOLD).decoration(TextDecoration.ITALIC, false));
        splashStar.setItemMeta(starMeta);
        inv.setItem(0, splashStar);

        for (int i = 0; i < PotionUtil.POTION_KEYS.length; i++) {
            ItemStack pot = PotionUtil.createPotion(plg, PotionUtil.POTION_KEYS[i], Material.SPLASH_POTION);
            inv.setItem(2 + i, pot);
        }


        ItemStack drinkStar = new ItemStack(Material.NETHER_STAR);
        starMeta = drinkStar.getItemMeta();
        starMeta.displayName(Component.text("Get All Drinkable Potions").color(NamedTextColor.GOLD).decoration(TextDecoration.ITALIC, false));
        drinkStar.setItemMeta(starMeta);
        inv.setItem(9, drinkStar);

        for (int i = 0; i < PotionUtil.POTION_KEYS.length; i++) {
            ItemStack pot = PotionUtil.createPotion(plg, PotionUtil.POTION_KEYS[i], Material.POTION);
            inv.setItem(11 + i, pot);
        }


        ItemStack lingerStar = new ItemStack(Material.NETHER_STAR);
        starMeta = lingerStar.getItemMeta();
        starMeta.displayName(Component.text("Get All Lingering Potions").color(NamedTextColor.GOLD).decoration(TextDecoration.ITALIC, false));
        lingerStar.setItemMeta(starMeta);
        inv.setItem(18, lingerStar);

        for (int i = 0; i < PotionUtil.POTION_KEYS.length; i++) {
            ItemStack pot = PotionUtil.createPotion(plg, PotionUtil.POTION_KEYS[i], Material.LINGERING_POTION);
            inv.setItem(20 + i, pot);
        }

        p.openInventory(inv);
    }

    @Override
    public List<String> onTabComplete(CommandSender snd, Command cmd, String lbl, String[] args) {
        List<String> res = new ArrayList<>();
        if (args.length == 1) {
            List<String> sub = Arrays.asList("give", "gui", "help");
            for (String s : sub) {
                if (s.startsWith(args[0].toLowerCase(Locale.ROOT))) {
                    res.add(s);
                }
            }
        } else if (args.length == 2 && args[0].equalsIgnoreCase("give")) {
            for (String k : PotionUtil.POTION_KEYS) {
                if (k.startsWith(args[1].toLowerCase(Locale.ROOT))) {
                    res.add(k);
                }
            }
        }
        return res;
    }
}
