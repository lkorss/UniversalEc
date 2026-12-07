package io.github.lkorss.universalEc.settings;

import io.github.lkorss.universalEc.UniversalEc;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class SettingsManager {

    private final UniversalEc plugin;
    private final Map<UUID, PlayerSettings> cache = new ConcurrentHashMap<>();

    public SettingsManager(UniversalEc plugin) {
        this.plugin = plugin;
    }

    public PlayerSettings getSettings(Player player) {
        return cache.computeIfAbsent(player.getUniqueId(), this::load);
    }

    public void save(Player player) {
        PlayerSettings settings = cache.get(player.getUniqueId());
        if (settings != null) {
            save(player.getUniqueId(), settings);
        }
    }

    public void saveAll() {
        cache.forEach(this::save);
    }

    private PlayerSettings load(UUID playerId) {
        PlayerSettings defaults = defaultsFromConfig();
        File file = fileFor(playerId);
        if (!file.exists()) {
            return defaults;
        }

        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
        return new PlayerSettings(
                yaml.getBoolean("chat-silent", defaults.isChatSilent()),
                yaml.getBoolean("sound.enabled", defaults.isSoundEnabled()),
                yaml.getString("sound.name", defaults.getSoundName()),
                (float) yaml.getDouble("sound.volume", defaults.getVolume()),
                (float) yaml.getDouble("sound.pitch", defaults.getPitch()),
                yaml.getBoolean("error-sound.enabled", defaults.isErrorSoundEnabled()),
                yaml.getString("error-sound.name", defaults.getErrorSoundName())
        );
    }

    private PlayerSettings defaultsFromConfig() {
        return new PlayerSettings(
                false,
                plugin.getConfig().getBoolean("sound.enabled", true),
                plugin.getConfig().getString("sound.name", "BLOCK_ENDER_CHEST_OPEN"),
                (float) plugin.getConfig().getDouble("sound.volume", 1.0),
                (float) plugin.getConfig().getDouble("sound.pitch", 1.0),
                plugin.getConfig().getBoolean("error-sound.enabled", false),
                plugin.getConfig().getString("error-sound.name", "ENTITY_VILLAGER_NO")
        );
    }

    private void save(UUID playerId, PlayerSettings settings) {
        File file = fileFor(playerId);
        File directory = file.getParentFile();
        if (!directory.exists() && !directory.mkdirs()) {
            plugin.getLogger().warning("Could not create " + directory.getPath());
            return;
        }

        YamlConfiguration yaml = new YamlConfiguration();
        yaml.set("chat-silent", settings.isChatSilent());
        yaml.set("sound.enabled", settings.isSoundEnabled());
        yaml.set("sound.name", settings.getSoundName());
        yaml.set("sound.volume", settings.getVolume());
        yaml.set("sound.pitch", settings.getPitch());
        yaml.set("error-sound.enabled", settings.isErrorSoundEnabled());
        yaml.set("error-sound.name", settings.getErrorSoundName());

        try {
            yaml.save(file);
        } catch (IOException e) {
            plugin.getLogger().warning("Could not save settings for " + playerId + ": " + e.getMessage());
        }
    }

    private File fileFor(UUID playerId) {
        return new File(plugin.getDataFolder(), "playerdata/" + playerId + ".yml");
    }
}
