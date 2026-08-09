package com.example.vplus.commands;

import com.example.vplus.VPlusPlugin;
import com.example.vplus.items.WeaponFactory;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.List;

public final class VGiveCommand implements CommandExecutor, TabCompleter {

    private static final List<String> WEAPONS = List.of("reapers_edge", "stormcaller");

    private final VPlusPlugin plugin;

    public VGiveCommand(VPlusPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Only players can use this command.");
            return true;
        }
        if (!player.hasPermission("vplus.give")) {
            player.sendMessage(Component.text("You don't have permission to do that.", NamedTextColor.RED));
            return true;
        }
        if (args.length < 1) {
            player.sendMessage(Component.text("Usage: /vgive <" + String.join("|", WEAPONS) + "> [level]", NamedTextColor.YELLOW));
            return true;
        }

        int level = 3;
        if (args.length >= 2) {
            try {
                level = Integer.parseInt(args[1]);
            } catch (NumberFormatException ignored) {
                // fall back to default level
            }
        }

        ItemStack item;
        switch (args[0].toLowerCase()) {
            case "reapers_edge" -> item = WeaponFactory.reapersEdge(plugin, level);
            case "stormcaller" -> item = WeaponFactory.stormcaller(plugin, level);
            default -> {
                player.sendMessage(Component.text("Unknown weapon. Options: " + String.join(", ", WEAPONS), NamedTextColor.RED));
                return true;
            }
        }

        player.getInventory().addItem(item);
        player.sendMessage(Component.text("Given: ", NamedTextColor.GREEN)
                .append(Component.text(args[0], NamedTextColor.GOLD)));
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            return WEAPONS;
        }
        if (args.length == 2) {
            return List.of("1", "2", "3", "4", "5");
        }
        return List.of();
    }
}
