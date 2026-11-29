package App;

import App.Utility.Interfaces.ExitableMenu;

import java.util.ArrayList;
import java.util.List;

public class Data {

    private final List<String> players;

    public Data() {
        this.players = new ArrayList<>();
    }

    public List<String> getPlayers() { return players; }

    private final static List<String> forbiddenNames = List.of(
        ExitableMenu.EXIT,
        "Admin"
    );

    /* None-generic methods that can be generic later as something like add/removeWorldObject */
    /* Add player method, with additional violation checks, existing players etc */
    public boolean addPlayer(String player) {
        if (forbiddenNames.contains(player)) {
            System.out.println("This name is forbidden.");
            return false;
        }
        if (player == null || player.trim().isEmpty()) {
            System.out.println("Player name cannot be null or empty.");
            return false;
        }
        if (player.length() <= 3) {
            System.out.println("Player name is too short, minimum 4 characters");
            return false;
        }
        if (players.contains(player)) {
            System.out.println("This player name is already taken.");
            return false;
        }
        players.add(player);
        return true;
    }

    /* Remove player */
    public boolean removePlayer(String player) {
        if (forbiddenNames.contains(player)) {
            System.out.println("This player cannot be removed.");
            return false;
        }
        if (getPlayers().contains(player)) {
            players.remove(player);
            return true;
        } else {
            System.out.println("Could not remove player.");
            return false;
        }
    }
}
