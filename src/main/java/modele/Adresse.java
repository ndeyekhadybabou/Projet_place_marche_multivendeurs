package modele;

public class Adresse {
    private int id;
    private int utilisateurId;
    private String rue;
    private String ville;
    private String codePostal;
    private String pays;
    private boolean estParDefaut;

    public Adresse() {}

    public Adresse(int utilisateurId, String rue, String ville, String codePostal, String pays) {
        this.utilisateurId = utilisateurId;
        this.rue = rue;
        this.ville = ville;
        this.codePostal = codePostal;
        this.pays = pays;
        this.estParDefaut = false;
    }

    public void definirParDefaut() { this.estParDefaut = true; }
    public boolean isEstParDefaut() { return estParDefaut; }
    public void setEstParDefaut(boolean b) { this.estParDefaut = b; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUtilisateurId() { return utilisateurId; }
    public void setUtilisateurId(int id) { this.utilisateurId = id; }
    public String getRue() { return rue; }
    public void setRue(String rue) { this.rue = rue; }
    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }
    public String getCodePostal() { return codePostal; }
    public void setCodePostal(String c) { this.codePostal = c; }
    public String getPays() { return pays; }
    public void setPays(String p) { this.pays = p; }

    @Override
    public String toString() {
        return "Adresse " + id + " - " + rue + ", " + ville + " " + codePostal + ", " + pays + (estParDefaut ? " [PAR DEFAUT]" : "");
    }
}