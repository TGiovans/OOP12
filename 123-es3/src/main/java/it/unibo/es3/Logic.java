package it.unibo.es3;

/**
 * Interface for a logic controller of the given GUI.
 */
public interface Logic {

    /**
     * This method checks whether the cell is empty or not.
     * 
     * @param pos the position of the cell to show
     * 
     * @return the string it is supposed to show (" " if empty, "*" if full)
     */
    String show(Pair<Integer, Integer> pos);

    /**
     * Does an expansion of all filled cells.
     */
    void expand();

    /**
     * Checks whether the program is ready to exit or not.
     * 
     * @return a boolean indicating if the exit condition is reached.
     */
    boolean canExit();

}
