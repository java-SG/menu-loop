import App.Data;
import App.Utility.Menu.Menu;
import App.Utility.Menu.Menus.Dynamic.MainMenu;

import static App.Utility.Generic.Output.displayMenu;

public class Main {

    static boolean game = true;

    public static void main(String[] args) {

        /*
        Data could be something like a player-list,
        or a world object for example, something to mutate an object of.
        Or to be replaced with database calls.

        In this example, it will contain:
        - List<String> players;
        */
        Data data = new Data();
        Menu menu = new MainMenu(data);

        /*
        Life cycle of the game is defined by which Menu is active,
        until no Menu is active.
        */
        while (game) {
            /* <----- Main Menu / Start Game -----> */
            displayMenu(menu);          /* Display menu with its options */
            menu = manageGame(menu);    /* Manages game state and update menu */
        }

    }

    private static Menu manageGame(Menu menu) {
        menu = menu.choice();                   /* Initiate input for new, same or previous menu */
        if (menu == null) { game = false; }     /* End game loop */
        return menu;
    }

}
