package Utils;

public class Floor {
    private Entity[] entity;
    private FloorEffect[] effects;

    public void setEntity(Entity[] entity) {this.entity = entity;}
    public Entity[] getEntity() {return entity;}
    public void setEffects(FloorEffect[] effects) {this.effects = effects;}
    public FloorEffect[] getEffects() {return effects;}

    public class FloorEffect implements IFloorEffect{

        private String effectName;
        private int damage;

        public FloorEffect(String effectName, int damage) {
            this.effectName = effectName;
            this.damage = damage;
        }

        @Override
        public int getDamage() {
            return damage;
        }

        public String getEffectName() {return effectName;}

    }
    public interface IFloorEffect {
        int getDamage();
    }
}