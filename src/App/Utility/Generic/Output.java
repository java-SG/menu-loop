package App.Utility.Generic;

import App.Utility.Interfaces.*;
import App.Utility.Menu.*;
import App.Utility.Menu.Menus.Dynamic.AdventureMenu;
import App.Utility.Menu.Menus.Dynamic.MainMenu;

import java.util.List;

import static App.Utility.Generic.Formatting.*;

public class Output {

    private static void printMenuTitle(Menu menu) {
        String title = menuTitle(menu);
        System.out.println(title);
    }
    public static void printList(List<?> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + 1 + " - " + list.get(i));
        }
    }
    private static void printMenuOptions(Menu menu) {
        menu.printOptions();
        if (menu instanceof ExitableMenu) { printExit(menu); }
    }
    public static void printExit(Menu menu) {
        StringBuilder exitOption = new StringBuilder();
        exitOption.append("0 - ");
        if (menu instanceof AdventureMenu) { /* todo: change to CanLogout when LOGOUT functionality built in better */
            exitOption.append(ExitableMenu.LOGOUT);
        } else if (menu instanceof MainMenu) {
            exitOption.append(ExitableMenu.EXIT_PROGRAM);
        } else { exitOption.append(ExitableMenu.EXIT); }
        System.out.println(exitOption);
    }
    public static void displayMenu(Menu menu) {
        if (menu instanceof DynamicMenu) {
            ((DynamicMenu) menu).refreshMenu();
        }
        printMenuTitle(menu);
        printMenuOptions(menu);
    }

}
