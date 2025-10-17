package pl.adeks.casinoplugin.utils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandMap;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import pl.adeks.casinoplugin.basic.CasinoPlugin;
import pl.adeks.casinoplugin.command.SimpleCommand;
import pl.adeks.casinoplugin.config.CasinoConfig;

public final class CommandRegisterUtil {

    private static CommandMap getCommandMap() {
        try {
            final Method method = Bukkit.class.getMethod("getCommandMap");
            method.setAccessible(true);
            return (CommandMap) method.invoke(null);
        } catch (final Exception ignored) {}
        final ClassLoader classLoader = CasinoPlugin.getPlugin(CasinoPlugin.class).getPluginClassLoader();
        try {
            final Class<?> simplePluginManagerClass = classLoader.loadClass("org.bukkit.plugin.SimplePluginManager");
            final Field field = simplePluginManagerClass.getDeclaredField("commandMap");
            field.setAccessible(true);
            return (CommandMap)field.get(Bukkit.getServer().getPluginManager());
        } catch (final Exception ignored) {}
        try {
            final Class<?> serverClass = Bukkit.getServer().getClass();
            final Field field = serverClass.getDeclaredField("commandMap");
            field.setAccessible(true);
            return (CommandMap)field.get(Bukkit.getServer());
        } catch (final Exception ignored) {}
        return null;
    }

    public static void register(final SimpleCommand<CommandSender> command) {
        final CommandMap commandMap = getCommandMap();
        assert commandMap != null;
        commandMap.register(command.getCommandName(),
                new Command(command.getCommandName(), command.getDescription(), command.getUsage(), Arrays.asList(command.getAliases())) {

            @Override
            public boolean execute(final CommandSender sender, final String label, final String[] args) {
                if(command.isOnlyPlayer() && !(sender instanceof Player)) {
                    sender.sendMessage(CasinoConfig.CASINO_NO_PLAYER);
                    return false;
                }
                if(!command.getPermission().equalsIgnoreCase("") && !sender.hasPermission(command.getPermission())) {
                    sender.sendMessage(CasinoConfig.CASINO_NO_PERMISSION);
                    return false;
                }
                command.execute(sender, args);
                return false;
            }
        });
    }
}
