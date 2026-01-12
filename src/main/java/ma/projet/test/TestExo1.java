package ma.projet.test;

import ma.projet.exo1.Categorie;
import ma.projet.exo1.Commande;
import ma.projet.exo1.LigneCommandeProduit;
import ma.projet.exo1.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.service.ProduitService;

import java.util.Date;
import java.util.List;

public class TestExo1 {
    public static void main(String[] args) {
        // Services
        CategorieService cs = new CategorieService();
        ProduitService ps = new ProduitService();
        CommandeService cmds = new CommandeService();
        LigneCommandeService lcs = new LigneCommandeService();

        // 1. Création des catégories
        Categorie cat1 = new Categorie("INFO", "Informatique");
        Categorie cat2 = new Categorie("BUR", "Bureautique");
        cs.create(cat1);
        cs.create(cat2);

        // 2. Création des produits
        Produit p1 = new Produit("ES12", 120.0f, cat1);
        Produit p2 = new Produit("ZR85", 100.0f, cat1); // == 100 DH
        Produit p3 = new Produit("EE85", 200.0f, cat1);
        Produit p4 = new Produit("X12", 80.0f, cat2); // < 100

        ps.create(p1);
        ps.create(p2);
        ps.create(p3);
        ps.create(p4);

        // 3. Création des commandes
        Commande c1 = new Commande(new Date()); // Aujourd'hui
        cmds.create(c1);

        // 4. Ajout des lignes de commande
        // Commande 1 contains p1 (7), p2 (14), p3 (5)
        lcs.create(new LigneCommandeProduit(p1, c1, 7));
        lcs.create(new LigneCommandeProduit(p2, c1, 14));
        lcs.create(new LigneCommandeProduit(p3, c1, 5));

        // 5. Test des méthodes
        System.out.println("--- Liste des produits par catégorie (Informatique) ---");
        for (Produit p : ps.findByCategorie(cat1)) {
            System.out.println(p.getReference() + " : " + p.getPrix());
        }

        System.out.println("\n--- Produits commandés dans la Commande " + c1.getId() + " ---");
        // Display details as requested
        System.out.println("Commande : " + c1.getId() + "\tDate : " + c1.getDate());
        System.out.println("Liste des produits :");
        System.out.println("Référence\tPrix\tQuantité");
        for (LigneCommandeProduit l : ps.findLignesByCommande(c1)) {
            System.out.println(
                    l.getProduit().getReference() + "\t\t" + l.getProduit().getPrix() + " DH\t" + l.getQuantite());
        }

        System.out.println("\n--- Produits avec prix > 100 DH ---");
        for (Produit p : ps.findPrixSuperieur(100.0f)) {
            System.out.println(p.getReference() + " : " + p.getPrix());
        }

        System.out.println("\n--- Produits commandés entre deux dates (Test simple date du jour) ---");
        // For explicit date creation, usually use Calendar or LocalDate but
        // java.util.Date is requested.
        // Checking for today
        for (Produit p : ps.findBetweenDates(new Date(System.currentTimeMillis() - 86400000),
                new Date(System.currentTimeMillis() + 86400000))) {
            System.out.println(p.getReference());
        }
    }
}
