package com.example.vplus.items;

import com.example.vplus.VPlusPlugin;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

/**
 * Builds the custom "vanilla+" weapons. Each one is a normal ItemStack with:
 *  - a custom display name / lore so players can see what it does
 *  - a PersistentDataContainer tag marking which custom enchant(s) it carries and at what level
 *
 * CombatListener reads those tags at hit-time to apply the actual effect.
 */
public final class WeaponFactory {

    private WeaponFactory() {
    }

    /**
     * Reaper's Edge - a netherite sword with the custom "Vampiric" enchant:
     * heals the attacker for a % of damage dealt on hit.
     */
    public static ItemStack reapersEdge(VPlusPlugin plugin, int vampiricLevel) {
        ItemStack sword = new ItemStack(Material.NETHERITE_SWORD);
        ItemMeta meta = sword.getItemMeta();

        meta.displayName(Component.text("Reaper's Edge", NamedTextColor.DARK_RED)
                .decoration(TextDecoration.ITALIC, false));
        meta.lore(List.of(
                Component.text("A blade that drinks deep.", NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, true),
                Component.empty(),
                Component.text("Vampiric " + toRoman(vampiricLevel), NamedTextColor.LIGHT_PURPLE)
                        .decoration(TextDecoration.ITALIC, false)
        ));
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        meta.setUnbreakable(true);

        meta.getPersistentDataContainer().set(plugin.getVampiricKey(), PersistentDataType.INTEGER, vampiricLevel);

        sword.setItemMeta(meta);
        return sword;
    }

    /**
     * Stormcaller - a trident with the custom "Voltaic" enchant:
     * chance on hit to strike the target with a (harmless-to-terrain) lightning effect.
     */
    public static ItemStack stormcaller(VPlusPlugin plugin, int voltaicLevel) {
        ItemStack trident = new ItemStack(Material.TRIDENT);
        ItemMeta meta = trident.getItemMeta();

        meta.displayName(Component.text("Stormcaller", NamedTextColor.AQUA)
                .decoration(TextDecoration.ITALIC, false));
        meta.lore(List.of(
                Component.text("Thunder answers when it strikes.", NamedTextColor.GRAY)
                        .decoration(TextDecoration.ITALIC, true),
                Component.empty(),
                Component.text("Voltaic " + toRoman(voltaicLevel), NamedTextColor.LIGHT_PURPLE)
                        .decoration(TextDecoration.ITALIC, false)
        ));
        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
        meta.setUnbreakable(true);

        meta.getPersistentDataContainer().set(plugin.getVoltaicKey(), PersistentDataType.INTEGER, voltaicLevel);

        trident.setItemMeta(meta);
        return trident;
    }

    private static String toRoman(int level) {
        String[] romans = {"", "I", "II", "III", "IV", "V"};
        if (level < 0 || level >= romans.length) return String.valueOf(level);
        return romans[level];
    }
}
