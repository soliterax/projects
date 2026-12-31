package Utils;
public class Entity implements EntityAction{
    
    private String name;
    private int max_hp;
    private int max_mp;

    private int level;
    int hp;
    int mp;


    public Entity(String name, int max_hp, int max_mp, int level) {
        this.name = name;
        this.max_hp = max_hp;
        this.max_mp = max_mp;
        this.hp = max_hp;
        this.mp = max_mp;
        this.level = level;
    }

    public enum EntityType {
        Monster, Boss, Event
    }

    @Override
    public void takeDamage(Damage damage) {
        hp -= damage.getDamageAmount();
    }

    @Override
    public void heal(int amount) {
        hp += amount;
    }

    @Override
    public Damage damage() {
        return null;
    }

    @Override
    public String toString() {
        return "Name=" + name + " | HP:" + hp + "/" + max_hp;
    }

    public String getName() {return name;}
    public int getMaxHP() {return max_hp;}
    public int getMaxMP() {return max_mp;}
    public int getLevel() {return level;}

}