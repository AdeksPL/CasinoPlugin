package pl.adeks.casinoplugin.gui;

import java.util.Random;
import org.bukkit.Bukkit;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import pl.adeks.casinoplugin.basic.CasinoPlugin;
import pl.adeks.casinoplugin.config.CasinoConfig;
import pl.adeks.casinoplugin.gui.list.ItemList;
import pl.adeks.casinoplugin.gui.task.SpecialRunnable;
import pl.adeks.casinoplugin.utils.MessageUtil;
import pl.adeks.casinoplugin.utils.ParticlesUtil;

//TODO: This class needs many corrections
public final class CasinoGui {
    public static void openGui(final Player player, final ItemList list, final int a, final int b, final int c) {
        Bukkit.getScheduler().runTask(CasinoPlugin.getPlugin(), () -> {
            final Inventory inventory = Bukkit.createInventory(player, 3 * 9, MessageUtil.colorMessage(CasinoConfig.CASINO_INVENTORY_NAME + "&c&a&b"));
            for (int i = 0; i < 3 * 9; i++) {
                final ItemStack simpleItemStack = new ItemStack(i % 2 == 0 ? Material.GREEN_STAINED_GLASS_PANE : Material.LIGHT_BLUE_STAINED_GLASS_PANE);
                if (i % 9 >= 3 && i % 9 <= 5) continue;
                inventory.setItem(i, simpleItemStack);
            }
            for (int j = 0; j < 3; j++) {
                inventory.setItem(3 + 9 * j, list.getItem(a + j - 1));
                inventory.setItem(4 + 9 * j, list.getItem(b + j - 1));
                inventory.setItem(5 + 9 * j, list.getItem(c + j - 1));
            }
            player.openInventory(inventory);
        });
    }
    public static void closeInventory(final Player player) {
        Bukkit.getScheduler().runTask(CasinoPlugin.getPlugin(), player::closeInventory);
    }

    public static void runCasinoTimer(final Player player, final ItemList list) {
        final SpecialRunnable specialRunnable = new SpecialRunnable();
        final Runnable runnable = new Runnable() {
            private final Random random = new Random();
            private int finished = 0;

            private final int resA = this.random.nextInt(list.size()),
                    resB = this.random.nextInt(list.size()),
                    resC = this.random.nextInt(list.size());

            private int valA = 10, valB = 20, valC = 30;

            private final SpecialRunnable special = specialRunnable;
            @Override
            public void run() {
                CasinoGui.openGui(
                        player,
                        list,
                        this.resA + this.valA,
                        this.resB + this.valB,
                        this.resC + this.valC
                );

                if(this.valA > 0) this.valA--;
                if(this.valB > 0) this.valB--;
                if(this.valC > 0) this.valC--;

                if(this.valA + this.valB + this.valC <= 0 && this.special.isTaskNotNull()) {
                    this.finished += 1;
                }
                if(this.finished > 3) {
                    final boolean win = this.resA == this.resB && this.resB == this.resC;
                    if(win) {
                        player.sendMessage(MessageUtil.colorMessage(CasinoConfig.CASINO_WIN_MESSAGE));
                        player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.F, 1.F);
                        CasinoPlugin.getPlugin().getEconomy().depositPlayer(player, CasinoConfig.CASINO_REWARD);
                    } else player.sendMessage(MessageUtil.colorMessage(CasinoConfig.CASINO_LOSE_MESSAGE));

                    ParticlesUtil.generateRoundCircle(
                            player,
                            player.getLocation(),
                            2.F,
                            Color.fromRGB(win ? 0 : 255, win ? 255 : 0, 0),
                            3
                    );
                    closeInventory(player);
                    Bukkit.getScheduler().cancelTask(this.special.getTaskId());
                }
            }
        };
        specialRunnable.setRunnable(runnable);
        final BukkitTask task = Bukkit.getScheduler()
                .runTaskTimerAsynchronously(CasinoPlugin.getPlugin(), specialRunnable.getRunnable(), 0, 10);
        specialRunnable.setTaskId(task.getTaskId());
    }
}
