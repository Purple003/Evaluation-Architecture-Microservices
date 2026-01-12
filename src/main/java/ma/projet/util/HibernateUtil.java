package ma.projet.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import ma.projet.exo1.Produit;
import ma.projet.exo1.Categorie;
import ma.projet.exo1.Commande;
import ma.projet.exo1.LigneCommandeProduit;
import ma.projet.exo2.Projet;
import ma.projet.exo2.Tache;
import ma.projet.exo2.Employe;
import ma.projet.exo2.EmployeTache;
import ma.projet.exo3.Personne;
import ma.projet.exo3.Homme;
import ma.projet.exo3.Femme;
import ma.projet.exo3.Mariage;

import java.util.Properties;

public class HibernateUtil {
    private static final SessionFactory sessionFactory;

    static {
        try {
            Properties properties = new Properties();
            properties.load(HibernateUtil.class.getClassLoader().getResourceAsStream("application.properties"));

            Configuration configuration = new Configuration();
            configuration.setProperties(properties);

            // Ex 1
            configuration.addAnnotatedClass(Produit.class);
            configuration.addAnnotatedClass(Categorie.class);
            configuration.addAnnotatedClass(Commande.class);
            configuration.addAnnotatedClass(LigneCommandeProduit.class);

            // Ex 2
            configuration.addAnnotatedClass(Projet.class);
            configuration.addAnnotatedClass(Tache.class);
            configuration.addAnnotatedClass(Employe.class);
            configuration.addAnnotatedClass(EmployeTache.class);

            // Ex 3
            configuration.addAnnotatedClass(Personne.class);
            configuration.addAnnotatedClass(Homme.class);
            configuration.addAnnotatedClass(Femme.class);
            configuration.addAnnotatedClass(Mariage.class);

            sessionFactory = configuration.buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
