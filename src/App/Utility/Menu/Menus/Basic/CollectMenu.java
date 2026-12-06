package App.Utility.Menu.Menus.Basic;

import App.Data;
import App.Player;
import App.Utility.Interfaces.*;
import App.Utility.Inventory;
import App.Utility.Menu.BasicMenu;
import App.Utility.Menu.Menu;
import App.Utility.Menu.Menus.Dynamic.AdventureMenu;

import java.util.List;

import static App.Utility.Generic.Input.intChoice;

public class CollectMenu extends BasicMenu implements ExitableMenu, RequiresPlayer {

    public CollectMenu(Data data, Player player) {
        super(data, player);
        addOptions(data.getCollectibles());
    }

    @Override public Menu choice() {
        while (true) {
            Integer choice = intChoice();
            if (choice == null || choice < 0 || choice > options.size()) {
                System.out.println("Invalid input. Please enter a valid number.");
                continue;
            }
            return action(choice);
        }
    }
    @Override protected Menu action(int choice) {
        if (choice == 0) { return new AdventureMenu(data, player); }
        Inventory inventory = player.getInventory();
        List<String> items = inventory.getItems();
        String collectible = options.get(choice - 1);
        if(items.add(collectible)) {
            data.getCollectibles().remove(collectible);
            System.out.println("Collected the " + collectible);
            return new AdventureMenu(data, player);
        };
        return this;
    }

}
