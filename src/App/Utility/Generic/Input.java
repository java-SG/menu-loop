package App.Utility.Generic;

import App.Utility.Interfaces.ExitableMenu;

import java.util.Scanner;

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

    public static boolean validChoice(Integer choice, int limit) {
        if (choice == null) {
            System.out.println("Invalid input. Enter a number.");
            return false;
        } else if (choice < 0 || choice > limit) {
            System.out.println("Invalid choice, number is out of bounds.");
            return false;
        } else { return true; }
    }

    /* Generic input for an int value */
    public static Integer intChoice() {
        String input = scanner.nextLine();
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            if (input.equalsIgnoreCase(ExitableMenu.EXIT)) {
                return 0;
            }
            return null;
        }
    }

}
