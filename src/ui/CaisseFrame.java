package ui;

import javax.swing.*;

public class CaisseFrame extends JFrame {
    public CaisseFrame() {

        setTitle("Caisse");
        setSize(700, 500);
        setLocationRelativeTo(null);

        add(new JLabel(
                "État de la Caisse",
                SwingConstants.CENTER));

        setVisible(true);
    }
}
