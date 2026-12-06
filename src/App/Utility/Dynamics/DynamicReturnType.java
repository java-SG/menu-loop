package App.Utility.Dynamics;

import App.Utility.Menu.Menu;
import java.util.HashMap;

public class DynamicReturnType extends HashMap<Boolean, Menu> {

    /* Force only 1 entry can exist */
    @Override public Menu put(Boolean key, Menu value) {
        clear();
        return super.put(key, value);
    }

}
