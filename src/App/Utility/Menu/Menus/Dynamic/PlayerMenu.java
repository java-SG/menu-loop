package App.Utility.Menu.Menus.Dynamic;

import App.Data;
import App.Player;
import App.Utility.Dynamics.*;
import App.Utility.Interfaces.*;
import App.Utility.Inventory;
import App.Utility.Menu.*;

public class PlayerMenu extends DynamicMenu implements ExitableMenu, RequiresPlayer {

    private class PlayerMethods implements MethodsAsOptions {
        public DynamicReturnType equipment(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                result.put(true, null);
                return result;
            }

            System.out.println("Opening EquipmentMenu");
            return dynamicMethod.values().iterator().next();
        }
        public DynamicReturnType inventory(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                result.put(true, null);
                return result;
            }
            System.out.println("Player inventory: " + player.getInventory().getItems());
            return dynamicMethod.values().iterator().next();
        }
        public DynamicReturnType statusCheck(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                result.put(true, null);
                return result;
            }

            System.out.println("Displaying player status overview");
            return dynamicMethod.values().iterator().next();
        }
        public DynamicReturnType quests(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                result.put(true, null);
                return result;
            }

            System.out.println("Opening QuestMenu");
            return dynamicMethod.values().iterator().next();
        }
        public DynamicReturnType eat(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                result.put(true, null);
                return result;
            }

            System.out.println("Eating");
            return dynamicMethod.values().iterator().next();
        }
        public DynamicReturnType drink(DynamicMethod dynamicMethod) {
            if (dynamicMethod.containsKey(null)) {
                DynamicReturnType result = new DynamicReturnType();
                result.put(true, null);
                return result;
            }

            System.out.println("Drinking");
            return dynamicMethod.values().iterator().next();
        }
    }

    public PlayerMenu(Data data, Player player) {
        super(data, player);
    }

    @Override protected MethodsAsOptions createMethodOptions() {
        return new PlayerMethods();
    }
    @Override protected Menu action(int choice) {
        if (choice == 0) {
            return new AdventureMenu(data, player);
        }
        return invokeMethod(choice);
    }

}