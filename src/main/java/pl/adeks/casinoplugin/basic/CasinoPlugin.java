package pl.adeks.casinoplugin.basic;

import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.ProtocolManager;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import lombok.Getter;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;
import pl.adeks.casinoplugin.config.CasinoConfig;
import pl.adeks.casinoplugin.gui.list.ItemList;
import pl.adeks.casinoplugin.listeners.BlockPlaceListener;
import pl.adeks.casinoplugin.listeners.InteractListener;
import pl.adeks.casinoplugin.listeners.InventoryClickListener;
import pl.adeks.casinoplugin.utils.CommandRegisterUtil;
import pl.adeks.casinoplugin.commands.CasinoCommand;

@Getter
public final class CasinoPlugin extends JavaPlugin {

    private Economy economy;
    private ItemList itemList;
    private ProtocolManager protocolManager;

    @Override
    public void onEnable() {
        if(!this.loadEconomy()) {
            this.getLogger().log(Level.WARNING, "Error related with Vault economy");
            this.getServer().getPluginManager().disablePlugin(this);
        }

        this.saveDefaultConfig();
        final FileConfiguration config = this.getConfig();
        if(CasinoConfig.isFirstLoad(config)) CasinoConfig.saveConfig(this);
        CasinoConfig.loadConfig(this.getConfig());

        this.protocolManager = ProtocolLibrary.getProtocolManager();

        this.itemList = new ItemList();
        this.loadCasinoItems();

        CommandRegisterUtil.register(new CasinoCommand());
        Bukkit.getPluginManager().registerEvents(new InteractListener(), this);
        Bukkit.getPluginManager().registerEvents(new BlockPlaceListener(), this);
        Bukkit.getPluginManager().registerEvents(new InventoryClickListener(), this);
    }

    @Override
    public void onDisable() {}

    public static CasinoPlugin getPlugin() {
        return CasinoPlugin.getPlugin(CasinoPlugin.class);
    }

    public ClassLoader getPluginClassLoader() {
        return this.getClassLoader();
    }

    public boolean loadEconomy() {
        final RegisteredServiceProvider<Economy> provider = this.getServer()
                .getServicesManager()
                .getRegistration(Economy.class);
        if(provider == null) return false;
        this.economy = provider.getProvider();
        return true;
    }
    private void loadCasinoItems() {
        this.itemList.getItemList().add(new ItemStack(Material.DIAMOND));
        this.itemList.getItemList().add(new ItemStack(Material.GOLD_INGOT));
        this.itemList.getItemList().add(new ItemStack(Material.EMERALD));
        this.itemList.getItemList().add(new ItemStack(Material.COPPER_INGOT));
        this.itemList.getItemList().add(new ItemStack(Material.NETHERITE_INGOT));
        this.itemList.getItemList().add(new ItemStack(Material.DIAMOND_BLOCK));
        this.itemList.getItemList().add(new ItemStack(Material.EMERALD_BLOCK));
    }
}
