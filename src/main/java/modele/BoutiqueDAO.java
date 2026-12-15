package modele;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BoutiqueDAO {

    // EF-02 : le vendeur demande l'ouverture de sa boutique
    public boolean creer(Boutique b) {
        String sql = "INSERT INTO boutiques (vendeur_id, nom_boutique, description, coordonnees_reversement) VALUES (?, ?, ?, ?)";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, b.getVendeurId());
            ps.setString(2, b.getNomBoutique());
            ps.setString(3, b.getDescription());
            ps.setString(4, b.getCoordonneesReversement());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur creer boutique : " + e.getMessage());
            return false;
        }
    }

    public Boutique trouverParVendeur(int vendeurId) {
        String sql = "SELECT * FROM boutiques WHERE vendeur_id = ?";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, vendeurId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return map(rs);
        } catch (SQLException e) {
            System.out.println("Erreur trouver boutique : " + e.getMessage());
        }
        return null;
    }

    // EF-03 : l'admin valide / suspend
    public boolean changerStatut(int boutiqueId, String nouveauStatut) {
        String sql = "UPDATE boutiques SET statut = ? WHERE id = ?";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nouveauStatut);
            ps.setInt(2, boutiqueId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur statut boutique : " + e.getMessage());
            return false;
        }
    }

    public List<Boutique> listerEnAttente() {
        List<Boutique> liste = new ArrayList<>();
        try (Connection conn = Connexion.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM boutiques WHERE statut = 'EN_ATTENTE'")) {
            while (rs.next()) liste.add(map(rs));
        } catch (SQLException e) {
            System.out.println("Erreur lister boutiques : " + e.getMessage());
        }
        return liste;
    }

    private Boutique map(ResultSet rs) throws SQLException {
        Boutique b = new Boutique();
        b.setId(rs.getInt("id"));
        b.setVendeurId(rs.getInt("vendeur_id"));
        b.setNomBoutique(rs.getString("nom_boutique"));
        b.setDescription(rs.getString("description"));
        b.setCoordonneesReversement(rs.getString("coordonnees_reversement"));
        b.setStatut(rs.getString("statut"));
        b.setDateCreation(rs.getTimestamp("date_creation"));
        return b;
    }
}