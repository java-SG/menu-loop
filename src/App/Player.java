package App;

import App.Utility.Interfaces.InventoryOwner;
import App.Utility.Inventory;

public class Player implements InventoryOwner {

    private final String name;
    private final Inventory inventory;

    public Player(String name) {
        this.name = name;
        this.inventory = new Inventory();
    }

    public String getName() { return name; }
    @Override public Inventory getInventory() { return inventory; }

}