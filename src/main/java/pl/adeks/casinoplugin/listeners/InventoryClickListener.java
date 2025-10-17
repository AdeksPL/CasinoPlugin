package pl.adeks.casinoplugin.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import pl.adeks.casinoplugin.config.CasinoConfig;
import pl.adeks.casinoplugin.utils.MessageUtil;

public class InventoryClickListener implements Listener {
    @EventHandler
    public void onClick(final InventoryClickEvent event) {
        if(event.getView().getTitle().equals(MessageUtil.colorMessage(CasinoConfig.CASINO_INVENTORY_NAME + "&c&a&b"))) {
            event.setCancelled(true);
        }
    }
}
