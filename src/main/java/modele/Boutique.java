package modele;

import java.sql.Timestamp;

public class Boutique {
    private int id;
    private int vendeurId;
    private String nomBoutique;
    private String description;
    private String coordonneesReversement;
    private String statut; // EN_ATTENTE, VALIDEE, SUSPENDUE
    private Timestamp dateCreation;

    public Boutique() {}

    public Boutique(int vendeurId, String nomBoutique, String description, String coordonnees) {
        this.vendeurId = vendeurId;
        this.nomBoutique = nomBoutique;
        this.description = description;
        this.coordonneesReversement = coordonnees;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getVendeurId() { return vendeurId; }
    public void setVendeurId(int v) { this.vendeurId = v; }
    public String getNomBoutique() { return nomBoutique; }
    public void setNomBoutique(String n) { this.nomBoutique = n; }
    public String getDescription() { return description; }
    public void setDescription(String d) { this.description = d; }
    public String getCoordonneesReversement() { return coordonneesReversement; }
    public void setCoordonneesReversement(String c) { this.coordonneesReversement = c; }
    public String getStatut() { return statut; }
    public void setStatut(String s) { this.statut = s; }
    public Timestamp getDateCreation() { return dateCreation; }
    public void setDateCreation(Timestamp d) { this.dateCreation = d; }

    @Override
    public String toString() {
        return "Boutique " + id + " - " + nomBoutique + " - " + statut + " - vendeur " + vendeurId;
    }
}