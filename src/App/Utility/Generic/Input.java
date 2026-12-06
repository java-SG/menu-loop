package App.Utility.Generic;

import App.Utility.Interfaces.ExitableMenu;

import java.util.Scanner;

import static App.Utility.Generic.Validate.validChoice;

public class Input {

    public static Scanner scanner = new Scanner(System.in);

    /* Currently just for create player name input */
    public static String inputString(int maxLength) {
        String input;
        do {
            input = scanner.nextLine();
        } while (input.length() > maxLength);
        return input;
    }

    /* Generic input function for selecting an option from an indexed list */
    public static Integer inputIndex(int listSize) {
        Integer choice;
        do {
            choice = intChoice();
        } while (!validChoice(choice, listSize));
        return choice - 1;
    }

    /* Generic input for an int value */
    public static Integer intChoice() {
        String input = scanner.nextLine();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            /* todo:
            * Adapt this to accept whichever type of exit option the menu should provide only,
            * currently only statically accepting exit, even when the exit option is "Logout".
            * */
            if (input.equalsIgnoreCase(ExitableMenu.EXIT)) {
                return 0;
            }
            return null;
        }
    }

}
