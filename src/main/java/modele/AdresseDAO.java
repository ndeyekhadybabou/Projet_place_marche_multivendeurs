package modele;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdresseDAO {

    // EF-04 : Ajouter une adresse
    public boolean ajouter(Adresse a) {
        String sql = "INSERT INTO adresses (utilisateur_id, rue, ville, code_postal, pays, est_par_defaut) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getUtilisateurId());
            ps.setString(2, a.getRue());
            ps.setString(3, a.getVille());
            ps.setString(4, a.getCodePostal());
            ps.setString(5, a.getPays());
            ps.setBoolean(6, a.isEstParDefaut());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur ajouter adresse : " + e.getMessage());
            return false;
        }
    }

    public List<Adresse> listerParClient(int utilisateurId) {
        List<Adresse> liste = new ArrayList<>();
        String sql = "SELECT * FROM adresses WHERE utilisateur_id = ?";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, utilisateurId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Adresse a = new Adresse();
                a.setId(rs.getInt("id"));
                a.setUtilisateurId(rs.getInt("utilisateur_id"));
                a.setRue(rs.getString("rue"));
                a.setVille(rs.getString("ville"));
                a.setCodePostal(rs.getString("code_postal"));
                a.setPays(rs.getString("pays"));
                a.setEstParDefaut(rs.getBoolean("est_par_defaut"));
                liste.add(a);
            }
        } catch (SQLException e) {
            System.out.println("Erreur lister adresses : " + e.getMessage());
        }
        return liste;
    }
}