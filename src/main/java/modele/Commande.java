package modele;

import java.sql.Timestamp;

public class Commande {
    private int id;
    private int clientId;
    private double total;
    private String statut;
    private Timestamp dateCommande;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getClientId() { return clientId; }
    public void setClientId(int clientId) { this.clientId = clientId; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    public Timestamp getDateCommande() { return dateCommande; }
    public void setDateCommande(Timestamp d) { this.dateCommande = d; }

    @Override
    public String toString() {
        return "Commande " + id + " - total: " + total + " FCFA - " + statut + " - " + dateCommande;
    }
}