package modele;

public class Vendeur extends Utilisateur {
    private Boutique boutique;

    public Vendeur(int id, String nom, String email, String telephone) {
        super(id, nom, email, telephone, Role.VENDEUR);
    }

    public Boutique demanderOuvertureBoutique(String nomBoutique, String description, String reversement) {
        this.boutique = new Boutique(0, nomBoutique, description, reversement);
        return boutique;
    }

    public Boutique getBoutique() { return boutique; }
    public void setBoutique(Boutique b) { this.boutique = b; }
}