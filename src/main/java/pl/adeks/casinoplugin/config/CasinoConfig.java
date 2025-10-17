package pl.adeks.casinoplugin.config;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.bukkit.configuration.file.FileConfiguration;
import pl.adeks.casinoplugin.basic.CasinoPlugin;

public final class CasinoConfig {

    public static String CASINO_SKULL_NAME = "&8[ &cAutomat do grania &8]";
    public static List<String> CASINO_SKULL_LORE = Arrays.asList("&c ", "&aPostaw aby stworzyć automat do grania", "&c ");
    public static List<String> CASINO_HELP_COMMAND = Arrays.asList("&aKomendy do pomocy:", "&a/casino help - ogólna pomoc", "&a/casino get - otrzymaj automat do grania");
    public static String CASINO_WIN_MESSAGE = "&aGratulacje! Wygrałeś nagrodę!";
    public static String CASINO_LOSE_MESSAGE = "&cNiestety się nie udało, spróbuj następnym razem";
    public static String CASINO_SKULL_PLACED = "&aPostawiłeś automat do kasyna!";
    public static String CASINO_NO_MONEY = "&cNiestety nie masz wystarczającej ilości pieniędzy!";
    public static String CASINO_NO_PLAYER = "&cNie jesteś graczem";
    public static String CASINO_NO_PERMISSION = "&4Nie masz uprawnień!";
    public static String CASINO_INVENTORY_NAME = "&8[ &cAutomat do grania &8]";
    public static int CASINO_COST = 100;
    public static int CASINO_REWARD = 1000000;

    public static void loadConfig(final FileConfiguration fileConfiguration) {
        CASINO_SKULL_NAME = fileConfiguration.getString("plugin.skullName");
        CASINO_SKULL_LORE = fileConfiguration.getStringList("plugin.skullLore");
        CASINO_HELP_COMMAND = fileConfiguration.getStringList("plugin.helpCommandMessage");
        CASINO_WIN_MESSAGE = fileConfiguration.getString("plugin.winMessage");
        CASINO_LOSE_MESSAGE = fileConfiguration.getString("plugin.loseMessage");
        CASINO_SKULL_PLACED = fileConfiguration.getString("plugin.skullPlaced");
        CASINO_NO_MONEY = fileConfiguration.getString("plugin.noMoney");
        CASINO_INVENTORY_NAME = fileConfiguration.getString("plugin.inventoryName");
        CASINO_COST = fileConfiguration.getInt("plugin.cost");
        CASINO_REWARD = fileConfiguration.getInt("plugin.reward");
    }
    public static void saveConfig(final CasinoPlugin plugin) {
        final FileConfiguration fileConfiguration = plugin.getConfig();
        fileConfiguration.set("plugin.skullName", CASINO_SKULL_NAME);
        fileConfiguration.set("plugin.skullLore", CASINO_SKULL_LORE);
        fileConfiguration.set("plugin.helpCommandMessage", CASINO_HELP_COMMAND);
        fileConfiguration.set("plugin.winMessage", CASINO_WIN_MESSAGE);
        fileConfiguration.set("plugin.loseMessage", CASINO_LOSE_MESSAGE);
        fileConfiguration.set("plugin.skullPlaced", CASINO_SKULL_PLACED);
        fileConfiguration.set("plugin.noMoney", CASINO_NO_MONEY);
        fileConfiguration.set("plugin.inventoryName", CASINO_INVENTORY_NAME);
        fileConfiguration.set("plugin.cost", CASINO_COST);
        fileConfiguration.set("plugin.reward", CASINO_REWARD);
        plugin.saveConfig();
    }
    public static boolean isFirstLoad(final FileConfiguration fileConfiguration) {
        return !fileConfiguration.contains("plugin");
    }
}
