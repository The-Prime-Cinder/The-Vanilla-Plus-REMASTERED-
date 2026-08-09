package com.example.vplus;

import com.example.vplus.commands.VGiveCommand;
import com.example.vplus.listeners.CombatListener;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;

public final class VPlusPlugin extends JavaPlugin {

    private NamespacedKey vampiricKey;
    private NamespacedKey voltaicKey;

    @Override
    public void onEnable() {
        // Keys used to tag items with our custom enchants via PersistentDataContainer.
        // This is the standard way to attach "custom enchant" data on Paper/Spigot,
        // since registering brand-new vanilla Enchantment objects at runtime isn't supported.
        vampiricKey = new NamespacedKey(this, "vampiric_level");
        voltaicKey = new NamespacedKey(this, "voltaic_level");

        getServer().getPluginManager().registerEvents(new CombatListener(this), this);

        VGiveCommand giveCommand = new VGiveCommand(this);
        getCommand("vgive").setExecutor(giveCommand);
        getCommand("vgive").setTabCompleter(giveCommand);

        getLogger().info("VPlus enabled - custom weapons & enchants loaded.");
    }

    public NamespacedKey getVampiricKey() {
        return vampiricKey;
    }

    public NamespacedKey getVoltaicKey() {
        return voltaicKey;
    }
}
