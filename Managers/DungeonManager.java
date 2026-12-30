package Managers;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import Utils.*;

public class DungeonManager {
    
    private ArrayList<Dungeon> dungeons = new ArrayList<Dungeon>();

    public DungeonManager() {
        if(new File("dungeons.json").exists())
            load();
    }

    public void addDungeon(Dungeon dungeon) {
        dungeons.add(dungeon);
    }

    public void removeDungeon(Dungeon dungeon) {
        dungeons.remove(dungeon);
    }

    public void save() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try{
            JsonWriter writer = new JsonWriter("dungeons.json");
            gson.toJson(dungeons, writer);
        } catch(IOException e) {
            System.out.println("Yazılamadı: " + e.getMessage());
        }
    }
    public void load() {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try {
            JsonReader reader = new JsonReader("dungeons.json");
            dungeons = gson.fromJson(reader, ArrayList<Dungeon>.class);
        } catch(IOException e) {
            System.out.println("Okunamadı: " + e.getMessage());
        }
    }

}
