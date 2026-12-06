package App.Utility.Menu;

import App.Data;
import App.Player;
import App.Utility.Dynamics.DynamicMethod;
import App.Utility.Dynamics.DynamicOptions;
import App.Utility.Dynamics.DynamicReturnType;
import App.Utility.Interfaces.MethodsAsOptions;
import App.Utility.Interfaces.RequiresPlayer;

import java.lang.reflect.Method;

import static App.Utility.Generic.Formatting.methodNameToOptionString;
import static App.Utility.Generic.Input.intChoice;
import static App.Utility.Generic.Validate.assertPlayer;

public abstract class DynamicMenu extends Menu {

    protected final DynamicOptions options;
    protected final MethodsAsOptions methodOptions;
    protected final Method[] methods;

    protected DynamicMenu(Data data, Player player) {
        super(data, player);
        /* Currently this check will throw an exception resulting in the program to end, add more logic later for handling */
        assertPlayer(this, player);
        this.options = new DynamicOptions();
        this.methodOptions = createMethodOptions();
        this.methods = methodOptions.getClass().getDeclaredMethods();
        refreshMenu();
    }

    @Override public DynamicOptions getOptions() { return options; }
    protected abstract MethodsAsOptions createMethodOptions();

    @Override public Menu choice() {
        while (true) {
            Integer choice = intChoice();
            if (choice == null || choice < 0 || (choice != 0 && !options.containsKey(choice))) {
                System.out.println("Invalid input. Please enter a valid number.");
                continue;
            }
            return action(choice);
        }
    }
    @Override protected Menu action(int choice) { return invokeMethod(choice); }
    protected Menu invokeMethod(int choice) {
        DynamicMethod option = options.get(choice);
        if (option == null) { return this; }
        Method method = option.keySet().iterator().next();
        try {
            DynamicReturnType result = (DynamicReturnType) method.invoke(methodOptions, option);
            if (result == null) {
                return this; }
            if (result.get(true) != null) {
                return result.get(true); }
            Menu nextMenu = result.get(null);
            return nextMenu != null ? nextMenu : this;
        } catch (Exception exception) {
            exception.printStackTrace();
            System.out.println("Method invocation failed, returning to the " + name.toLowerCase() + " menu.");
            return this;
        }
    }
    public void refreshMenu() {
        options.refreshDynamicOptions(this, methodOptions, methods);
    }
    @Override public void printOptions() {
        DynamicOptions options = getOptions();
        for (int i = 1; i <= options.size(); i++) {
            for (Method key : options.get(i).keySet()) {
                printMethodsAsOptions(i, key.getName());
            }
        }
    }
    private static void printMethodsAsOptions(int index, String name) {
        String option = methodNameToOptionString(name);
        System.out.println(index + " - " + option);
    }

}
