package Managers;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import Utils.Entity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

public class EntityManager {
    ArrayList<Entity> monsters = new ArrayList<Entity>();
    ArrayList<Entity> bosses = new ArrayList<Entity>();

    public EntityManager() {
        
    }

    public ArrayList<Entity> getMonsters() {return monsters;}
    public ArrayList<Entity> getBosses() {return bosses;}

    public void addMonster(Entity entity) {
        monsters.add(entity);
    }

    public void removeMonster(Entity entity) {
        monsters.remove(entity);
    }

    public void addBosses(Entity entity) {
        bosses.add(entity);
    }

    public void removeBosses(Entity entity) {
        bosses.remove(entity);
    }

}
