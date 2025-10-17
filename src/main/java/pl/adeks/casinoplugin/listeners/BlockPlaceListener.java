package pl.adeks.casinoplugin.listeners;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Skull;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.persistence.PersistentDataType;
import pl.adeks.casinoplugin.basic.CasinoPlugin;
import pl.adeks.casinoplugin.config.CasinoConfig;
import pl.adeks.casinoplugin.utils.MessageUtil;

public class BlockPlaceListener implements Listener {

    @EventHandler
    public void onPlace(final BlockPlaceEvent event) {
        if (event.getItemInHand().getType() != Material.PLAYER_HEAD) return;
        final SkullMeta meta = ((SkullMeta)event.getItemInHand().getItemMeta());
        if(meta == null) return;
        final NamespacedKey key = new NamespacedKey(CasinoPlugin.getPlugin(), "item_custom_id");
        final String persistentId = meta.getPersistentDataContainer()
                .get(
                        key,
                        PersistentDataType.STRING
                );
        if(event.isCancelled() || persistentId == null || !persistentId.equalsIgnoreCase("casino.casino_item"))
            return;

        final Skull skull = (Skull)event.getBlockPlaced().getState();
        skull.getPersistentDataContainer().set(key, PersistentDataType.STRING, persistentId);
        skull.update(true, false);
        event.getPlayer().sendMessage(MessageUtil.colorMessage(CasinoConfig.CASINO_SKULL_PLACED));
    }
}
