package dao;
import database.DBConnection;
import model.Client;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class ClientDAO {
    //Ajouter
        public boolean ajouter(Client client) {

        String sql =
                "INSERT INTO client(nom, telephone) VALUES (?, ?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, client.getNom());
            ps.setString(2, client.getTelephone());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

     //Modifier

    public boolean modifier(Client client) {

        String sql =
                "UPDATE client SET nom=?, telephone=? WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, client.getNom());
            ps.setString(2, client.getTelephone());
            ps.setInt(3, client.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }


     //Supprimer

    public boolean supprimer(int id) {

        String sql =
                "DELETE FROM client WHERE id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

     //Afficher tous les clients

    public List<Client> getAll() {

        List<Client> clients = new ArrayList<>();

        String sql =
                "SELECT * FROM client ORDER BY id DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Client client = new Client();

                client.setId(rs.getInt("id"));
                client.setNom(rs.getString("nom"));
                client.setTelephone(rs.getString("telephone"));

                clients.add(client);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return clients;
    }

     //Rechercher un client par téléphone

    public Client rechercherParTelephone(String telephone) {

        String sql =
                "SELECT * FROM client WHERE telephone=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, telephone);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Client client = new Client();

                client.setId(rs.getInt("id"));
                client.setNom(rs.getString("nom"));
                client.setTelephone(rs.getString("telephone"));

                return client;
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }
}
