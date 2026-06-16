package ui;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {

    public Dashboard() {

        setTitle("Dashboard - Cash Point");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initComponents();

        setVisible(true);
    }

    private void initComponents() {

        JPanel panel = new JPanel(
                new GridLayout(2, 3, 20, 20));

        panel.setBorder(
                BorderFactory.createEmptyBorder(
                        40, 40, 40, 40));

        JButton btnClients =
                new JButton("Clients");

        JButton btnDepot =
                new JButton("Dépôt");

        JButton btnRetrait =
                new JButton("Retrait");

        JButton btnHistorique =
                new JButton("Historique");

        JButton btnCaisse =
                new JButton("Caisse");

        JButton btnDeconnexion =
                new JButton("Déconnexion");

        panel.add(btnClients);
        panel.add(btnDepot);
        panel.add(btnRetrait);
        panel.add(btnHistorique);
        panel.add(btnCaisse);
        panel.add(btnDeconnexion);

        add(panel);

        btnClients.addActionListener(
                e -> new ClientFrame());

        btnDepot.addActionListener(
                e -> new DepotFrame());

        btnRetrait.addActionListener(
                e -> new RetraitFrame());

        btnHistorique.addActionListener(
                e -> new HistoriqueFrame());

        btnCaisse.addActionListener(
                e -> new CaisseFrame());

        btnDeconnexion.addActionListener(e -> {

            int choix = JOptionPane.showConfirmDialog(
                    this,
                    "Voulez-vous vous déconnecter ?",
                    "Confirmation",
                    JOptionPane.YES_NO_OPTION
            );

            if (choix == JOptionPane.YES_OPTION) {

                new Login();

                dispose();
            }
        });
    }
}