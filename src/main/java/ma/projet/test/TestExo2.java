package ma.projet.test;

import ma.projet.exo2.Employe;
import ma.projet.exo2.EmployeTache;
import ma.projet.exo2.Projet;
import ma.projet.exo2.Tache;
import ma.projet.service.EmployeService;
import ma.projet.service.EmployeTacheService;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestExo2 {
    private static final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    public static void main(String[] args) {
        // Services
        EmployeService es = new EmployeService();
        ProjetService ps = new ProjetService();
        TacheService ts = new TacheService();
        EmployeTacheService ets = new EmployeTacheService();

        try {
            // 1. Création des employés
            Employe chef = new Employe("TOTO", "Chef", "0611111111");
            Employe dev = new Employe("DIDI", "Développeur", "0622222222");
            es.create(chef);
            es.create(dev);

            // 2. Création du projet
            Projet proj = new Projet("Gestion Stock", sdf.parse("14/01/2013"), sdf.parse("25/04/2013"), chef);
            ps.create(proj);

            // 3. Création des tâches et assignation au projet
            Tache t1 = new Tache("Analyse", sdf.parse("14/01/2013"), sdf.parse("20/02/2013"), 1500.0, proj);
            Tache t2 = new Tache("Conception", sdf.parse("21/02/2013"), sdf.parse("15/03/2013"), 1200.0, proj);
            Tache t3 = new Tache("Développement", sdf.parse("16/03/2013"), sdf.parse("25/04/2013"), 900.0, proj);

            ts.create(t1);
            ts.create(t2);
            ts.create(t3);

            // 4. Assignation des tâches à un employé (Réalisation)
            // Tache 1 executed nicely
            ets.create(new EmployeTache(dev, t1, sdf.parse("10/02/2013"), sdf.parse("20/02/2013")));
            ets.create(new EmployeTache(dev, t2, sdf.parse("10/03/2013"), sdf.parse("15/03/2013")));

            // --- Tests ---

            System.out.println("--- Projets gérés par " + chef.getNom() + " ---");
            for (Projet p : es.getProjetsGeres(chef)) {
                System.out.println("Projet : " + p.getNom());
            }

            System.out.println("\n--- Tâches planifiées pour le projet " + proj.getNom() + " ---");
            for (Tache t : ps.getTachesPlanifiees(proj)) {
                System.out.println(t.getNom() + " (" + t.getPrix() + " DH)");
            }

            System.out.println("\n--- Tâches réalisées pour le projet " + proj.getNom() + " (via Employe) ---");
            System.out.println("Projet : " + proj.getId() + "\tNom : " + proj.getNom() + "\tDate Début : "
                    + sdf.format(proj.getDateDebut()));
            System.out.println("Liste des tâches:");
            System.out.println("Num\tNom\t\tDate Début Réelle\tDate Fin Réelle");
            for (EmployeTache et : ps.getTachesRealisees(proj)) {
                System.out.println(et.getTache().getId() + "\t" + et.getTache().getNom() + "\t"
                        + sdf.format(et.getDateDebutReelle()) + "\t\t" + sdf.format(et.getDateFinReelle()));
            }

            System.out.println("\n--- Tâches prix > 1000 DH ---");
            for (Tache t : ts.findPrixSuperieur(1000.0)) {
                System.out.println(t.getNom() + " : " + t.getPrix());
            }

        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
}
