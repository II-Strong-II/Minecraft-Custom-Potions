package com.custompotions;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class PotionGuiListener implements Listener {

    private final CustomPotionsPlugin plugin;

    public PotionGuiListener(CustomPotionsPlugin plg) {
        plugin = plg;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent e) {
        if (e.getView().title().equals(Component.text("Custom Potions GUI").color(net.kyori.adventure.text.format.NamedTextColor.DARK_BLUE))) {
            e.setCancelled(true);

            if (!(e.getWhoClicked() instanceof Player)) return;
            Player p = (Player) e.getWhoClicked();
            ItemStack clicked = e.getCurrentItem();

            if (clicked == null || clicked.getType() == Material.AIR) return;

            int slot = e.getRawSlot();


            if (slot == 0) {

                for (String k : PotionUtil.POTION_KEYS) {
                    ItemStack pot = PotionUtil.createPotion(plugin, k, Material.SPLASH_POTION);
                    giveOrDrop(p, pot);
                }
                p.sendMessage(Component.text("Given all Splash Potions!").color(net.kyori.adventure.text.format.NamedTextColor.GREEN));
                return;
            } else if (slot == 9) {

                for (String k : PotionUtil.POTION_KEYS) {
                    ItemStack pot = PotionUtil.createPotion(plugin, k, Material.POTION);
                    giveOrDrop(p, pot);
                }
                p.sendMessage(Component.text("Given all Drinkable Potions!").color(net.kyori.adventure.text.format.NamedTextColor.GREEN));
                return;
            } else if (slot == 18) {

                for (String k : PotionUtil.POTION_KEYS) {
                    ItemStack pot = PotionUtil.createPotion(plugin, k, Material.LINGERING_POTION);
                    giveOrDrop(p, pot);
                }
                p.sendMessage(Component.text("Given all Lingering Potions!").color(net.kyori.adventure.text.format.NamedTextColor.GREEN));
                return;
            }


            if (slot >= 2 && slot <= 8) {
                int idx = slot - 2;
                if (idx < PotionUtil.POTION_KEYS.length) {
                    ItemStack pot = PotionUtil.createPotion(plugin, PotionUtil.POTION_KEYS[idx], Material.SPLASH_POTION);
                    giveOrDrop(p, pot);
                    p.sendMessage(Component.text("Given custom splash potion!").color(net.kyori.adventure.text.format.NamedTextColor.GREEN));
                }
            }

            else if (slot >= 11 && slot <= 17) {
                int idx = slot - 11;
                if (idx < PotionUtil.POTION_KEYS.length) {
                    ItemStack pot = PotionUtil.createPotion(plugin, PotionUtil.POTION_KEYS[idx], Material.POTION);
                    giveOrDrop(p, pot);
                    p.sendMessage(Component.text("Given custom drinkable potion!").color(net.kyori.adventure.text.format.NamedTextColor.GREEN));
                }
            }

            else if (slot >= 20 && slot <= 26) {
                int idx = slot - 20;
                if (idx < PotionUtil.POTION_KEYS.length) {
                    ItemStack pot = PotionUtil.createPotion(plugin, PotionUtil.POTION_KEYS[idx], Material.LINGERING_POTION);
                    giveOrDrop(p, pot);
                    p.sendMessage(Component.text("Given custom lingering potion!").color(net.kyori.adventure.text.format.NamedTextColor.GREEN));
                }
            }
        }
    }

    private void giveOrDrop(Player p, ItemStack item) {
        if (p.getInventory().firstEmpty() != -1) {
            p.getInventory().addItem(item);
        } else {
            p.getWorld().dropItem(p.getLocation(), item);
        }
    }
}
