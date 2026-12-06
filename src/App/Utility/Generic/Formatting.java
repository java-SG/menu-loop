package App.Utility.Generic;

import App.Utility.Menu.Menu;

public class Formatting {

    public static String menuTitle(Menu menu) {
        StringBuilder title = new StringBuilder();
        title.append("<----- { ");
        title.append(menu.getName().toUpperCase());
        title.append(" MENU");
        if (menu.getPlayer() != null) {
            title.append(" as " + menu.getPlayer().getName().toUpperCase());
        }
        title.append(" } ----->");
        return title.toString();
    }
    public static String methodNameToOptionString(String name) {
        StringBuilder option = new StringBuilder();
        int c = 0;
        for (char character : name.toCharArray()) {
            if (c++ == 0) { option.append(String.valueOf(character).toUpperCase()); continue; }
            if (String.valueOf(character).toUpperCase().equals(String.valueOf(character))) {
                option.append(" ").append(character);
            } else { option.append(character); }
        }
        return option.toString();
    }

}
