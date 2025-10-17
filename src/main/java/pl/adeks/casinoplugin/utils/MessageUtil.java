package pl.adeks.casinoplugin.utils;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.ChatColor;

public final class MessageUtil {
    public static String colorMessage(final String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }

    public static List<String> colorList(final List<String> casinoSkullLore) {
        final List<String> replacedList = new ArrayList<>();
        for (final String line : casinoSkullLore) replacedList.add(colorMessage(line));
        return replacedList;
    }
}
