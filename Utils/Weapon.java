package Utils;

public class Weapon extends ItemStack{
    
    public Weapon(String item_name, String item_id, ItemType type, int damage, WeaponEffect[] effect, int level) {
        super(item_name, item_id, 1, type);
        this.damage = damage;
        this.effect = effect;
        this.level = level;
    }

    private int damage;
    private WeaponEffect[] effect;
    private int level;

    public int getDamage() {return damage;}
    public WeaponEffect[] getEffect() {return effect;}
    public int getLevel() {return level;}

    public void setDamage(int damage) {this.damage = damage;}
    public void setEffect(WeaponEffect[] effect) {this.effect = effect;}
    public void setLevel(int level) {this.level = level;}

}

