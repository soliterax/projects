package Utils;

import java.util.ArrayList;
import java.util.List;

public class Player extends Entity {
    
    private Weapon weapon;
    private ItemStack[] armor = new ItemStack[7];
    private List<ItemStack> items = new ArrayList<>();

    public Player(String name, int max_hp, int max_mp, int level) {
        super(name, max_hp, max_mp, level);
    }

    public void setWeapon(Weapon weapon) {
        if(this.weapon != null)
            items.add(this.weapon);
        if(items.contains(weapon))
            items.remove(weapon);
        this.weapon = weapon;
    }

    public void setArmor(int index, ItemStack item) {
        if(armor[index] != null)
            items.add(armor[index]);
        if(items.contains(item))
            items.remove(item);
        armor[index] = item;
    }
    public void addItem(ItemStack item) {
        items.add(item);
    }
    public void removeItem(ItemStack item) {
        items.remove(item);
    }

    public ItemStack[] getItems() {return ((ItemStack[])items.toArray());}
    public Weapon getWeapon() {return this.weapon;}
    public ItemStack getArmor(int index) {return armor[index];}

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Name: " + getName());
        builder.append("Level: " + getLevel());
        builder.append("Weapon: " + getWeapon().getItemName());
        return builder.toString();
    }
    
}
