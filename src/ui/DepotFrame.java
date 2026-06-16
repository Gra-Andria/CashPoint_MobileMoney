package ui;

import dao.TransactionDAO;
import dao.ClientDAO;
import model.Client;
import model.Transaction;
import session.Session;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DepotFrame extends JFrame{
    private JPanel mainPanel;
    private JTextField txtNomClient;
    private JTextField txtMontant;
    private JTextField txtBonus;
    private JTextField txtTelephone;
    private JButton btnRechercher;
    private JButton btnEffectuer;
    private JButton btnNouveau;
    private JLabel lblEspeces;
    private JLabel lblFloat;
    public DepotFrame(){
        setTitle("Dépôt Mobile Money");
        setContentPane(mainPanel);
        setSize(700,400);
        setLocationRelativeTo(null);
        setVisible(true);
        chargerCaisse();
        initialiserEvenements();
        System.out.println(
                genererReference()
        );
        verifierMontantEtFloat();
    }
    private void chargerCaisse(){
        TransactionDAO dao =new TransactionDAO();
        lblEspeces.setText(dao.getEspeces()+" Ar");
        lblFloat.setText((dao.getFloat()+ " Ar"));
    }
    private void initialiserEvenements() {

        btnRechercher.addActionListener(
                e -> rechercherClient()
        );

        btnNouveau.addActionListener(
                e -> viderChamps()
        );
        btnEffectuer.addActionListener(
                e -> effectuerDepot()
        );
        txtMontant.getDocument().addDocumentListener(
                new DocumentListener() {

                    @Override
                    public void insertUpdate(DocumentEvent e) {
                        calculerBonus();
                    }

                    @Override
                    public void removeUpdate(DocumentEvent e) {
                        calculerBonus();
                    }

                    @Override
                    public void changedUpdate(DocumentEvent e) {
                        calculerBonus();
                    }
                }
        );
    }
    private void calculerBonus() {

        String texteMontant =
                txtMontant.getText().trim();

        if (texteMontant.isEmpty()) {

            txtBonus.setText("");

            return;
        }

        try {

            double montant =
                    Double.parseDouble(texteMontant);

            double bonus;

            if (montant <= 0) {

                bonus = 0;

            } else if (montant <= 50000) {

                bonus = 100;

            } else if (montant <= 100000) {

                bonus = 300;

            } else if (montant <= 200000) {

                bonus = 500;

            } else {

                bonus = 1000;
            }

            txtBonus.setText(
                    String.valueOf(bonus)
            );

        } catch (NumberFormatException e) {

            txtBonus.setText("");
        }
    }
    private void rechercherClient() {

        String telephone =
                txtTelephone.getText().trim();

        if (telephone.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Veuillez saisir un numéro."
            );

            return;
        }

        ClientDAO dao = new ClientDAO();

        Client client =
                dao.rechercherParTelephone(telephone);

        if (client != null) {

            txtNomClient.setText(
                    client.getNom()
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Client trouvé."
            );

        } else {

            int choix =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Ce client n'existe pas.\n" +
                                    "Voulez-vous le créer ?",
                            "Nouveau client",
                            JOptionPane.YES_NO_OPTION
                    );

            if (choix == JOptionPane.YES_OPTION) {

                String nom =
                        JOptionPane.showInputDialog(
                                this,
                                "Entrez le nom du client :"
                        );

                if (nom != null &&
                        !nom.trim().isEmpty()) {

                    Client nouveau =
                            new Client(
                                    nom.trim(),
                                    telephone
                            );

                    if (dao.ajouter(nouveau)) {

                        txtNomClient.setText(nom);

                        JOptionPane.showMessageDialog(
                                this,
                                "Client créé."
                        );

                    } else {

                        JOptionPane.showMessageDialog(
                                this,
                                "Impossible de créer le client."
                        );
                    }

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Nom invalide."
                    );
                }
            }
        }
    }
    private void viderChamps() {

        txtTelephone.setText("");

        txtNomClient.setText("");

        txtMontant.setText("");

        txtBonus.setText("");
    }
    private String genererReference() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

        return "DEP-" +
                LocalDateTime.now().format(formatter);
    }
    private boolean verifierMontantEtFloat() {

        String texteMontant =
                txtMontant.getText().trim();

        if (texteMontant.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Veuillez saisir un montant."
            );

            return false;
        }

        try {

            double montant =
                    Double.parseDouble(texteMontant);

            if (montant <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Le montant doit être supérieur à 0."
                );

                return false;
            }

            TransactionDAO dao =
                    new TransactionDAO();

            double floatDisponible =
                    dao.getFloat();

            if (floatDisponible < montant) {

                JOptionPane.showMessageDialog(
                        this,
                        "Float insuffisant.\n" +
                                "Float disponible : "
                                + floatDisponible
                                + " Ar"
                );

                return false;
            }

            return true;

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Montant invalide."
            );

            return false;
        }
    }
    private void effectuerDepot() {

        if (!verifierMontantEtFloat()) {
            return;
        }

        String telephone =
                txtTelephone.getText().trim();

        if (telephone.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Veuillez rechercher un client."
            );

            return;
        }

        ClientDAO clientDAO =
                new ClientDAO();

        Client client =
                clientDAO.rechercherParTelephone(
                        telephone
                );

        if (client == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Client introuvable."
            );

            return;
        }

        double montant =
                Double.parseDouble(
                        txtMontant.getText().trim()
                );

        double bonus =
                Double.parseDouble(
                        txtBonus.getText().trim()
                );

        Transaction transaction =
                new Transaction(
                        genererReference(),
                        "DEPOT",
                        montant,
                        bonus,
                        client.getId(),
                        Session.agentId
                );

        TransactionDAO dao =
                new TransactionDAO();

        boolean transactionOK =
                dao.ajouter(transaction);

        if (!transactionOK) {

            JOptionPane.showMessageDialog(
                    this,
                    "Impossible d'enregistrer la transaction."
            );

            return;
        }

        boolean caisseOK =
                dao.effectuerDepot(montant);

        if (!caisseOK) {

            JOptionPane.showMessageDialog(
                    this,
                    "Transaction enregistrée mais erreur de mise à jour de la caisse."
            );

            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Dépôt effectué avec succès !"
        );

        chargerCaisse();

        viderChamps();
    }
}
