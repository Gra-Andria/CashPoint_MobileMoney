package ui;

import javax.swing.*;

public class HistoriqueFrame extends JFrame {
    public HistoriqueFrame() {

        setTitle("Historique");
        setSize(700, 500);
        setLocationRelativeTo(null);

        add(new JLabel(
                "Historique des Transactions",
                SwingConstants.CENTER));

        setVisible(true);
    }
}
