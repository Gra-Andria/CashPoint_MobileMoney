package ui;

import javax.swing.*;

public class RetraitFrame extends JFrame {
    public RetraitFrame() {

        setTitle("Retrait");
        setSize(700, 500);
        setLocationRelativeTo(null);

        add(new JLabel(
                "Écran Retrait",
                SwingConstants.CENTER));

        setVisible(true);
    }
}
