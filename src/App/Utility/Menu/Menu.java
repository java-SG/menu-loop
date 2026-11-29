package App.Utility.Menu;

import App.Data;
import App.Utility.Menu.Menus.MainMenu;

import java.util.ArrayList;
import java.util.List;

import static App.Utility.Generic.Input.intChoice;

public abstract class Menu {

    /* Instance fields */
    protected final Data data;
    protected final String name;
    protected final boolean numberedOptions;
    protected final List<String> options;
    protected final String player;

    /* Constructor */
    protected Menu(Data data, boolean numberedOptions, String player) {
        this.data = data;
        this.numberedOptions = numberedOptions;
        this.name = generateName();
        this.player = player;
        this.options = new ArrayList<>();
    }

    /* Getters */
    public String getName() { return name; }
    public boolean getNumberedOptions() { return numberedOptions; }
    public List<String> getOptions() { return options; }
    public String getPlayer() { return player; }

    /* Menu elder class generic functions */
    public final Menu choice() {
        Integer choice = intChoice();
        if (this instanceof MainMenu && choice == 0) { return null; }
        if (choice == null || choice < 0) {
            System.out.println("Invalid input. Please enter a valid number.");
            return this;
        }
        return action(choice);
    }
    protected abstract Menu action(int choice);
    private String generateName() {
        String name = getClass().getSimpleName().toUpperCase();
        String suffix = "MENU";
        if (name.endsWith(suffix)) {
            return name.substring(0,name.length()-suffix.length());
        } else { return name; }
        /* Returns a menu name without MENU suffix, if it has one */
    }

}
