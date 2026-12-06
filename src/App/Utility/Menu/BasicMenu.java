package App.Utility.Menu;

import App.Data;
import App.Player;
import App.Utility.Dynamics.BasicOptions;
import App.Utility.Interfaces.Options;
import App.Utility.Interfaces.RequiresPlayer;

import java.util.List;

import static App.Utility.Generic.Validate.assertPlayer;

public abstract class BasicMenu extends Menu {

    protected final BasicOptions options;

    protected BasicMenu(Data data, Player player) {
        super(data, player);
        assertPlayer(this, player);
        this.options = new BasicOptions();
    }

    protected void addOptions(BasicOptions options) {
        this.options.clear();
        this.options.addAll(options);
    }
    @Override public BasicOptions getOptions() { return options; }
    @Override public void printOptions() {
        BasicOptions options = getOptions();
        for (int i = 0; i < options.size(); i++) {
            String prefix = (i + 1) + " - ";
            System.out.println(prefix + options.get(i));
        }
    }

}
