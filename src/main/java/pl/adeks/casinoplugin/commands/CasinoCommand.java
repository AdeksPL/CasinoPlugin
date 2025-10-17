package pl.adeks.casinoplugin.commands;

import com.comphenix.protocol.wrappers.EnumWrappers;
import com.comphenix.protocol.wrappers.WrappedParticle;
import java.util.Random;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.profile.PlayerProfile;
import pl.adeks.casinoplugin.basic.CasinoPlugin;
import pl.adeks.casinoplugin.command.CommandInfo;
import pl.adeks.casinoplugin.command.SimpleCommand;
import pl.adeks.casinoplugin.config.CasinoConfig;
import pl.adeks.casinoplugin.utils.MessageUtil;
import pl.adeks.casinoplugin.utils.ParticlesUtil;
import pl.adeks.casinoplugin.utils.SimpleItemUtil;


@CommandInfo(
        name = "casino",
        usage = "",
        description = "Informacje o pluginie, ",
        permission = "",
        onlyPlayer = false,
        aliases = {}
)
public class CasinoCommand extends SimpleCommand<CommandSender> {
    @Override
    public void execute(final CommandSender sender, final String[] args) {
        if(args.length == 0 || !sender.hasPermission("adeks.casino") || !(sender instanceof final Player player)) {
            sender.sendMessage(MessageUtil.colorMessage("&cCasinoPlugin ver. 1.0 created by AdeksPL"));
            return;
        }
        if(args[0].equalsIgnoreCase("get")) {
            final ItemStack itemStack = new SimpleItemUtil(new ItemStack(Material.PLAYER_HEAD)).setName(CasinoConfig.CASINO_SKULL_NAME)
                    .setLore(CasinoConfig.CASINO_SKULL_LORE)
                    .setSkull(Bukkit.getOfflinePlayer("MHF_Computer"))
                    .modifyPersistentDataContainer(
                            new NamespacedKey(CasinoPlugin.getPlugin(), "item_custom_id"),
                            PersistentDataType.STRING,
                            "casino.casino_item"
                    ).getItemStack();

            player.getInventory().addItem(itemStack);
        } else {
            for(final String helpLine : CasinoConfig.CASINO_HELP_COMMAND) {
                player.sendMessage(MessageUtil.colorMessage(helpLine));
            }
        }
    }
}
