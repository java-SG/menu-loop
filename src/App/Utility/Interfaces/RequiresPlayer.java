package App.Utility.Interfaces;

import App.Player;
import App.Utility.Menu.Menus.Dynamic.MainMenu;

public interface RequiresPlayer {

    default void requiresPlayer(Player player) {
        if (player == null) {
            System.out.println("This menu requires a player.");
            /* Handle more logic here later */
        }
    }

}
