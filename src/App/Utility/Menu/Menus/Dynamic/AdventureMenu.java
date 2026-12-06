package App.Utility.Menu.Menus.Dynamic;

import App.Data;
import App.Player;
import App.Utility.Dynamics.*;
import App.Utility.Interfaces.*;
import App.Utility.Menu.*;
import App.Utility.Menu.Menus.Basic.CollectMenu;

public class AdventureMenu extends DynamicMenu implements ExitableMenu, RequiresPlayer, CanLogout {

    private class AdventureMethods implements MethodsAsOptions {
        public DynamicReturnType inventory(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                result.put(true, null);
                return result;
            }
            System.out.println("Player inventory: " + player.getInventory().getItems());
            return dynamicMethod.values().iterator().next();
        }
        public DynamicReturnType travel(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                result.put(true, null);
                return result;
            }
            DynamicReturnType result = new DynamicReturnType();
            result.put(null, new TravelMenu(data, player));
            return result;
        }
        public DynamicReturnType lookAround(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                if (!data.getCollectibles().isEmpty()) {
                    result.put(true, new CollectMenu(data, player));
                } else { result.put(false, null); }
                return result;
            }
            return dynamicMethod.values().iterator().next();
        }
        public DynamicReturnType playerMenu(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                result.put(true, new PlayerMenu(data, player));
                return result;
            }
            System.out.println("Opening player menu");
            return dynamicMethod.values().iterator().next();
        }
    }

    public AdventureMenu(Data data, Player player) {
        super(data, player);
    }

    @Override protected MethodsAsOptions createMethodOptions() { return new AdventureMethods(); }
    @Override protected Menu action(int choice) {
        if (choice == 0) { return new MainMenu(data); }
        return invokeMethod(choice);
    }

}
