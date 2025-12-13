package it.unibo.es3;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/**
 * An implementation of the logic controller.
 */
public final class LogicsImpl implements Logic {

    private static final int START_POINTS = 3;
    private final List<String> spots = new ArrayList<>();
    private final List<Pair<Integer, Integer>> filled = new ArrayList<>();
    private final int size;

    /**
     * Creates a controller to handle the core of the program.
     * 
     * @param size the size of the board.
     */
    @SuppressFBWarnings(
        value = "DMI_RANDOM_USED_ONLY_ONCE",
        justification = "Needed behavior requires potential single-use random variable."
    )
    public LogicsImpl(final int size) {
        this.size = size;
        final Random rng = new Random(System.currentTimeMillis());
        for (int i = 0; i < size * size; i++) {
            spots.add(" ");
        }
        for (int i = 0; i < START_POINTS; i++) {
            final int next = rng.nextInt(size * size);
            if (" ".equals(spots.get(next))) {
                spots.set(next, "*");
                filled.add(new Pair<>(next % size, next / size));
            } else {
                i--;
            }
        }
    }

    @Override
    public String show(final Pair<Integer, Integer> pos) {
        return spots.get(pos.y() * this.size + pos.x());
    }

    @Override
    public void expand() {
        final List<Pair<Integer, Integer>> newadd = new ArrayList<>();
        for (final Pair<Integer, Integer> pos : filled) {
            for (int i = Math.max(pos.x() - 1, 0); i <= Math.min(pos.x() + 1, size - 1); i++) {
                for (int j = Math.max(pos.y() - 1, 0); j <= Math.min(pos.y() + 1, size - 1); j++) {
                    if (" ".equals(spots.get(j * size + i))) {
                        newadd.add(new Pair<>(i, j));
                        spots.set(j * size + i, "*");
                    }
                }
            }
       }
       filled.addAll(newadd);
    }

    @Override
    public boolean canExit() {
        return spots.indexOf(" ") == -1;
    }

}
