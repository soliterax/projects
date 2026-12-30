import java.util.List;
import java.util.Scanner;
import Utils.*;
import Utils.ItemStack.ItemType;

public class Main {
    public static void main(String[] args) {
        Player player = new Player("Haxtar", 100, 100, 1);
        ItemStack item = new ItemStack("Taş", "tas", 999, ItemType.Material);
        WeaponEffect effect = new WeaponEffect(5, 2);
        Weapon weapon = new Weapon("Taş Kılıç", "stone_sword", ItemType.Weapon, 10, new WeaponEffect[] {effect}, 1);
        player.setWeapon(weapon);
        player.addItem(item);
        System.out.println(player.toString());
    }
}