package Managers;

import java.io.File;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import Utils.ItemStack;

public class ItemManager {
    ArrayList<ItemStack> items = new ArrayList<ItemStack>();

    public ItemManager() {
        if(new File("items.json").exists())
            load();
    }

    public void addItem(ItemStack item) {items.add(item);}
    public void removeItem(ItemStack item) {items.add(item);}

    public ArrayList<ItemStack> getItems() {return items;}

    public void save() {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            try{
                JsonWriter writer = new JsonWriter("items.json");
                gson.toJson(dungeons, writer);
            } catch(IOException e) {
                System.out.println("Yazılamadı: " + e.getMessage());
            }
        }
        public void load() {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            try {
                JsonReader reader = new JsonReader("items.json");
                dungeons = gson.fromJson(reader, ArrayList<Dungeon>.class);
            } catch(IOException e) {
                System.out.println("Okunamadı: " + e.getMessage());
            }
        }
}
