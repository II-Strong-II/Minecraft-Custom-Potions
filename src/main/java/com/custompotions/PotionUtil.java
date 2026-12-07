package com.custompotions;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.List;

public class PotionUtil {

    public static final String[] POTION_KEYS = {
        "levitation", "glowing", "haste", "mining_fatigue", "absorption", "saturation", "instant_damage"
    };

    public static ItemStack createPotion(CustomPotionsPlugin plugin, String key, Material material) {
        ItemStack pot = new ItemStack(material);
        PotionMeta meta = (PotionMeta) pot.getItemMeta();

        ConfigurationSection sec = plugin.getConfig().getConfigurationSection("potions." + key);
        String nameStr = sec != null ? sec.getString("name", "Custom Potion") : "Custom Potion";
        String colStr = sec != null ? sec.getString("color", "aqua") : "aqua";
        List<String> loreStrs = sec != null ? sec.getStringList("lore") : new ArrayList<>();

        TextColor tCol = TextColor.fromHexString(colStr);
        if (tCol == null) {
            tCol = NamedTextColor.NAMES.value(colStr.toLowerCase());
            if (tCol == null) {
                tCol = NamedTextColor.AQUA;
            }
        }

        meta.displayName(Component.text(nameStr).color(tCol).decoration(TextDecoration.ITALIC, false));

        List<Component> loreComps = new ArrayList<>();
        for (String l : loreStrs) {
            if (l.isEmpty()) {
                loreComps.add(Component.empty());
            } else {
                NamedTextColor lCol = NamedTextColor.BLUE;
                if (l.startsWith("+") || l.startsWith("-")) {
                    lCol = NamedTextColor.RED;
                } else if (l.contains("00:") || l.contains("01:")) {
                    lCol = NamedTextColor.AQUA;
                }
                loreComps.add(Component.text(l).color(lCol).decoration(TextDecoration.ITALIC, false));
            }
        }
        meta.lore(loreComps);


        meta.addItemFlags(ItemFlag.HIDE_ADDITIONAL_TOOLTIP);

        applyEffect(meta, key);

        pot.setItemMeta(meta);
        return pot;
    }

    public static void applyEffect(PotionMeta m, String k) {
        switch (k) {
            case "levitation":
                m.addCustomEffect(new PotionEffect(PotionEffectType.LEVITATION, 200, 0), true);
                break;
            case "glowing":
                m.addCustomEffect(new PotionEffect(PotionEffectType.GLOWING, 300, 0), true);
                break;
            case "haste":
                m.addCustomEffect(new PotionEffect(PotionEffectType.HASTE, 600, 1), true);
                break;
            case "mining_fatigue":
                m.addCustomEffect(new PotionEffect(PotionEffectType.MINING_FATIGUE, 300, 2), true);
                break;
            case "absorption":
                m.addCustomEffect(new PotionEffect(PotionEffectType.ABSORPTION, 1200, 1), true);
                break;
            case "saturation":
                m.addCustomEffect(new PotionEffect(PotionEffectType.SATURATION, 1, 0), true);
                break;
            case "instant_damage":
                m.addCustomEffect(new PotionEffect(PotionEffectType.INSTANT_DAMAGE, 1, 3), true);
                break;
        }
    }
}
