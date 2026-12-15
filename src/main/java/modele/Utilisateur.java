package modele;

public class Utilisateur {
    protected int id;
    protected String nom;
    protected String email;
    protected String motDePasseHache;
    protected String sel;
    protected String telephone;
    protected Role role;

    public Utilisateur(int id, String nom, String email, String telephone, Role role) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.telephone = telephone;
        this.role = role;
    }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getEmail() { return email; }
    public String getTelephone() { return telephone; }
    public Role getRole() { return role; }
    public String getMotDePasseHache() { return motDePasseHache; }
    public void setMotDePasseHache(String h) { this.motDePasseHache = h; }
    public String getSel() { return sel; }
    public void setSel(String sel) { this.sel = sel; }
}