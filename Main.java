import java.io.*;
import java.lang.reflect.Array;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.stream.JsonWriter;

import Managers.EntityManager;
import Managers.GameManager;
import Managers.SaveManager;
import Utils.*;
import Utils.ItemStack.ItemType;

public class Main {
    public static void main(String[] args) {
        GameManager game = new GameManager();
        game.loadSystem();
        
        System.out.println(game.getPlayer().toString());
        System.out.println(((Dungeon)game.getDungeonM().getDungeons().toArray()[0]).getName());
        game.saveSystem();
        

    }   
}