package Managers;

import java.util.ArrayList;

import Utils.ItemStack;

public class ItemManager {
    ArrayList<ItemStack> items = new ArrayList<ItemStack>();

    public ItemManager() {
        
    }

    public void addItem(ItemStack item) {items.add(item);}
    public void removeItem(ItemStack item) {items.add(item);}

    public ArrayList<ItemStack> getItems() {return items;}

}
