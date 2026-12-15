package modele;

import java.sql.Timestamp;

public class Produit {
    private int id;
    private int vendeurId;
    private int categorieId; // NOUVEAU - Module B
    private String nom;
    private String description;
    private double prix;
    private int stock;
    private String image;
    private Timestamp dateCreation;

    public Produit() {}

    public Produit(int vendeurId, String nom, String description, double prix, int stock) {
        this.vendeurId = vendeurId;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.stock = stock;
    }

    // Constructeur avec catégorie
    public Produit(int vendeurId, int categorieId, String nom, String description, double prix, int stock) {
        this.vendeurId = vendeurId;
        this.categorieId = categorieId;
        this.nom = nom;
        this.description = description;
        this.prix = prix;
        this.stock = stock;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getVendeurId() { return vendeurId; }
    public void setVendeurId(int vendeurId) { this.vendeurId = vendeurId; }
    public int getCategorieId() { return categorieId; }
    public void setCategorieId(int categorieId) { this.categorieId = categorieId; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public Timestamp getDateCreation() { return dateCreation; }
    public void setDateCreation(Timestamp dateCreation) { this.dateCreation = dateCreation; }

    @Override
    public String toString() {
        return id + " - " + nom + " - " + prix + " FCFA - stock: " + stock + " - cat: " + categorieId;
    }
}