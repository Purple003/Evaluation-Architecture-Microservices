package ma.projet.test;

import ma.projet.exo3.Femme;
import ma.projet.exo3.Homme;
import ma.projet.exo3.Mariage;
import ma.projet.service.FemmeService;
import ma.projet.service.HommeService;
import ma.projet.service.MariageService;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestExo3 {
    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public static void main(String[] args) {
        HommeService hs = new HommeService();
        FemmeService fs = new FemmeService();
        MariageService ms = new MariageService();

        try {
            // 1. Créer 10 femmes et 5 hommes
            for (int i = 1; i <= 10; i++) {
                fs.create(new Femme("Femme" + i, "Prenom" + i, "06" + i, "Adresse " + i, new Date()));
            }
            for (int i = 1; i <= 5; i++) {
                hs.create(new Homme("Homme" + i, "Prenom" + i, "07" + i, "Adresse " + i, new Date()));
            }

            // Fetch some for scenario
            Homme h1 = hs.findById(1); // Homme1
            Femme f1 = fs.findAll().get(0); // Femme1
            Femme f2 = fs.findAll().get(1); // Femme2
            Femme f3 = fs.findAll().get(2);
            Femme f4 = fs.findAll().get(3);

            // 2. Mariages
            // Homme1 marié à Femme1 (En cours)
            ms.create(new Mariage(h1, f1, sdf.parse("01/01/2010"), null, 2));
            // Homme1 marié à Femme2 (Echoué)
            ms.create(new Mariage(h1, f2, sdf.parse("01/01/2000"), sdf.parse("01/01/2005"), 1));
            // Homme1 marié à Femme3 (En cours, polygamie possible dans le modèle)
            ms.create(new Mariage(h1, f3, sdf.parse("01/01/2015"), null, 0));

            // 3. Tests
            System.out.println("--- Détails des mariages de " + h1.getNom() + " ---");
            hs.afficherMariages(h1);

            System.out.println("\n--- Nombre d'enfants de " + f1.getNom() + " entre 2000 et 2020 ---");
            // Native Query Test
            System.out.println("Enfants : " + fs.nombreEnfants(f1, sdf.parse("01/01/2000"), sdf.parse("01/01/2020")));

            System.out.println("\n--- Femmes mariées 2 fois ou plus ---");
            // Setup a woman with 2 marriages
            Femme f5 = fs.findAll().get(4);
            Homme h2 = hs.findById(2);
            ms.create(new Mariage(h2, f5, sdf.parse("01/01/1990"), sdf.parse("01/01/1991"), 0));
            ms.create(new Mariage(h1, f5, sdf.parse("01/01/1995"), null, 1));

            for (Femme f : fs.femmesMarieesDeuxFois()) {
                System.out.println(f.getNom());
            }

            System.out.println("\n--- Hommes mariés à 4 femmes entre dates ---");
            // Homme 1 has 3 marriages so far. Add 4th.
            ms.create(new Mariage(h1, f4, sdf.parse("01/01/2018"), null, 0)); // 4th

            for (Homme h : hs.hommesMariesQuatreFemmes(sdf.parse("01/01/1900"), sdf.parse("01/01/2030"))) {
                System.out.println(h.getNom());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
