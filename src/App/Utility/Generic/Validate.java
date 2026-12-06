package App.Utility.Generic;

import App.Player;
import App.Utility.Dynamics.DynamicMethod;
import App.Utility.Dynamics.DynamicReturnType;
import App.Utility.Interfaces.MethodsAsOptions;
import App.Utility.Interfaces.RequiresPlayer;
import App.Utility.Menu.Menu;

import java.lang.reflect.Method;

public class Validate {

    public static boolean inputMissmatch(String response, String selected) {
        if (response.equals(selected)) {
            return false;
        } else {
            /*
            "Player" can later be replaced with a generic class check on the selected,
            when it is no longer just a String
            */
            System.out.println("Player name did not match, please try again:");
            return true;
        }
    }
    public static Boolean testMethod(
            Method method,
            DynamicMethod dynamicMethod,
            DynamicReturnType dynamicReturnType,
            MethodsAsOptions options
    ) {
        try {
            dynamicMethod.put(null, dynamicReturnType);
            method.setAccessible(true);
            DynamicReturnType result = (DynamicReturnType) method.invoke(options, dynamicMethod);
            if (result == null || result.isEmpty()) {
                return null;
            }
            Boolean key = result.keySet().iterator().next();
            dynamicReturnType.put(key, result.get(key));
            return key;
        } catch (Exception exception) {
            exception.printStackTrace();
            System.out.println(exception.getMessage());
            return null;
        }
    }

    static boolean validChoice(Integer choice, int limit) {
        if (choice == null) {
            System.out.println("Invalid input. Enter a number.");
            return false;
        } else if (choice < 0 || choice > limit) {
            System.out.println("Invalid choice, number is out of bounds.");
            return false;
        } else { return true; }
    }
    public static boolean verifyMethod(Method method) {
        return
                method.getParameterCount() != 1
                        ||
                        method.getParameterTypes()[0] != DynamicMethod.class
                        ||
                        method.getReturnType() != DynamicReturnType.class;
    }
    public static void assertPlayer(Menu menu, Player player) {
        if (menu instanceof RequiresPlayer) { ((RequiresPlayer) menu).requiresPlayer(player); }
    }

}
