package modele;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProduitDAO {

    public boolean ajouter(Produit p) {
        String sql = "INSERT INTO produits (vendeur_id, categorie_id, nom, description, prix, stock, image) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getVendeurId());
            ps.setInt(2, p.getCategorieId());
            ps.setString(3, p.getNom());
            ps.setString(4, p.getDescription());
            ps.setDouble(5, p.getPrix());
            ps.setInt(6, p.getStock());
            ps.setString(7, p.getImage());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur ajouter produit : " + e.getMessage());
            return false;
        }
    }

    public List<Produit> listerTous() {
        List<Produit> liste = new ArrayList<>();
        String sql = "SELECT * FROM produits";
        try (Connection conn = Connexion.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                liste.add(map(rs));
            }
        } catch (SQLException e) {
            System.out.println("Erreur lister produits : " + e.getMessage());
        }
        return liste;
    }

    public List<Produit> listerParVendeur(int vendeurId) {
        List<Produit> liste = new ArrayList<>();
        String sql = "SELECT * FROM produits WHERE vendeur_id = ?";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, vendeurId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(map(rs));
            }
        } catch (SQLException e) {
            System.out.println("Erreur lister par vendeur : " + e.getMessage());
        }
        return liste;
    }

    // Module B : filtrer par catégorie
    public List<Produit> listerParCategorie(int categorieId) {
        List<Produit> liste = new ArrayList<>();
        String sql = "SELECT * FROM produits WHERE categorie_id = ?";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, categorieId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(map(rs));
            }
        } catch (SQLException e) {
            System.out.println("Erreur lister par categorie : " + e.getMessage());
        }
        return liste;
    }

    // ===== MODULE D : STOCKS =====

    public Produit trouverParId(int id) {
        String sql = "SELECT * FROM produits WHERE id = ?";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return map(rs);
            }
        } catch (SQLException e) {
            System.out.println("Erreur trouver produit : " + e.getMessage());
        }
        return null;
    }

    public boolean modifierStock(int idProduit, int nouveauStock) {
        String sql = "UPDATE produits SET stock = ? WHERE id = ?";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nouveauStock);
            ps.setInt(2, idProduit);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur modifier stock : " + e.getMessage());
            return false;
        }
    }

    public boolean diminuerStock(int idProduit, int quantite) {
        // Ne diminue que si stock suffisant, sinon 0 ligne modifiée = bloqué
        String sql = "UPDATE produits SET stock = stock - ? WHERE id = ? AND stock >= ?";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, quantite);
            ps.setInt(2, idProduit);
            ps.setInt(3, quantite);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Erreur diminuer stock : " + e.getMessage());
            return false;
        }
    }

    public boolean verifierStock(int idProduit, int quantite) {
        Produit p = trouverParId(idProduit);
        return p != null && p.getStock() >= quantite;
    }

    public List<Produit> listerStockBas(int vendeurId) {
        List<Produit> liste = new ArrayList<>();
        String sql = "SELECT * FROM produits WHERE vendeur_id = ? AND stock < 5";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, vendeurId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(map(rs));
            }
        } catch (SQLException e) {
            System.out.println("Erreur stock bas : " + e.getMessage());
        }
        return liste;
    }

    private Produit map(ResultSet rs) throws SQLException {
        Produit p = new Produit();
        p.setId(rs.getInt("id"));
        p.setVendeurId(rs.getInt("vendeur_id"));
        p.setCategorieId(rs.getInt("categorie_id"));
        p.setNom(rs.getString("nom"));
        p.setDescription(rs.getString("description"));
        p.setPrix(rs.getDouble("prix"));
        p.setStock(rs.getInt("stock"));
        p.setImage(rs.getString("image"));
        p.setDateCreation(rs.getTimestamp("date_creation"));
        return p;
    }
}