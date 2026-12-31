package Managers;

import java.io.File;

import Utils.Entity;
import Utils.Player;

public class GameManager {
    SaveManager saveSystem = new SaveManager();
    private EntityManager entitySystem;
    private ItemManager itemSystem;
    private DungeonManager dungeonSystem;

    private Player player;

    public GameManager() {
        
    }

    public void createPlayer(String username) {
        player = new Player(username, 100, 10, 1);
    }

    public SaveManager getSaveM() {return saveSystem;}
    public EntityManager getEntityM() {return entitySystem;}
    public ItemManager getItemM() {return itemSystem;}
    public DungeonManager getDungeonM() {return dungeonSystem;}
    public Player getPlayer() {return player;}

    public void loadSystem() {
        if(new File("entitys.json").exists())
            entitySystem = saveSystem.load(EntityManager.class, "entitys.json") == null ? new EntityManager() : (EntityManager) saveSystem.load(EntityManager.class, "entitys.json");
        else
            entitySystem = new EntityManager();
        if(new File("items.json").exists())
            itemSystem = saveSystem.load(ItemManager.class, "items.json") == null ? new ItemManager() : (ItemManager) saveSystem.load(ItemManager.class, "items.json");
        else
            itemSystem = new ItemManager();
        if(new File("dungeons.json").exists())
            dungeonSystem = saveSystem.load(DungeonManager.class, "dungeons.json") == null ? new DungeonManager() : (DungeonManager) saveSystem.load(DungeonManager.class, "dungeons.json");
        else
            dungeonSystem = new DungeonManager();
        if(new File("playersave.json").exists()) {
            player = (Player) saveSystem.load(Player.class, "playersave.json");
        }
    }

    public void saveSystem() {
        saveSystem.save("entitys.json", entitySystem);
        saveSystem.save("items.json", itemSystem);
        saveSystem.save("dungeons.json", dungeonSystem);
        saveSystem.save("playersave.json", player);
    }
}