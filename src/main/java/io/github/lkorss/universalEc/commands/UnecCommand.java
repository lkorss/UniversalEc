package io.github.lkorss.universalEc.commands;

import io.github.lkorss.universalEc.UniversalEc;
import io.github.lkorss.universalEc.gui.SettingsGui;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class UnecCommand implements CommandExecutor {

    private final UniversalEc plugin;

    public UnecCommand(UniversalEc plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length > 0 && args[0].equalsIgnoreCase("reload")) {
            reload(sender);
            return true;
        }

        if (!(sender instanceof Player player)) {
            sender.sendMessage(plugin.getMessageManager().getMessage("unec-usage"));
            return true;
        }

        if (!player.hasPermission("universalec.settings")) {
            if (!plugin.getConfig().getBoolean("silent-mode.no-permission.on-command-admin", false)) {
                plugin.sendMessage(player, "no-permission");
            }
            return true;
        }

        new SettingsGui(plugin, player).open();
        return true;
    }

    private void reload(CommandSender sender) {
        if (!sender.hasPermission("universalec.admin")) {
            if (!plugin.getConfig().getBoolean("silent-mode.no-permission.on-command-admin", false)) {
                if (sender instanceof Player player) {
                    plugin.sendMessage(player, "no-permission");
                } else {
                    sender.sendMessage(plugin.getMessageManager().getMessage("no-permission"));
                }
            }
            return;
        }

        plugin.reloadPluginConfig();
        sender.sendMessage(plugin.getMessageManager().getMessage("config-reloaded"));
    }
}
