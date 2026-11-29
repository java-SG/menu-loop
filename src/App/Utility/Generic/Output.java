package App.Utility.Generic;

import App.Utility.Interfaces.ExitableMenu;
import App.Utility.Menu.Menu;

import java.util.List;

public class Output {

    private static void printMenuTitle(Menu menu) {
        StringBuilder msg = new StringBuilder();
        msg     .append("<----- { ")
                .append(menu.getName().toUpperCase())
                .append(" MENU")
                .append(menu.getPlayer() != null ? " as " + menu.getPlayer().toUpperCase() : "")
                .append(" } ----->");
        System.out.println(msg);
    }

    public static void printList(List<?> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + 1 + " - " + list.get(i));
        }
    }

    private static void printMenuOptions(Menu menu) {
        List<String> options = menu.getOptions();
        for (int i = 0; i < options.size(); i++) {
            String prefix = menu.getNumberedOptions() ? (i + 1) + " - " : " - ";
            System.out.println(prefix + options.get(i));
            if (i == options.size() - 1 && menu instanceof ExitableMenu) {
                printExit();
            }
        }
    }

    public static void printExit() {
        System.out.println(0 + " - " + ExitableMenu.EXIT);
    }

    public static void displayMenu(Menu menu) {
        printMenuTitle(menu);
        printMenuOptions(menu);
    }

}
