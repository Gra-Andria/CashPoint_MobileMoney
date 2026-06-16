package ui;

import database.DBConnection;
import session.Session;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class Login extends JFrame {
    private JTextField txtLogin;
    private JPasswordField txtPassword;
    private JButton btnConnexion;

    public Login() {

        setTitle("Connexion");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        initComponents();

        setVisible(true);
    }

    private void initComponents() {

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

        panel.setBorder(BorderFactory.createEmptyBorder(
                20, 20, 20, 20));

        panel.add(new JLabel("Login :"));

        txtLogin = new JTextField();
        panel.add(txtLogin);

        panel.add(new JLabel("Mot de passe :"));

        txtPassword = new JPasswordField();
        panel.add(txtPassword);

        panel.add(new JLabel(""));

        btnConnexion = new JButton("Se connecter");
        panel.add(btnConnexion);

        add(panel);

        btnConnexion.addActionListener(e -> connecter());
    }

    private void connecter() {

        String login = txtLogin.getText();
        String motdepasse =
                String.valueOf(txtPassword.getPassword());

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT * FROM agent " +
                                    "WHERE login=? " +
                                    "AND motdepasse=?"
                    );

            ps.setString(1, login);
            ps.setString(2, motdepasse);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                /*JOptionPane.showMessageDialog(
                        this,
                        "Connexion réussie !"
                );
                */
                Session.agentId = rs.getInt("id");

                Session.agentNom = rs.getString("nom");

                JOptionPane.showMessageDialog(
                        this,
                        "Bienvenue " + Session.agentNom + " !"
                );
                /*System.out.println("ID Agent : "
                        + Session.agentId);

                System.out.println("Nom Agent : "
                        + Session.agentNom);

                 */
                new Dashboard();

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Login ou mot de passe incorrect."
                );
            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage()
            );
        }
    }
}
