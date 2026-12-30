package Utils;

public class Damage {

    private DamageType type;
    private int damage_amount;
    private int damage_second;

    public Damage(DamageType type, int damage_amount) {
        this.type = type;
        this.damage_amount = damage_amount;
    }

    public Damage(DamageType type, int damage_amount, int damage_second) {
        this.type = type;
        this.damage_amount = damage_amount;
        this.damage_second = damage_second;
    }

    public DamageType GetType() {return type;}
    public int getDamageAmount() {return damage_amount;}
    public int getDamageSecond() {return damage_second;}

    public enum DamageType {
        Normal, AoE, Timed
    }

}