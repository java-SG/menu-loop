package App.Utility.Menu.Menus.Dynamic;

import App.Data;
import App.Player;
import App.Utility.Dynamics.*;
import App.Utility.Interfaces.*;
import App.Utility.Menu.*;

import java.util.List;

import static App.Utility.Generic.Input.*;
import static App.Utility.Generic.Output.printExit;
import static App.Utility.Generic.Output.printList;
import static App.Utility.Generic.Validate.inputMissmatch;

public class MainMenu extends DynamicMenu implements ExitableMenu {

    private class MainMethods implements MethodsAsOptions {
        public DynamicReturnType createPlayer(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType returndata = new DynamicReturnType();
                returndata.put(true, null);
                return returndata;
            }
            int maxLength = 16;
            String player;
            do {
                System.out.println("Enter a player name:");
                player = inputString(maxLength);
                if (player.equalsIgnoreCase(ExitableMenu.EXIT)) {
                    DynamicReturnType result = new DynamicReturnType();
                    result.put(null, null);
                    return result;
                }
                if (player.isEmpty()) {
                    System.out.println("Player name cannot be empty.");
                    continue;
                }
                if (!data.addPlayer(player)) {
                    System.out.println("A player with that name already exists.");
                    continue;
                }
                System.out.println("Player added successfully.");
                DynamicReturnType result = new DynamicReturnType();
                result.put(null, null);
                return result;
            } while (true);
        }
        public DynamicReturnType selectPlayer(DynamicMethod dynamicMethod) {
            /* Initial validation if method should be active */
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType returndata = new DynamicReturnType();
                returndata.put(!data.getPlayers().isEmpty(), null);
                return returndata;
            }
            /* Core method functionality */
            List<Player> players = data.getPlayers();
            System.out.println("Select which player to play as:");
            printList(data.getPlayerNames());
            printExit(null);
            int index = inputIndex(players.size());
            if (index < 0) {
                return dynamicMethod.get(null);
            }
            Player selectedPlayer = players.get(index);
            if (selectedPlayer != null) {
                DynamicReturnType returndata = new DynamicReturnType();
                returndata.put(null, new AdventureMenu(data, selectedPlayer));
                return returndata;
            } else { return dynamicMethod.get(null); }
        }
        public DynamicReturnType deletePlayer(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType returndata = new DynamicReturnType();
                returndata.put(!data.getPlayers().isEmpty(), null);
                return returndata;
            }
            List<Player> players = data.getPlayers();
            if (players.isEmpty()) {
                System.out.println("There are no players to delete.");
                return dynamicMethod.get(null);
            }
            System.out.println("Which player to delete?\nSelect one, then write the full name:");
            printList(players);
            printExit(null);
            int index = inputIndex(players.size());
            if (index < 0) {
                return dynamicMethod.get(null);
            }
            Player selected = players.get(index);
            System.out.println("Now write the full player name: " + selected);
            String response;
            do {
                response = scanner.nextLine();
                if (response.equalsIgnoreCase(ExitableMenu.EXIT)) {
                    return dynamicMethod.get(null);
                }
            } while (inputMissmatch(response, selected.getName()));
            if (data.removePlayer(response)) {
                System.out.println("Player was removed successfully.");
            }
            return dynamicMethod.get(null);
        }
    }

    public MainMenu(Data data) {
        super(data, null);
    }

    @Override protected MethodsAsOptions createMethodOptions() {
        return new MainMethods();
    }
    @Override protected Menu action(int choice) {
        if (choice == 0) { return null; }
        return invokeMethod(choice);
    }

}
