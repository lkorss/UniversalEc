package io.github.lkorss.universalEc.gui;

import io.github.lkorss.universalEc.UniversalEc;
import io.github.lkorss.universalEc.settings.PlayerSettings;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Locale;

public class SettingsGui implements InventoryHolder {

    private static final int SILENT_SLOT = 4;
    private static final int SOUND_TOGGLE_SLOT = 10;
    private static final int SOUND_SELECT_SLOT = 12;
    private static final int VOLUME_MINUS_SLOT = 14;
    private static final int VOLUME_SLOT = 15;
    private static final int VOLUME_PLUS_SLOT = 16;
    private static final int ERROR_SOUND_TOGGLE_SLOT = 19;
    private static final int ERROR_SOUND_SELECT_SLOT = 21;
    private static final int PITCH_MINUS_SLOT = 23;
    private static final int PITCH_SLOT = 24;
    private static final int PITCH_PLUS_SLOT = 25;

    private static final float VOLUME_STEP = 0.1f;
    private static final float PITCH_STEP = 0.1f;

    private final UniversalEc plugin;
    private final Player player;
    private final Inventory inventory;

    public SettingsGui(UniversalEc plugin, Player player) {
        this.plugin = plugin;
        this.player = player;
        this.inventory = Bukkit.createInventory(this, 36, plugin.getMessageManager().getRawMessage("gui.settings-title"));
        refresh();
    }

    public void open() {
        player.openInventory(inventory);
    }

    public void refresh() {
        PlayerSettings settings = plugin.getSettingsManager().getSettings(player);

        inventory.setItem(SILENT_SLOT, item(Material.BELL,
                message("gui.chat-silent.name", "%state%", state(settings.isChatSilent())),
                plugin.getMessageManager().getRawMessage("gui.chat-silent.lore")));

        inventory.setItem(SOUND_TOGGLE_SLOT, item(Material.NOTE_BLOCK,
                message("gui.sound.name", "%state%", state(settings.isSoundEnabled())),
                plugin.getMessageManager().getRawMessage("gui.sound.lore")));

        inventory.setItem(SOUND_SELECT_SLOT, item(Material.ENDER_CHEST,
                plugin.getMessageManager().getRawMessage("gui.sound-select.name"),
                message("gui.sound-select.lore", "%sound%", settings.getSoundName())));

        inventory.setItem(VOLUME_MINUS_SLOT, item(Material.RED_STAINED_GLASS_PANE,
                plugin.getMessageManager().getRawMessage("gui.decrease")));
        inventory.setItem(VOLUME_SLOT, item(Material.EXPERIENCE_BOTTLE,
                message("gui.volume.name", "%value%", format(settings.getVolume())),
                plugin.getMessageManager().getRawMessage("gui.volume.lore")));
        inventory.setItem(VOLUME_PLUS_SLOT, item(Material.LIME_STAINED_GLASS_PANE,
                plugin.getMessageManager().getRawMessage("gui.increase")));

        inventory.setItem(ERROR_SOUND_TOGGLE_SLOT, item(Material.REDSTONE_TORCH,
                message("gui.error-sound.name", "%state%", state(settings.isErrorSoundEnabled())),
                plugin.getMessageManager().getRawMessage("gui.error-sound.lore")));

        inventory.setItem(ERROR_SOUND_SELECT_SLOT, item(Material.JUKEBOX,
                plugin.getMessageManager().getRawMessage("gui.error-sound-select.name"),
                message("gui.error-sound-select.lore", "%sound%", settings.getErrorSoundName())));

        inventory.setItem(PITCH_MINUS_SLOT, item(Material.RED_STAINED_GLASS_PANE,
                plugin.getMessageManager().getRawMessage("gui.decrease")));
        inventory.setItem(PITCH_SLOT, item(Material.AMETHYST_SHARD,
                message("gui.pitch.name", "%value%", format(settings.getPitch())),
                plugin.getMessageManager().getRawMessage("gui.pitch.lore")));
        inventory.setItem(PITCH_PLUS_SLOT, item(Material.LIME_STAINED_GLASS_PANE,
                plugin.getMessageManager().getRawMessage("gui.increase")));
    }

    public void handleClick(Player player, int slot) {
        PlayerSettings settings = plugin.getSettingsManager().getSettings(player);

        switch (slot) {
            case SILENT_SLOT -> settings.setChatSilent(!settings.isChatSilent());
            case SOUND_TOGGLE_SLOT -> settings.setSoundEnabled(!settings.isSoundEnabled());
            case SOUND_SELECT_SLOT -> {
                new SoundGui(plugin, player, SoundGui.Target.OPEN).open();
                return;
            }
            case VOLUME_MINUS_SLOT -> settings.setVolume(clamp(settings.getVolume() - VOLUME_STEP, 0.0f, 1.0f));
            case VOLUME_PLUS_SLOT -> settings.setVolume(clamp(settings.getVolume() + VOLUME_STEP, 0.0f, 1.0f));
            case ERROR_SOUND_TOGGLE_SLOT -> settings.setErrorSoundEnabled(!settings.isErrorSoundEnabled());
            case ERROR_SOUND_SELECT_SLOT -> {
                new SoundGui(plugin, player, SoundGui.Target.ERROR).open();
                return;
            }
            case PITCH_MINUS_SLOT -> settings.setPitch(clamp(settings.getPitch() - PITCH_STEP, 0.5f, 2.0f));
            case PITCH_PLUS_SLOT -> settings.setPitch(clamp(settings.getPitch() + PITCH_STEP, 0.5f, 2.0f));
            default -> {
                return;
            }
        }

        plugin.getSettingsManager().save(player);
        refresh();
    }

    @Override
    public @NotNull Inventory getInventory() {
        return inventory;
    }

    private String state(boolean enabled) {
        return plugin.getMessageManager().getRawMessage(enabled ? "gui.enabled" : "gui.disabled");
    }

    private String message(String key, String placeholder, String value) {
        return plugin.getMessageManager().getRawMessage(key).replace(placeholder, value == null ? "" : value);
    }

    private String format(float value) {
        return String.format(Locale.ROOT, "%.1f", value);
    }

    private float clamp(float value, float min, float max) {
        float rounded = Math.round(value * 10.0f) / 10.0f;
        return Math.max(min, Math.min(max, rounded));
    }

    private ItemStack item(Material material, String name, String... lore) {
        ItemStack stack = new ItemStack(material);
        ItemMeta meta = stack.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(name);
            meta.setLore(List.of(lore));
            stack.setItemMeta(meta);
        }
        return stack;
    }
}
