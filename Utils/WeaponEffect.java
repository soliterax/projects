package Utils;

public class WeaponEffect implements IWeaponEffect{
    private int damage;
    private int turns;

    public WeaponEffect(int damage, int turns) {
        this.damage = damage;
        this.turns = turns;
    }

    public int getDamage() {return damage;}
    public int getTurns() {return turns;}

    public void setDamage(int damage) {this.damage = damage;}
    public void setTurns(int turns) {this.turns = turns;}

    @Override
    public int damage() {
        return damage;
    }
}

