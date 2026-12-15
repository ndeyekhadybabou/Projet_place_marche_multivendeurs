package modele;

import java.sql.Connection;

public class TestConnexion {
    public static void main(String[] args) {
        try {
            Connection conn = Connexion.getConnection();
            System.out.println("CONNEXION REUSSIE !");
            conn.close();
        } catch (Exception e) {
            System.out.println("ECHEC : " + e.getMessage());
            e.printStackTrace();
        }
    }
}