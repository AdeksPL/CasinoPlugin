package pl.adeks.casinoplugin.utils;

import java.util.List;
import lombok.Getter;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.persistence.PersistentDataType;
import pl.adeks.casinoplugin.basic.CasinoPlugin;

@Getter
public class SimpleItemUtil {

    private final ItemStack itemStack;

    public SimpleItemUtil(final ItemStack itemStack) {
        this.itemStack = itemStack;
    }

    public SimpleItemUtil setName(final String name) {
        final ItemMeta itemMeta = this.getItemStack().getItemMeta();
        assert itemMeta != null;
        itemMeta.setDisplayName(MessageUtil.colorMessage(name));
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }

    public SimpleItemUtil setLore(final List<String> lore) {
        final ItemMeta itemMeta = this.getItemStack().getItemMeta();
        assert itemMeta != null;
        itemMeta.setLore(MessageUtil.colorList(lore));
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }

    public <T, Z>SimpleItemUtil modifyPersistentDataContainer(final NamespacedKey key, final PersistentDataType<T, Z> type, final Z z) {
        final ItemMeta itemMeta = this.getItemStack().getItemMeta();
        assert itemMeta != null;
        itemMeta.getPersistentDataContainer().set(
                key,
                type,
                z
        );
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }
    public SimpleItemUtil setSkull(final OfflinePlayer offlinePlayer) {
        final SkullMeta meta = ((SkullMeta) this.itemStack.getItemMeta());
        assert meta != null;
        meta.setOwningPlayer(offlinePlayer);
        this.itemStack.setItemMeta(meta);
        return this;
    }
}
