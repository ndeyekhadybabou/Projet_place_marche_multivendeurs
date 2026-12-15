package modele;

public class Offre {
    private int id;
    private int idProduit;
    private double pourcentage;
    private String dateDebut;
    private String dateFin;

    public Offre(int id, int idProduit, double pourcentage, String dateDebut, String dateFin) {
        this.id = id;
        this.idProduit = idProduit;
        this.pourcentage = pourcentage;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }

    public int getId() { return id; }
    public int getIdProduit() { return idProduit; }
    public double getPourcentage() { return pourcentage; }
    public String getDateDebut() { return dateDebut; }
    public String getDateFin() { return dateFin; }

    public double calculerPrixReduit(double prixOriginal) {
        return prixOriginal - (prixOriginal * pourcentage / 100);
    }

    @Override
    public String toString() {
        return "Offre " + id + " - Produit ID: " + idProduit + " - " + pourcentage + "% du " + dateDebut + " au " + dateFin;
    }
}