package App.Utility.Interfaces;

public interface RequiresPlayer {

    String getName();

    default void requiresPlayer(String player) {
        if (player == null) {
            throw new IllegalStateException(getName() + " menu requires a player.");
        }
    }

}
