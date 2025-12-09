package it.unibo.es2;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of the Logics interface.
 */
public class LogicsImpl implements Logics {

    private final List<Box> slots;
    private final int size;

    /**
     * Constructor.
     *
     * @param size the size of the logics
     */
    public LogicsImpl(final int size) {
        this.size = size;
        this.slots = new ArrayList<>();
        for (int i = 0; i < size*size; i++) {
            this.slots.add(new Box());
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int size() {
        return this.size;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Boolean> enabledStates() {
        final List<Boolean> out = new ArrayList<>();
        slots.forEach(b -> out.add(b.isOn()));
        return out;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String hit(final int elem) {
        return (slots.get(elem).hit()) ? "*" : " ";
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String result() {
        String out = "";
        return out;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean toQuit() {
        int inRow = 0;
        for (int i = 0; i < size; i++) {
            for (int j = i; j < size * size; j += size) {
                if (slots.get(j).isOn()) {
                    inRow++;
                }
            }
            if (inRow == size) {
                return true;
            } else {
                inRow = 0;
            }
        }
        for (int i = 0; i < size * size; i += size) {
            for (int j = i; j - i < size; j++) {
                if (slots.get(j).isOn()) {
                    inRow++;
                }
            }
            if (inRow == size) {
                return true;
            } else {
                inRow = 0;
            }
        }
        return false;
    }

    private final class Box {
        private boolean on;

        private Box() {
            this.on = false;
        }

        private boolean isOn() {
            return this.on;
        }

        private boolean hit() {
           this.on = !this.on;
           return this.on;
        }

    }
}
