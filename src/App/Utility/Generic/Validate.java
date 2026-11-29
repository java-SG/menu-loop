package App.Utility.Generic;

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

}
