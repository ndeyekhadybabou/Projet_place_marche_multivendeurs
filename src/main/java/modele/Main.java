package modele;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthService();
        ProduitDAO produitDAO = new ProduitDAO();
        CommandeDAO commandeDAO = new CommandeDAO();
        BoutiqueDAO boutiqueDAO = new BoutiqueDAO();
        AdresseDAO adresseDAO = new AdresseDAO();
        CategorieDAO categorieDAO = new CategorieDAO();
        OffreDAO offreDAO = new OffreDAO();
        Utilisateur connecte = null;

        while (true) {
            System.out.println("\n===== PLACE DE MARCHE =====");
            if (connecte == null) {
                System.out.println("1. S'inscrire");
                System.out.println("2. Se connecter");
                System.out.println("3. Voir tous les produits");
                System.out.println("4. Quitter");
                System.out.print("Choix : ");
                int choix = sc.nextInt();
                sc.nextLine();

                if (choix == 4) { System.out.println("Au revoir !"); break; }
                else if (choix == 1) {
                    System.out.print("Nom : ");
                    String nom = sc.nextLine().trim();
                    System.out.print("Email : ");
                    String email = sc.nextLine().trim();
                    System.out.print("Téléphone : ");
                    String tel = sc.nextLine().trim();
                    System.out.print("Mot de passe : ");
                    String mdp = sc.nextLine().trim();
                    System.out.print("Rôle (CLIENT / VENDEUR / ADMIN) : ");
                    String roleStr = sc.nextLine().trim().toUpperCase();
                    Role role = Role.CLIENT;
                    if (roleStr.equals("VENDEUR")) role = Role.VENDEUR;
                    if (roleStr.equals("ADMIN")) role = Role.ADMIN;
                    boolean ok = auth.inscrire(nom, email, tel, mdp, role);
                    System.out.println(ok ? "Inscription réussie ! Connecte-toi." : "Echec inscription.");
                } else if (choix == 2) {
                    System.out.print("Email : ");
                    String email = sc.nextLine().trim();
                    System.out.print("Mot de passe : ");
                    String mdp = sc.nextLine().trim();
                    connecte = auth.connecter(email, mdp);
                } else if (choix == 3) {
                    System.out.println("--- Produits ---");
                    for (Produit p : produitDAO.listerTous()) System.out.println(p);
                }
            } else {
                System.out.println("Connecté : " + connecte.getNom() + " (" + connecte.getRole() + ")");
                System.out.println("3. Voir tous les produits");
                if (connecte.getRole() == Role.VENDEUR) {
                    System.out.println("4. Ajouter un produit");
                    System.out.println("5. Voir mes produits");
                    System.out.println("6. Créer ma boutique");
                    System.out.println("7. Voir ma boutique");
                    System.out.println("8. Créer une offre");
                    System.out.println("9. Voir les offres");
                    System.out.println("10. Modifier le stock");
                    System.out.println("11. Alerte stock bas");
                    System.out.println("12. Se déconnecter");
                    System.out.println("13. Quitter");
                } else if (connecte.getRole() == Role.ADMIN) {
                    System.out.println("4. Voir boutiques en attente");
                    System.out.println("5. Valider une boutique");
                    System.out.println("6. Creer une categorie");
                    System.out.println("7. Voir categories");
                    System.out.println("8. Se déconnecter");
                    System.out.println("9. Quitter");
                } else {
                    System.out.println("4. Commander un produit");
                    System.out.println("5. Voir mes commandes");
                    System.out.println("6. Ajouter une adresse");
                    System.out.println("7. Voir mes adresses");
                    System.out.println("8. Voir produits par categorie");
                    System.out.println("9. Se déconnecter");
                    System.out.println("10. Quitter");
                }
                System.out.print("Choix : ");
                int choix = sc.nextInt();
                sc.nextLine();

                if (connecte.getRole() == Role.VENDEUR) {
                    if (choix == 13) { System.out.println("Au revoir !"); break; }
                    if (choix == 12) { connecte = null; System.out.println("Déconnecté."); continue; }
                    if (choix == 3) {
                        System.out.println("--- Produits ---");
                        for (Produit p : produitDAO.listerTous()) System.out.println(p);
                    } else if (choix == 4) {
                        System.out.println("--- Categories ---");
                        for (Categorie c : categorieDAO.listerTous()) System.out.println(c);
                        System.out.print("ID de la categorie : ");
                        int catId = sc.nextInt(); sc.nextLine();
                        System.out.print("Nom produit : ");
                        String nom = sc.nextLine().trim();
                        System.out.print("Description : ");
                        String desc = sc.nextLine().trim();
                        System.out.print("Prix : ");
                        double prix = sc.nextDouble();
                        System.out.print("Stock : ");
                        int stock = sc.nextInt();
                        sc.nextLine();
                        Produit p = new Produit(connecte.getId(), catId, nom, desc, prix, stock);
                        System.out.println(produitDAO.ajouter(p) ? "Produit ajouté !" : "Echec.");
                    } else if (choix == 5) {
                        System.out.println("--- Mes produits ---");
                        for (Produit p : produitDAO.listerParVendeur(connecte.getId())) System.out.println(p);
                    } else if (choix == 6) {
                        if (boutiqueDAO.trouverParVendeur(connecte.getId()) != null) {
                            System.out.println("Tu as déjà une boutique !");
                        } else {
                            System.out.print("Nom de ta boutique : ");
                            String nomB = sc.nextLine().trim();
                            System.out.print("Description : ");
                            String descB = sc.nextLine().trim();
                            System.out.print("Coordonnées de reversement (ex: Orange Money 77...) : ");
                            String coord = sc.nextLine().trim();
                            Boutique b = new Boutique(connecte.getId(), nomB, descB, coord);
                            System.out.println(boutiqueDAO.creer(b) ? "Demande de boutique envoyée ! En attente de validation." : "Echec.");
                        }
                    } else if (choix == 7) {
                        Boutique b = boutiqueDAO.trouverParVendeur(connecte.getId());
                        if (b == null) System.out.println("Tu n'as pas encore de boutique. Crée-la avec l'option 6.");
                        else System.out.println("--- Ma boutique ---\n" + b);
                    } else if (choix == 8) {
                        System.out.println("--- Mes produits ---");
                        for (Produit p : produitDAO.listerParVendeur(connecte.getId())) System.out.println(p);
                        System.out.print("ID du produit en offre : ");
                        int idP = sc.nextInt(); sc.nextLine();
                        System.out.print("Pourcentage (ex: 20) : ");
                        double pct = sc.nextDouble(); sc.nextLine();
                        System.out.print("Date début : ");
                        String debut = sc.nextLine().trim();
                        System.out.print("Date fin : ");
                        String fin = sc.nextLine().trim();
                        Offre off = new Offre(0, idP, pct, debut, fin);
                        System.out.println(offreDAO.ajouter(off) ? "Offre créée !" : "Echec.");
                    } else if (choix == 9) {
                        System.out.println("--- Mes offres ---");
                        List<Offre> offres = offreDAO.listerTous();
                        if (offres.isEmpty()) System.out.println("Aucune offre pour le moment.");
                        else for (Offre o : offres) System.out.println(o);
                    } else if (choix == 10) {
                        // MODULE D : Modifier le stock
                        System.out.println("--- Mes produits ---");
                        for (Produit p : produitDAO.listerParVendeur(connecte.getId())) System.out.println(p);
                        System.out.print("ID du produit : ");
                        int idP = sc.nextInt(); sc.nextLine();
                        System.out.print("Nouveau stock : ");
                        int nouveauStock = sc.nextInt(); sc.nextLine();
                        System.out.println(produitDAO.modifierStock(idP, nouveauStock) ? "Stock mis à jour !" : "Echec.");
                        if (nouveauStock < 5) System.out.println("⚠️ Attention : Stock bas !");
                    } else if (choix == 11) {
                        // MODULE D : Alerte stock bas
                        System.out.println("--- Alerte stock bas (< 5) ---");
                        List<Produit> bas = produitDAO.listerStockBas(connecte.getId());
                        if (bas.isEmpty()) System.out.println("Aucun produit en stock bas. Tout va bien !");
                        else for (Produit p : bas) System.out.println("⚠️ " + p + " -> Pense à réapprovisionner !");
                    }
                } else if (connecte.getRole() == Role.ADMIN) {
                    if (choix == 9) { System.out.println("Au revoir !"); break; }
                    if (choix == 8) { connecte = null; System.out.println("Déconnecté."); continue; }
                    if (choix == 3) {
                        System.out.println("--- Produits ---");
                        for (Produit p : produitDAO.listerTous()) System.out.println(p);
                    } else if (choix == 4) {
                        System.out.println("--- Boutiques en attente ---");
                        List<Boutique> attente = boutiqueDAO.listerEnAttente();
                        if (attente.isEmpty()) System.out.println("Aucune boutique en attente.");
                        else for (Boutique b : attente) System.out.println(b);
                    } else if (choix == 5) {
                        System.out.print("ID de la boutique à valider : ");
                        int idB = sc.nextInt(); sc.nextLine();
                        System.out.println(boutiqueDAO.changerStatut(idB, "VALIDEE") ? "Boutique VALIDEE !" : "Echec validation.");
                    } else if (choix == 6) {
                        System.out.print("Nom categorie : ");
                        String nomC = sc.nextLine().trim();
                        System.out.print("Description : ");
                        String descC = sc.nextLine().trim();
                        Categorie c = new Categorie(nomC, descC);
                        System.out.println(categorieDAO.creer(c) ? "Categorie creee !" : "Echec.");
                    } else if (choix == 7) {
                        System.out.println("--- Categories ---");
                        for (Categorie c : categorieDAO.listerTous()) System.out.println(c);
                    }
                } else {
                    // CLIENT
                    if (choix == 10) { System.out.println("Au revoir !"); break; }
                    if (choix == 9) { connecte = null; System.out.println("Déconnecté."); continue; }
                    if (choix == 3) {
                        System.out.println("--- Produits ---");
                        for (Produit p : produitDAO.listerTous()) System.out.println(p);
                    } else if (choix == 4) {
                        // MODULE D : Vérifier stock avant de commander
                        System.out.print("ID du produit à commander : ");
                        int produitId = sc.nextInt();
                        System.out.print("Quantité : ");
                        int qte = sc.nextInt();
                        sc.nextLine();
                        Produit p = produitDAO.trouverParId(produitId);
                        if (p == null) {
                            System.out.println("Produit introuvable !");
                        } else if (!produitDAO.verifierStock(produitId, qte)) {
                            System.out.println("❌ Stock insuffisant ! Stock disponible : " + p.getStock() + ", demandé : " + qte);
                        } else {
                            commandeDAO.commander(connecte.getId(), produitId, qte);
                            produitDAO.diminuerStock(produitId, qte);
                            System.out.println("Commande passée ! Nouveau stock : " + (p.getStock() - qte));
                            if ((p.getStock() - qte) < 5) System.out.println("⚠️ Ce produit est bientôt en rupture !");
                        }
                    } else if (choix == 5) {
                        System.out.println("--- Mes commandes ---");
                        List<Commande> mesCommandes = commandeDAO.listerParClient(connecte.getId());
                        if (mesCommandes.isEmpty()) System.out.println("Aucune commande pour le moment.");
                        else for (Commande c : mesCommandes) System.out.println(c);
                    } else if (choix == 6) {
                        System.out.print("Rue : ");
                        String rue = sc.nextLine().trim();
                        System.out.print("Ville : ");
                        String ville = sc.nextLine().trim();
                        System.out.print("Code postal : ");
                        String cp = sc.nextLine().trim();
                        System.out.print("Pays : ");
                        String pays = sc.nextLine().trim();
                        Adresse a = new Adresse(connecte.getId(), rue, ville, cp, pays);
                        System.out.println(adresseDAO.ajouter(a) ? "Adresse ajoutée !" : "Echec ajout adresse.");
                    } else if (choix == 7) {
                        System.out.println("--- Mes adresses ---");
                        List<Adresse> mesAdresses = adresseDAO.listerParClient(connecte.getId());
                        if (mesAdresses.isEmpty()) System.out.println("Aucune adresse pour le moment.");
                        else for (Adresse a : mesAdresses) System.out.println(a);
                    } else if (choix == 8) {
                        System.out.println("--- Categories ---");
                        for (Categorie c : categorieDAO.listerTous()) System.out.println(c);
                        System.out.print("ID de la categorie a voir : ");
                        int catId = sc.nextInt(); sc.nextLine();
                        System.out.println("--- Produits de cette categorie ---");
                        List<Produit> prods = produitDAO.listerParCategorie(catId);
                        if (prods.isEmpty()) System.out.println("Aucun produit dans cette categorie.");
                        else for (Produit p : prods) System.out.println(p);
                    }
                }
            }
        }
        sc.close();
    }
}