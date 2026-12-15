package modele;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurDAO {

    public boolean ajouter(Utilisateur u) {
        String sql = "INSERT INTO utilisateurs (nom, email, telephone, mot_de_passe_hache, sel, role) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, u.getNom());
            ps.setString(2, u.getEmail());
            ps.setString(3, u.getTelephone());
            ps.setString(4, u.getMotDePasseHache());
            ps.setString(5, u.getSel());
            ps.setString(6, u.getRole().name().toLowerCase());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur ajouter : " + e.getMessage());
            return false;
        }
    }

    public List<Utilisateur> listerTous() {
        List<Utilisateur> liste = new ArrayList<>();
        String sql = "SELECT * FROM utilisateurs";
        try (Connection conn = Connexion.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Utilisateur u = new Utilisateur(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("email"),
                    rs.getString("telephone"),
                    Role.valueOf(rs.getString("role").toUpperCase())
                );
                u.setMotDePasseHache(rs.getString("mot_de_passe_hache"));
                u.setSel(rs.getString("sel"));
                liste.add(u);
            }
        } catch (SQLException e) {
            System.out.println("Erreur lister : " + e.getMessage());
        }
        return liste;
    }

    public Utilisateur trouverParEmail(String email) {
        String sql = "SELECT * FROM utilisateurs WHERE email = ?";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Utilisateur u = new Utilisateur(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("email"),
                    rs.getString("telephone"),
                    Role.valueOf(rs.getString("role").toUpperCase())
                );
                u.setMotDePasseHache(rs.getString("mot_de_passe_hache"));
                u.setSel(rs.getString("sel"));
                return u;
            }
        } catch (SQLException e) {
            System.out.println("Erreur trouver : " + e.getMessage());
        }
        return null;
    }
    
}