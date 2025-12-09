package it.unibo.es2;

import java.util.List;

/**
 * Interface defining the logic for a grid based application.
 */
public interface Logics {

    /**
     * The square size.
     *
     * @return the square size
     */
    int size();

    /**
     * The enabled/disabled states of each position.
     *
     * @return ordered booleans stating whether a box is on
     */
    List<Boolean> enabledStates();

    /**
     * Change the status of a box.
     *
     * @param elem the box to de/activate
     * 
     * @return the String connected to the current state of the box
     * 
     */
    String hit(int elem);

    /**
     * True if it is time to quit (i.e., a row or column is fully active).
     *
     * @return whether it is time to quit
     */
    boolean toQuit();
}
