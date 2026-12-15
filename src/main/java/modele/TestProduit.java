package modele;

public class TestProduit {
    public static void main(String[] args) {
        ProduitDAO dao = new ProduitDAO();

        // On utilise le vendeur id=1 (Test Vendeur) qui existe déjà
        Produit p = new Produit(1, "Sac en cuir", "Sac fait main", 15000, 10);
        boolean ok = dao.ajouter(p);
        System.out.println("Ajout produit : " + (ok ? "REUSSI" : "ECHEC"));

        System.out.println("--- Tous les produits ---");
        for (Produit prod : dao.listerTous()) {
            System.out.println(prod);
        }
    }
}