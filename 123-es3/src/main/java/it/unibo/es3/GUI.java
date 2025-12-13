package it.unibo.es3;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.Serial;
import java.util.ArrayList;
import java.util.List;

/**
 * GUI for the game.
 */
public final class GUI extends JFrame {

    @Serial
    private static final long serialVersionUID = 1L;
    private final List<JButton> cells = new ArrayList<>();
    private final transient Logic logics;

    /**
     * Constructor.
     *
     * @param width the size of the grid
     */
    public GUI(final int width) {
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.logics = new LogicsImpl(width);
        // Create a panel with a grid layout
        this.setLayout(new BorderLayout());
        final JPanel panel = new JPanel(new GridLayout(width, width));
        this.getContentPane().add(panel, BorderLayout.CENTER);
        // Create buttons and add them to the panel
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < width; j++) {
                final var pos = new Pair<>(j, i);
                final JButton button = new JButton(logics.show(pos));
                this.cells.add(button);
                panel.add(button);
            }
        }
        final JButton advanceButton = new JButton(">");
        advanceButton.addActionListener(e -> {
            this.logics.expand();
            for (int i = 0; i < width; i++) {
                for (int j = 0; j < width; j++) {
                    final var pos = new Pair<>(j, i);
                    cells.get(pos.x() + pos.y() * width).setText(logics.show(pos));
                }
            }
            if (this.logics.canExit()) {
                dispose();
            } 
        });
        this.getContentPane().add(advanceButton, BorderLayout.SOUTH);
        pack();
        this.setVisible(true);
    }
}
