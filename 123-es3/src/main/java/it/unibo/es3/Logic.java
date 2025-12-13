package it.unibo.es3;

public interface Logic {

    String show(Pair<Integer, Integer> pos);
    
    void expand();

    boolean canExit();

}
