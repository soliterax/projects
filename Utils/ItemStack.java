package Utils;
public class ItemStack {
    
    private String item_name;
    private String item_id;
    private int max_amount;
    private ItemType type;

    private int amount;

    public ItemStack(String item_name, String item_id, int max_amount, ItemType type) {
        this.item_name = item_name;
        this.item_id = item_id;
        this.max_amount = max_amount;
        this.type = type;
    }

    public enum ItemType {
        Material, Currency, Weapon
    }

    public String getItemName() {return item_name;}
    public String getItemId() {return item_id;}
    public int getItemMaxAmount() {return max_amount;}
    public ItemType getItemType() {return type;}
    public int getItemAmount() {return amount;}

    public void setItemAmount(int amount) {this.amount = amount;}

}
