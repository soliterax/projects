package Utils;

import java.util.ArrayList;

public class Dungeon {
    
    private int id;
    private String name;
    private String lore;
    private ArrayList<Entity> monsters;
    private ArrayList<Entity> bosses;
    private ArrayList<ItemStack> loots;
    private int totalFloors;
    private int[] bossFloors;

    public Dungeon(int id, String name, String lore, ArrayList<Entity> monsters, ArrayList<Entity> bosses, ArrayList<ItemStack> loots, int totalFloors, int[] bossFloors) {
        this.id = id;
        this.name = name;
        this.lore = lore;
        this.monsters = monsters;
        this.bosses = bosses;
        this.loots = loots;
    }

    public void setId(int id) {this.id = id;}
    public void setName(String name) {this.name = name;}
    public void setLore(String lore) {this.lore = lore;}
    public void setMonsters(ArrayList<Entity> monsters) {this.monsters = monsters;}
    public void setBosses(ArrayList<Entity> bosses) {this.bosses = bosses;}
    public void setLoots(ArrayList<ItemStack> loots) {this.loots = loots;}
    public void setTotalFloors(int number) {this.totalFloors = number;}
    public void setBossFloors(int[] numbers) {this.bossFloors = numbers;}

    public int getId() {return id;}
    public String getName() {return name;}
    public String getLore() {return lore;}
    public ArrayList<Entity> getMonsters() {return monsters;}
    public ArrayList<Entity> getBosses() {return bosses;}
    public ArrayList<ItemStack> getLoots() {return loots;}
    public int getTotalFloors() {return totalFloors;}
    public int[] getBossFloors() {return bossFloors;}

}
