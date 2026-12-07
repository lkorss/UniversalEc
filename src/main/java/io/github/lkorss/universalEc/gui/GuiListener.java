package io.github.lkorss.universalEc.gui;

import io.github.lkorss.universalEc.UniversalEc;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.inventory.InventoryHolder;

public class GuiListener implements Listener {

    private final UniversalEc plugin;

    public GuiListener(UniversalEc plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        InventoryHolder holder = event.getInventory().getHolder();
        if (!(holder instanceof SettingsGui) && !(holder instanceof SoundGui)) {
            return;
        }

        event.setCancelled(true);

        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }
        if (event.getClickedInventory() != event.getInventory()) {
            return;
        }

        if (holder instanceof SettingsGui gui) {
            gui.handleClick(player, event.getRawSlot(), event.getClick());
        } else if (holder instanceof SoundGui gui) {
            gui.handleClick(player, event.getRawSlot());
        }
    }

    @EventHandler
    public void onInventoryDrag(InventoryDragEvent event) {
        InventoryHolder holder = event.getInventory().getHolder();
        if (holder instanceof SettingsGui || holder instanceof SoundGui) {
            event.setCancelled(true);
        }
    }
}
