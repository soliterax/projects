import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;
import java.util.Scanner;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.stream.JsonWriter;

import Managers.EntityManager;
import Managers.SaveManager;
import Utils.*;
import Utils.ItemStack.ItemType;

public class Main {
    public static void main(String[] args) {
        Player player = new Player("Haxtar", 100, 100, 1);
        ItemStack item = new ItemStack("Taş", "tas", 999, ItemType.Material);
        WeaponEffect effect = new WeaponEffect(5, 2);
        Weapon weapon = new Weapon("Taş Kılıç", "stone_sword", ItemType.Weapon, 10, new WeaponEffect[] {effect}, 1);
        player.setWeapon(weapon);
        player.addItem(item);
        System.out.println(player.toString());
        EntityManager manager = new EntityManager();
        manager.addBosses(new Utils.Entity("Haxtar", -7, 9999, 99));
        manager.addMonster(new Utils.Entity("Balçık", 10, 0, 1));
        Dungeon dungeon = new Dungeon("Elementum Mahzeni", "Elementumla kaplı bir mahzen", null, null, null);
        
        SaveManager save = new SaveManager();
        EntityManager deneme = ((EntityManager)save.load(EntityManager.class, "entitys.json"));

    }   
}