package it.unibo.es1;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of the Logics interface.
 */
public class LogicsImpl implements Logics {

    private final List<Slot> slots;
    private final int size;

    /**
     * Constructor.
     *
     * @param size the size of the logics
     */
    public LogicsImpl(final int size) {
        this.size = size;
        this.slots = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            this.slots.add(new Slot());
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
    public List<Integer> values() {
        final List<Integer> out = new ArrayList<>();
        slots.forEach(b -> out.add(b.getAmount()));
        return out;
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
    public int hit(final int elem) {
        return slots.get(elem).hit();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String result() {
        String out = "<<";
        for (final Slot s : this.slots) {
            out = out.concat(s.getAmount() + ((slots.indexOf(s) < slots.size() - 1) ? "|" : ""));
        }
        out = out.concat(">>");
        return out;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean toQuit() {
        int tmp = 0;
        for (final Slot s : slots) {
            if (slots.indexOf(s) == 0) {
                tmp = s.getAmount();
            } else if (s.getAmount() != tmp) {
                return false;
            }
        }
        return true;
    }

    private final class Slot {
        private int amount;
        private boolean on;

        private Slot() {
            this.amount = 0;
            this.on = true;
        }

        private int getAmount() {
            return this.amount;
        }

        private boolean isOn() {
            return this.on;
        }

        private int hit() {
            this.amount++;
            if (this.amount == size) {
                this.on = false;
            }
            return this.amount;
        }

    }
}
