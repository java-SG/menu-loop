package App.Utility.Menu;

import App.Data;
import App.Player;
import App.Utility.Interfaces.Options;

public abstract class Menu {

    /* Instance fields */
    protected final Data data;
    protected final String name;
    protected final Player player;

    /* Constructor */
    protected Menu(Data data, Player player) {
        this.data = data;
        this.name = generateName();
        this.player = player;
    }

    /* Getters */
    public String getName() { return name; }
    private String generateName() {
        String name = getClass().getSimpleName().toUpperCase();
        String suffix = "MENU";
        if (name.endsWith(suffix)) {
            return name.substring(0,name.length()-suffix.length());
        } else { return name; }
        /* Returns a menu name without MENU suffix, if it has one */
    }
    public Player getPlayer() { return player; }

    /* Menu elder class generic functions */
    public abstract Options getOptions();
    public abstract void printOptions();
    public abstract Menu choice();
    protected abstract Menu action(int choice);

}
