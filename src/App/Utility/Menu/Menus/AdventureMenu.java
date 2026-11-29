package App.Utility.Menu.Menus;

import App.Data;
import App.Utility.Interfaces.ExitableMenu;
import App.Utility.Menu.Menu;
import App.Utility.Interfaces.RequiresPlayer;


public class AdventureMenu extends Menu implements ExitableMenu, RequiresPlayer {

    public AdventureMenu(Data data, String player) {
        super(data, true, player);
        requiresPlayer(player);
        options.add("Inventory");
        options.add("Travel");
        options.add("Look around");
        options.add("Player menu");
    }

    @Override
    public Menu action(int choice) {
        switch (choice) {
            case 1: System.out.println("Opening InventoryMenu"); break;
            case 2: System.out.println("Opening TravelMenu"); break;
            case 3: System.out.println("Opening LocationMenu"); break;
            case 4: return new PlayerMenu(data, player);
            case 0: return new MainMenu(data); /* Return Main Menu with argument world */
        }
        return this;
    }

}
