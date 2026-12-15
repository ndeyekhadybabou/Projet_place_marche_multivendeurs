package modele;

public class TestAuth {
    public static void main(String[] args) {
        AuthService auth = new AuthService();

        // 1. Inscription d'un nouvel utilisateur
        System.out.println("--- Inscription ---");
        boolean inscrit = auth.inscrire("Moussa Fall", "moussa@test.com", "778889900", "1234", Role.CLIENT);
        System.out.println("Inscription : " + (inscrit ? "REUSSI" : "ECHEC"));

        // 2. Connexion avec bon mot de passe
        System.out.println("--- Connexion OK ---");
        Utilisateur u1 = auth.connecter("moussa@test.com", "1234");
        System.out.println("Résultat : " + (u1 != null ? "CONNECTE : " + u1.getNom() : "ECHEC"));

        // 3. Connexion avec mauvais mot de passe
        System.out.println("--- Connexion FAUX mot de passe ---");
        Utilisateur u2 = auth.connecter("moussa@test.com", "mauvais");
        System.out.println("Résultat : " + (u2 != null ? "CONNECTE" : "REFUSE - c'est normal"));

        // 4. Connexion avec email qui n'existe pas
        System.out.println("--- Connexion email inexistant ---");
        Utilisateur u3 = auth.connecter("inexistant@test.com", "1234");
        System.out.println("Résultat : " + (u3 != null ? "CONNECTE" : "REFUSE - c'est normal"));
    }
}