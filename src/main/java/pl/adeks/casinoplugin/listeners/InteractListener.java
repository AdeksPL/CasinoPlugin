package pl.adeks.casinoplugin.listeners;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.block.Block;
import org.bukkit.block.Skull;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.util.Vector;
import pl.adeks.casinoplugin.basic.CasinoPlugin;
import pl.adeks.casinoplugin.config.CasinoConfig;
import pl.adeks.casinoplugin.gui.CasinoGui;
import pl.adeks.casinoplugin.utils.MessageUtil;

public class InteractListener implements Listener {
    @EventHandler
    public void onInteract(final PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND) return;
        final CasinoPlugin casinoPlugin = CasinoPlugin.getPlugin();
        final Block clickedBlock = event.getClickedBlock();
        if(clickedBlock == null)
            return;
        if(clickedBlock.getType() != Material.PLAYER_HEAD)
            return;
        if(!(clickedBlock.getState() instanceof final Skull skull))
            return;
        final String itemId = skull.getPersistentDataContainer().get(
                new NamespacedKey(CasinoPlugin.getPlugin(), "item_custom_id"),
                PersistentDataType.STRING
        );
        if(itemId == null || !itemId.equalsIgnoreCase("casino.casino_item")) return;

        final Player player = event.getPlayer();
        if(!casinoPlugin.getEconomy().has(player, CasinoConfig.CASINO_COST)) {
            final Vector vector = player.getLocation()
                    .add(event.getClickedBlock().getLocation().multiply(-1))
                    .toVector()
                    .normalize();
            player.setVelocity(vector);
            player.sendMessage(MessageUtil.colorMessage(CasinoConfig.CASINO_NO_MONEY));
            return;
        }
        casinoPlugin.getEconomy().withdrawPlayer(player, CasinoConfig.CASINO_COST);
        CasinoGui.runCasinoTimer(player, casinoPlugin.getItemList());
    }
}
