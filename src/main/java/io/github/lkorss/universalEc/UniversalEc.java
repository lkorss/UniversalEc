package io.github.lkorss.universalEc;

import io.github.lkorss.universalEc.commands.EcCommand;
import io.github.lkorss.universalEc.commands.UnecCommand;
import io.github.lkorss.universalEc.commands.UnecTabCompleter;
import io.github.lkorss.universalEc.gui.GuiListener;
import io.github.lkorss.universalEc.listeners.EnderChestClickListener;
import io.github.lkorss.universalEc.settings.PlayerSettings;
import io.github.lkorss.universalEc.settings.SettingsManager;
import io.github.lkorss.universalEc.utils.MessageManager;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;

public final class UniversalEc extends JavaPlugin {

    private MessageManager messageManager;
    private SettingsManager settingsManager;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        saveDefaultLangFiles();

        this.messageManager = new MessageManager(this);
        this.settingsManager = new SettingsManager(this);

        if (getCommand("ec") != null) {
            getCommand("ec").setExecutor(new EcCommand(this));
        }

        if (getCommand("unec") != null) {
            getCommand("unec").setExecutor(new UnecCommand(this));
            getCommand("unec").setTabCompleter(new UnecTabCompleter());
        }

        getServer().getPluginManager().registerEvents(new EnderChestClickListener(this), this);
        getServer().getPluginManager().registerEvents(new GuiListener(this), this);
    }

    @Override
    public void onDisable() {
        if (settingsManager != null) {
            settingsManager.saveAll();
        }
    }

    public void reloadPluginConfig() {
        reloadConfig();
        this.messageManager.loadLang();
    }

    public void playEnderChestSound(Player player) {
        PlayerSettings settings = settingsManager.getSettings(player);
        if (settings.isSoundEnabled()) {
            playSound(player, settings.getSoundName());
        }
    }

    public void playErrorSound(Player player) {
        PlayerSettings settings = settingsManager.getSettings(player);
        if (settings.isSoundEnabled() && settings.isErrorSoundEnabled()) {
            playSound(player, settings.getErrorSoundName());
        }
    }

    private void playSound(Player player, String soundName) {
        if (soundName == null || soundName.equalsIgnoreCase("NONE")) {
            return;
        }

        PlayerSettings settings = settingsManager.getSettings(player);
        try {
            Sound sound = Sound.valueOf(soundName.toUpperCase());
            player.playSound(player.getLocation(), sound, settings.getVolume(), settings.getPitch());
        } catch (IllegalArgumentException e) {
            String errorMsg = getMessageManager().getRawMessage("sound-error");
            getLogger().warning(errorMsg + soundName);
        }
    }

    public void sendMessage(Player player, String key) {
        if (settingsManager.getSettings(player).isChatSilent()) {
            return;
        }
        player.sendMessage(messageManager.getMessage(key));
    }

    public void sendError(Player player, String key) {
        sendMessage(player, key);
        playErrorSound(player);
    }

    private void saveDefaultLangFiles() {
        File ruFile = new File(getDataFolder(), "lang/ru.yml");
        File enFile = new File(getDataFolder(), "lang/en.yml");
        if (!ruFile.exists()) saveResource("lang/ru.yml", false);
        if (!enFile.exists()) saveResource("lang/en.yml", false);
    }

    public MessageManager getMessageManager() {
        return messageManager;
    }

    public SettingsManager getSettingsManager() {
        return settingsManager;
    }
}
