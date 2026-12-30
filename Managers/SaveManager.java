package Managers;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class SaveManager {
    public void save(String path, Object obj) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try(FileWriter writer = new FileWriter(path)) {
            gson.toJson(obj, writer);
        } catch(IOException e) {
            System.out.println("Yazılamadı: " + e.getMessage());
        }
    }

    public <T> T load(Class<T> cls, String path) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try(FileReader reader = new FileReader(path)) {
            return gson.fromJson(reader, cls);
        } catch(IOException e) {
            System.out.println("Okunamadı: " + e.getMessage());
        }
        return null;
    }
}
