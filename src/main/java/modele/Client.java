package modele;

import java.util.ArrayList;
import java.util.List;

public class Client extends Utilisateur {
    private List<Adresse> adresses = new ArrayList<>();

    public Client(int id, String nom, String email, String telephone) {
        super(id, nom, email, telephone, Role.CLIENT);
    }

    public void ajouterAdresse(Adresse a) {
        adresses.add(a);
        if (adresses.size() == 1) {
            a.setEstParDefaut(true);
        }
    }

    public void choisirAdresseParDefaut(Adresse a) {
        for (Adresse ad : adresses) {
            ad.setEstParDefaut(false);
        }
        a.setEstParDefaut(true);
    }

    public List<Adresse> getAdresses() { return adresses; }
}