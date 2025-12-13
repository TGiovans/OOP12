package it.unibo.es3;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LogicsImpl implements Logic {

    private static final int START_POINTS = 3;
    private final List<String> spots = new ArrayList<>();
    private final int size;

    public LogicsImpl(final int size) {
        this.size = size;
        final Random rng = new Random(System.currentTimeMillis());
        for (int i = 0; i < size * size; i++) {
            spots.add(" ");
        }
        for (int i = 0; i < START_POINTS; i++) {
            int next = rng.nextInt(size * size);
            if (spots.get(next).equals(" ")) {
                spots.set(next, "*");
            } else {
                i--;
            }
        }
    }

    @Override
    public String show(Pair<Integer, Integer> pos) {
        return spots.get(pos.y() * this.size + pos.x());
    }

    @Override
    public void expand() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'expand'");
    }

    @Override
    public boolean canExit() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'canExit'");
    }

}
