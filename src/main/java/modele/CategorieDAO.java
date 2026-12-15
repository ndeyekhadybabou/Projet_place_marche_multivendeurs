package modele;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategorieDAO {

    public boolean creer(Categorie c) {
        String sql = "INSERT INTO categories (nom, description) VALUES (?, ?)";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getNom());
            ps.setString(2, c.getDescription());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur creer categorie : " + e.getMessage());
            return false;
        }
    }

    public List<Categorie> listerTous() {
        List<Categorie> liste = new ArrayList<>();
        try (Connection conn = Connexion.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM categories")) {
            while (rs.next()) {
                Categorie c = new Categorie();
                c.setId(rs.getInt("id"));
                c.setNom(rs.getString("nom"));
                c.setDescription(rs.getString("description"));
                liste.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Erreur lister categories : " + e.getMessage());
        }
        return liste;
    }
}