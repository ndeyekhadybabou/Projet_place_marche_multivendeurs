package modele;

public class TestDAO {
    public static void main(String[] args) {
        UtilisateurDAO dao = new UtilisateurDAO();

        // 1. Ajouter un utilisateur
        Utilisateur nouveau = new Utilisateur(0, "Awa Diallo", "awa@test.com", "771234567", Role.CLIENT);
        nouveau.setMotDePasseHache("hash1234");
        nouveau.setSel("sel123");
        boolean ok = dao.ajouter(nouveau);
        System.out.println("Ajout : " + (ok ? "REUSSI" : "ECHEC"));

        // 2. Lister tous
        System.out.println("--- Liste des utilisateurs ---");
        for (Utilisateur u : dao.listerTous()) {
            System.out.println(u.getId() + " - " + u.getNom() + " - " + u.getEmail() + " - " + u.getRole());
        }
    }
}