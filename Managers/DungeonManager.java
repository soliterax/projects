package Managers;

import java.util.ArrayList;


import Utils.*;

public class DungeonManager {
    
    private ArrayList<Dungeon> dungeons = new ArrayList<Dungeon>();

    public DungeonManager() {
        
    }

    public void addDungeon(Dungeon dungeon) {
        dungeons.add(dungeon);
    }

    public void removeDungeon(Dungeon dungeon) {
        dungeons.remove(dungeon);
    }

    public ArrayList<Dungeon> getDungeons() {return dungeons;}

    public Floor[] createDungeon(Dungeon dungeon) {
        return null;
    }

}
