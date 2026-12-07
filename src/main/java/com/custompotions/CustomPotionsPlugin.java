package com.custompotions;

import org.bukkit.plugin.java.JavaPlugin;

public final class CustomPotionsPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        PotionCommand cmd = new PotionCommand(this);
        getCommand("potion").setExecutor(cmd);
        getCommand("potion").setTabCompleter(cmd);
        getServer().getPluginManager().registerEvents(new PotionGuiListener(this), this);
    }

    @Override
    public void onDisable() {
    }
}
