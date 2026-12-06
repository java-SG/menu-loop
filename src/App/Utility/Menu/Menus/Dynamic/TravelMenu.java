package App.Utility.Menu.Menus.Dynamic;

import App.Data;
import App.Player;
import App.Utility.Dynamics.*;
import App.Utility.Interfaces.*;
import App.Utility.Menu.*;

public class TravelMenu extends DynamicMenu implements ExitableMenu, RequiresPlayer {

    private class TravelMethods implements MethodsAsOptions {
        public DynamicReturnType travelEast(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                result.put(true, null);
                return result;
            }
            System.out.println("Traveling East");
            return dynamicMethod.values().iterator().next();
        }
        public DynamicReturnType travelWest(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                result.put(true, null);
                return result;
            }
            System.out.println("Traveling West");
            return dynamicMethod.values().iterator().next();
        }
        public DynamicReturnType travelSouth(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                result.put(false, null);
                return result;
            }
            System.out.println("Traveling South");
            return dynamicMethod.values().iterator().next();
        }
        public DynamicReturnType openMap(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                result.put(true, null);
                return result;
            }
            System.out.println("Opening map");
            return dynamicMethod.values().iterator().next();
        }
    }

    public TravelMenu(Data data, Player player) {
        super(data, player);
    }

    @Override protected MethodsAsOptions createMethodOptions() { return new TravelMethods(); }
    @Override public Menu action(int choice) {
        /* todo:
            Perhaps adjust the default/exit return to return a dynamic menu instead of a static one,
            but this works fine for now, it just cements in the branching structure
            rather than keep the menu's fully fluid
        */
        if (choice == 0) { return new AdventureMenu(data, player); }
        return invokeMethod(choice);
    }

}
