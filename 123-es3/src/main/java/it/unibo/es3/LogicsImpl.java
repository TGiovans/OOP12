package it.unibo.es3;

import java.security.AllPermission;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class LogicsImpl implements Logic {

    private static final int START_POINTS = 3;
    private final List<String> spots = new ArrayList<>();
    private final List<Pair<Integer, Integer>> filled = new ArrayList<>();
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
                filled.add(new Pair<Integer,Integer>(next % size, next / size));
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
        final List<Pair<Integer, Integer>> newadd = new ArrayList<>();
        System.out.println(filled.toString());
        for (Pair<Integer, Integer> pos : filled) {
            for (int i = Math.max(pos.x() - 1, 0); i <= Math.min(pos.x() + 1, size - 1); i++) {
                for (int j = Math.max(pos.y() - 1, 0); j <= Math.min(pos.y() + 1, size - 1); j++) {
                    if (spots.get(j * size + i).equals(" ")) {
                        newadd.add(new Pair<Integer, Integer>(i, j));
                        spots.set(j * size + i,"*");
                    }
                }
            }
       }
       filled.addAll(newadd);
    }

    @Override
    public boolean canExit() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'canExit'");
    }

}
