package App.Utility.Menu.Menus;

import App.Data;
import App.Utility.Interfaces.ExitableMenu;
import App.Utility.Menu.Menu;

import java.util.List;

import static App.Utility.Generic.Input.*;
import static App.Utility.Generic.Output.*;
import static App.Utility.Generic.Validate.*;

public class MainMenu extends Menu implements ExitableMenu {

    private String player;

    public MainMenu(Data data) {
        super(data,true, null);
        options.add("Create Player");
        options.add("Select Player");
        options.add("Delete Player");
    }

    /* Menu implementation logic */
    @Override public Menu action(int choice) {
        switch (choice) {
            case 1: createPlayer(); break;
            case 2: return selectPlayer();
            case 3: deletePlayer(); break;
            case 0: return this;
        }
        return this;
    }

    /* Main menu functions */
    private void createPlayer() {
        int maxLength = 16;
        System.out.println("Enter a player name:");
        player = inputString(maxLength);
        if (player.equalsIgnoreCase(ExitableMenu.EXIT)) { return; }
        if (!player.isEmpty() && data.addPlayer(player)) {
            System.out.println("Player added successfully.");
        } else { createPlayer(); }
    }
    private Menu selectPlayer() {
        List<?> players = data.getPlayers();
        if (players.isEmpty()) {
            System.out.println("There are no players to select.");
            return this;
        }
        player = null;
        System.out.println("Select which player to play as:");
        printList(players);
        printExit();
        int index = inputIndex(players.size());
        if (index < 0) { return this; }
        player = data.getPlayers().get(index);
        if (player != null) {
            return new AdventureMenu(data, player);
        } else { return this; }
    }
    private void deletePlayer() {
        List<?> players = data.getPlayers();
        if (players.isEmpty()) {
            System.out.println("There are no players to delete.");
            return;
        }
        System.out.println("Which player to delete?\nSelect one, then write the full name:");
        printList(players);
        printExit();
        int index = inputIndex(players.size());
        if (index == -1) { return; /* Exit can happen here */ }
        String selected = data.getPlayers().get(index);
        System.out.println("Now write the full player name: " + selected);
        String response;
        do {
            response = scanner.nextLine();
            if (response.equalsIgnoreCase(ExitableMenu.EXIT)) { return; /* Exit can also happen here */ }
        } while (inputMissmatch(response, selected));
        if (data.removePlayer(response)) {
            System.out.println("Player was removed successfully.");
        }
    }

}
