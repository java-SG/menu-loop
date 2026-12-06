package App;

import App.Utility.Dynamics.BasicOptions;
import App.Utility.Interfaces.ExitableMenu;
import App.Utility.Inventory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Data {

    private final List<Player> players = new ArrayList<>();
    private final BasicOptions collectibles = new BasicOptions();
    {
        /* Just a dummy list of items to collect, to be sources from Locations, Chests, etc later */
        collectibles.addAll(Arrays.asList(
                "Bronze Sword",
                "Apple",
                "Banana",
                "Iron Shield"
        ));
    }

    public Data() {}

    public List<Player> getPlayers() { return players; }
    public BasicOptions getCollectibles() { return collectibles; }
    public List<String> getPlayerNames() {
        List<String> names = new ArrayList<>();
        for (Player player : getPlayers()) {
            names.add(player.getName());
        }
        return names;
    }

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
        players.add(new Player(player));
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
