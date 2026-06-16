package database;
import dao.TransactionDAO;
import database.DBConnection;
import ui.Login;
import dao.ClientDAO;
import model.Client;
public class Main {
    public static void main(String[] args) {
        new Login();
    }
        /*TransactionDAO dao = new TransactionDAO();

        System.out.println("Espèces : "
                + dao.getEspeces());

        System.out.println("Float : "
                + dao.getFloat());
    }
        /*ClientDAO dao = new ClientDAO();

            Client client = new Client(
                    "Jean Dupont",
                    "0341234567"
            );

            boolean ajoute = dao.ajouter(client);

            if (ajoute) {

                System.out.println("Client ajouté !");

            } else {

                System.out.println("Erreur.");
            }*/


}
