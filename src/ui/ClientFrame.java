package ui;
import dao.ClientDAO;
import model.Client;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
public class ClientFrame extends JFrame {
    private JPanel mainPanel;
    private JTextField txtNom;
    private JTextField txtTelephone;
    private JButton btnModifier;
    private JButton btnAjouter;
    private JButton btnSupprimer;
    private JButton btnNouveau;
    private JTable tableClients;
    private DefaultTableModel model;
    private int idClientSelectionne = -1;

    public ClientFrame() {

        setTitle("Gestion des Clients");
        setContentPane(mainPanel);

        setSize(800, 500);
        setLocationRelativeTo(null);

        setVisible(true);

        chargerClients();
        initialiserEvenements();
    }

    private void chargerClients() {

        model = new DefaultTableModel(
                new Object[]{"ID", "Nom", "Téléphone"}, 0
        );

        ClientDAO dao = new ClientDAO();

        for (Client client : dao.getAll()) {

            model.addRow(new Object[]{
                    client.getId(),
                    client.getNom(),
                    client.getTelephone()
            });
        }

        tableClients.setModel(model);
    }
    private void initialiserEvenements() {

        /*
         * Ajouter
         */
        btnAjouter.addActionListener(e -> ajouterClient());

        /*
         * Modifier
         */
        btnModifier.addActionListener(e -> modifierClient());

        /*
         * Supprimer
         */
        btnSupprimer.addActionListener(e -> supprimerClient());

        /*
         * Nouveau
         */
        btnNouveau.addActionListener(e -> viderChamps());

        /*
         * Sélection tableau
         */
        tableClients.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()
                            && tableClients.getSelectedRow() != -1) {

                        int ligne =
                                tableClients.getSelectedRow();

                        idClientSelectionne =
                                Integer.parseInt(
                                        tableClients
                                                .getValueAt(ligne, 0)
                                                .toString());

                        txtNom.setText(
                                tableClients
                                        .getValueAt(ligne, 1)
                                        .toString());

                        txtTelephone.setText(
                                tableClients
                                        .getValueAt(ligne, 2)
                                        .toString());
                    }
                });
    }
    private void ajouterClient() {

        String nom = txtNom.getText().trim();
        String telephone = txtTelephone.getText().trim();

        if (nom.isEmpty() || telephone.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Veuillez remplir tous les champs."
            );

            return;
        }

        Client client = new Client(nom, telephone);

        ClientDAO dao = new ClientDAO();

        if (dao.ajouter(client)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Client ajouté."
            );

            viderChamps();
            chargerClients();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Erreur lors de l'ajout."
            );
        }
    }
    private void modifierClient() {

        if (idClientSelectionne == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Sélectionnez un client."
            );

            return;
        }

        Client client = new Client(
                idClientSelectionne,
                txtNom.getText().trim(),
                txtTelephone.getText().trim()
        );

        ClientDAO dao = new ClientDAO();

        if (dao.modifier(client)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Client modifié."
            );

            viderChamps();
            chargerClients();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Erreur lors de la modification."
            );
        }
    }
    private void supprimerClient() {

        if (idClientSelectionne == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Sélectionnez un client."
            );

            return;
        }

        int choix = JOptionPane.showConfirmDialog(
                this,
                "Supprimer ce client ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );

        if (choix == JOptionPane.YES_OPTION) {

            ClientDAO dao = new ClientDAO();

            if (dao.supprimer(idClientSelectionne)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Client supprimé."
                );

                viderChamps();
                chargerClients();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Impossible de supprimer."
                );
            }
        }
    }
    private void viderChamps() {

        txtNom.setText("");
        txtTelephone.setText("");

        idClientSelectionne = -1;

        tableClients.clearSelection();
    }
}
