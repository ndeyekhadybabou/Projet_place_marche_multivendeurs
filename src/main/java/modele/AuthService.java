package modele;

public class AuthService {
    private UtilisateurDAO dao = new UtilisateurDAO();

    // Inscription avec hashage
    public boolean inscrire(String nom, String email, String telephone, String motDePasse, Role role) {
        if (dao.trouverParEmail(email) != null) {
            System.out.println("Email déjà utilisé !");
            return false;
        }
        String sel = PasswordUtil.genererSel();
        String hash = PasswordUtil.hasher(motDePasse, sel);

        Utilisateur u = new Utilisateur(0, nom, email, telephone, role);
        u.setMotDePasseHache(hash);
        u.setSel(sel);
        return dao.ajouter(u);
    }

    // Connexion
    public Utilisateur connecter(String email, String motDePasse) {
        Utilisateur u = dao.trouverParEmail(email);
        if (u == null) {
            System.out.println("Email introuvable");
            return null;
        }
        if (PasswordUtil.verifier(motDePasse, u.getSel(), u.getMotDePasseHache())) {
            System.out.println("Connexion réussie : " + u.getNom());
            return u;
        } else {
            System.out.println("Mot de passe incorrect");
            return null;
        }
    }
}