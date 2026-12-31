package Utils;

public class Monster extends Entity {

    public Monster(String name, int max_hp, int max_mp, int level) {
        super(name, max_hp, max_mp, level);
    }

    @Override
    public Damage damage() {
        return null;
    }

}
