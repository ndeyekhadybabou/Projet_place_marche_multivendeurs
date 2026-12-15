package modele;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class OffreDAO {

    public boolean ajouter(Offre o) {
        String sql = "INSERT INTO offres (id_produit, pourcentage, date_debut, date_fin) VALUES (?, ?, ?, ?)";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, o.getIdProduit());
            ps.setDouble(2, o.getPourcentage());
            ps.setString(3, o.getDateDebut());
            ps.setString(4, o.getDateFin());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Erreur ajouter offre : " + e.getMessage());
            return false;
        }
    }

    public List<Offre> listerTous() {
        List<Offre> liste = new ArrayList<>();
        String sql = "SELECT * FROM offres";
        try (Connection conn = Connexion.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Offre o = new Offre(
                    rs.getInt("id"),
                    rs.getInt("id_produit"),
                    rs.getDouble("pourcentage"),
                    rs.getString("date_debut"),
                    rs.getString("date_fin")
                );
                liste.add(o);
            }
        } catch (Exception e) {
            System.out.println("Erreur lister offres : " + e.getMessage());
        }
        return liste;
    }

    public Offre trouverParProduit(int idProduit) {
        String sql = "SELECT * FROM offres WHERE id_produit = ?";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idProduit);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Offre(
                    rs.getInt("id"),
                    rs.getInt("id_produit"),
                    rs.getDouble("pourcentage"),
                    rs.getString("date_debut"),
                    rs.getString("date_fin")
                );
            }
        } catch (Exception e) {
            System.out.println("Erreur trouver offre : " + e.getMessage());
        }
        return null;
    }
}