package dao;
import database.DBConnection;
import model.Transaction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class TransactionDAO {
    /*
     * Enregistrer une transaction
     */
    public boolean ajouter(Transaction transaction) {

        String sql =
                "INSERT INTO transaction_mm " +
                        "(reference_tx, type_tx, montant, bonus, date_tx, client_id, agent_id) " +
                        "VALUES (?, ?, ?, ?, NOW(), ?, ?)";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, transaction.getReference());
            ps.setString(2, transaction.getType());

            ps.setDouble(3, transaction.getMontant());
            ps.setDouble(4, transaction.getBonus());

            ps.setInt(5, transaction.getClientId());
            ps.setInt(6, transaction.getAgentId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    /*
     * Obtenir les espèces
     */
    public double getEspeces() {

        String sql =
                "SELECT especes FROM caisse WHERE id = 1";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {
                return rs.getDouble("especes");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

    /*
     * Obtenir le float
     */
    public double getFloat() {

        String sql =
                "SELECT float_solde FROM caisse WHERE id = 1";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {
                return rs.getDouble("float_solde");
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 0;
    }

    /*
     * Mettre à jour la caisse après dépôt
     */
    public boolean effectuerDepot(double montant) {

        String sql =
                "UPDATE caisse " +
                        "SET especes = especes + ?, " +
                        "float_solde = float_solde - ? " +
                        "WHERE id = 1";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setDouble(1, montant);
            ps.setDouble(2, montant);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}
