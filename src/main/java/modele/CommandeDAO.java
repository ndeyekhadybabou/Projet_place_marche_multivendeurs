package modele;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CommandeDAO {

    public boolean commander(int clientId, int produitId, int quantite) {
        try (Connection conn = Connexion.getConnection()) {
            conn.setAutoCommit(false);

            // 1. Vérifier produit + stock
            double prix = 0;
            int stock = 0;
            try (PreparedStatement ps = conn.prepareStatement("SELECT prix, stock FROM produits WHERE id = ?")) {
                ps.setInt(1, produitId);
                ResultSet rs = ps.executeQuery();
                if (!rs.next()) { System.out.println("Produit introuvable"); return false; }
                prix = rs.getDouble("prix");
                stock = rs.getInt("stock");
            }
            if (stock < quantite) {
                System.out.println("Stock insuffisant ! Stock : " + stock);
                return false;
            }
            double total = prix * quantite;

            // 2. Créer commande
            int commandeId = 0;
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO commandes (client_id, total, statut) VALUES (?, ?, 'en_attente')",
                    Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, clientId);
                ps.setDouble(2, total);
                ps.executeUpdate();
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) commandeId = rs.getInt(1);
            }

            // 3. Ajouter dans commande_produits (ta vraie table)
            try (PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO commande_produits (commande_id, produit_id, quantite, prix_unitaire) VALUES (?, ?, ?, ?)")) {
                ps.setInt(1, commandeId);
                ps.setInt(2, produitId);
                ps.setInt(3, quantite);
                ps.setDouble(4, prix);
                ps.executeUpdate();
            }

            // 4. Diminuer le stock
            try (PreparedStatement ps = conn.prepareStatement(
                    "UPDATE produits SET stock = stock - ? WHERE id = ?")) {
                ps.setInt(1, quantite);
                ps.setInt(2, produitId);
                ps.executeUpdate();
            }

            conn.commit();
            System.out.println("Commande " + commandeId + " créée ! Total : " + total + " FCFA");
            return true;

        } catch (SQLException e) {
            System.out.println("Erreur commande : " + e.getMessage());
            return false;
        }
    }

    public List<Commande> listerParClient(int clientId) {
        List<Commande> liste = new ArrayList<>();
        String sql = "SELECT * FROM commandes WHERE client_id = ?";
        try (Connection conn = Connexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, clientId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Commande c = new Commande();
                c.setId(rs.getInt("id"));
                c.setClientId(rs.getInt("client_id"));
                c.setTotal(rs.getDouble("total"));
                c.setStatut(rs.getString("statut"));
                c.setDateCommande(rs.getTimestamp("date_commande"));
                liste.add(c);
            }
        } catch (SQLException e) {
            System.out.println("Erreur lister commandes : " + e.getMessage());
        }
        return liste;
    }
}