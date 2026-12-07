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

    public enum Target {
        OPEN,
        ERROR
    }

    private static final int BACK_SLOT = 22;
    private static final int[] SOUND_SLOTS = {10, 11, 12, 13, 14, 15, 16};
    private static final List<String> OPEN_SOUNDS = List.of(
            "BLOCK_ENDER_CHEST_OPEN",
            "BLOCK_ENDER_CHEST_CLOSE",
            "BLOCK_NOTE_BLOCK_PLING",
            "ENTITY_EXPERIENCE_ORB_PICKUP",
            "ENTITY_ITEM_PICKUP",
            "UI_BUTTON_CLICK",
            "BLOCK_AMETHYST_BLOCK_CHIME"
    );
    private static final List<String> ERROR_SOUNDS = List.of(
            "ENTITY_VILLAGER_NO",
            "BLOCK_NOTE_BLOCK_BASS",
            "BLOCK_ANVIL_LAND",
            "ENTITY_ITEM_BREAK",
            "UI_BUTTON_CLICK",
            "BLOCK_AMETHYST_BLOCK_CHIME",
            "ENTITY_EXPERIENCE_ORB_PICKUP"
    );

    private final UniversalEc plugin;
    private final Player player;
    private final Target target;
    private final Inventory inventory;

    public SoundGui(UniversalEc plugin, Player player, Target target) {
        this.plugin = plugin;
        this.player = player;
        this.target = target;
        String titleKey = target == Target.OPEN ? "gui.sound-title" : "gui.error-sound-title";
        this.inventory = Bukkit.createInventory(this, 27, plugin.getMessageManager().getRawMessage(titleKey));
        refresh();
    }

    public void open() {
        player.openInventory(inventory);
    }

    public void refresh() {
        PlayerSettings settings = plugin.getSettingsManager().getSettings(player);
        String current = target == Target.OPEN ? settings.getSoundName() : settings.getErrorSoundName();
        List<String> sounds = sounds();

        for (int i = 0; i < sounds.size() && i < SOUND_SLOTS.length; i++) {
            String soundName = sounds.get(i);
            boolean selected = soundName.equalsIgnoreCase(current);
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
        String soundName = sounds().get(index);
        if (target == Target.OPEN) {
            settings.setSoundName(soundName);
        } else {
            settings.setErrorSoundName(soundName);
        }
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

    private List<String> sounds() {
        return target == Target.OPEN ? OPEN_SOUNDS : ERROR_SOUNDS;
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
