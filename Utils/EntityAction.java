package Utils;
public interface EntityAction {
    void takeDamage(Damage damage);
    void heal(int amount);
    Damage damage();
}