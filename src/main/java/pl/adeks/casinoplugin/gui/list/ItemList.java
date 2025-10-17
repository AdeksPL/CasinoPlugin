package pl.adeks.casinoplugin.gui.list;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import org.bukkit.inventory.ItemStack;

@Getter
public class ItemList {
    private final List<ItemStack> itemList = new ArrayList<>();

    public ItemStack getItem(final int number) {
        int index = number % this.itemList.size();
        if(index < 0) index += this.itemList.size();
        return this.itemList.get(index);
    }

    public int size() {
        return this.itemList.size();
    }
}
