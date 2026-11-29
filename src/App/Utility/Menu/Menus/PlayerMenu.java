package App.Utility.Menu.Menus;

import App.Data;
import App.Utility.Interfaces.ExitableMenu;
import App.Utility.Menu.Menu;
import App.Utility.Interfaces.RequiresPlayer;

public class PlayerMenu extends Menu implements ExitableMenu, RequiresPlayer {

    public PlayerMenu(Data data, String player) {
        super(data, true, player);
        requiresPlayer(player);
        options.add("Equipment");
        options.add("Status check");
        options.add("Quests");
        options.add("Eat"); /* Add optionally, when eating required */
        options.add("Drink"); /* Add optionally, when drinking required */
    }

    @Override
    protected Menu action(int choice) {
        switch (choice) {
            case 1: System.out.println("Opening EquipmentMenu"); break;
            case 2: System.out.println("Displaying player status overview"); break;
            case 3: System.out.println("Opening QuestMenu"); break;
            case 4: System.out.println("Eating"); break;
            case 5: System.out.println("Drinking"); break;
            case 0: return new AdventureMenu(data, player); /* Return Main Menu with argument world */
        }
        return this;
    }

}
