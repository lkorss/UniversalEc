package io.github.lkorss.universalEc.gui;

import io.github.lkorss.universalEc.UniversalEc;
import io.github.lkorss.universalEc.settings.PlayerSettings;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SoundGui implements InventoryHolder {

    private static final int BACK_SLOT = 22;
    private static final int[] SOUND_SLOTS = {10, 11, 12, 13, 14, 15, 16};
    private static final List<String> SOUNDS = List.of(
            "BLOCK_ENDER_CHEST_OPEN",
            "BLOCK_ENDER_CHEST_CLOSE",
            "BLOCK_NOTE_BLOCK_PLING",
            "ENTITY_EXPERIENCE_ORB_PICKUP",
            "ENTITY_ITEM_PICKUP",
            "UI_BUTTON_CLICK",
            "BLOCK_AMETHYST_BLOCK_CHIME"
    );

    private final UniversalEc plugin;
    private final Player player;
    private final Inventory inventory;

    public SoundGui(UniversalEc plugin, Player player) {
        this.plugin = plugin;
        this.player = player;
        this.inventory = Bukkit.createInventory(this, 27, plugin.getMessageManager().getRawMessage("gui.sound-title"));
        refresh();
    }

    public void open() {
        player.openInventory(inventory);
    }

    public void refresh() {
        PlayerSettings settings = plugin.getSettingsManager().getSettings(player);

        for (int i = 0; i < SOUNDS.size() && i < SOUND_SLOTS.length; i++) {
            String soundName = SOUNDS.get(i);
            boolean selected = soundName.equalsIgnoreCase(settings.getSoundName());
            String lore = plugin.getMessageManager().getRawMessage(selected ? "gui.selected" : "gui.sound-item-lore");
            inventory.setItem(SOUND_SLOTS[i], item(Material.NOTE_BLOCK, "&e" + soundName, lore));
        }

        inventory.setItem(BACK_SLOT, item(Material.ARROW,
                plugin.getMessageManager().getRawMessage("gui.back")));
    }

    public void handleClick(Player player, int slot) {
        if (slot == BACK_SLOT) {
            new SettingsGui(plugin, player).open();
            return;
        }

        int index = soundIndex(slot);
        if (index < 0) {
            return;
        }

        PlayerSettings settings = plugin.getSettingsManager().getSettings(player);
        String soundName = SOUNDS.get(index);
        settings.setSoundName(soundName);
        plugin.getSettingsManager().save(player);

        if (settings.isSoundEnabled()) {
            preview(player, soundName, settings);
        }

        new SettingsGui(plugin, player).open();
    }

    @Override
    public @NotNull Inventory getInventory() {
        return inventory;
    }

    private int soundIndex(int slot) {
        for (int i = 0; i < SOUND_SLOTS.length; i++) {
            if (SOUND_SLOTS[i] == slot) {
                return i;
            }
        }
        return -1;
    }

    private void preview(Player player, String soundName, PlayerSettings settings) {
        try {
            Sound sound = Sound.valueOf(soundName);
            player.playSound(player.getLocation(), sound, settings.getVolume(), settings.getPitch());
        } catch (IllegalArgumentException ignored) {
        }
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
