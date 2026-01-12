package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.exo1.Categorie;
import ma.projet.exo1.Commande;
import ma.projet.exo1.LigneCommandeProduit;
import ma.projet.exo1.Produit;
import ma.projet.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ProduitService implements IDao<Produit> {

    @Override
    public boolean create(Produit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(o);
            tx.commit();
            return true;
        } catch (HibernateException e) {
            if (tx != null)
                tx.rollback();
            // e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean delete(Produit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.delete(o);
            tx.commit();
            return true;
        } catch (HibernateException e) {
            if (tx != null)
                tx.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean update(Produit o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(o);
            tx.commit();
            return true;
        } catch (HibernateException e) {
            if (tx != null)
                tx.rollback();
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public Produit findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Produit p = null;
        try {
            p = session.get(Produit.class, id);
        } catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return p;
    }

    @Override
    public List<Produit> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = null;
        try {
            produits = session.createQuery("from Produit").list();
        } catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return produits;
    }

    // Specifiques
    public List<Produit> findByCategorie(Categorie c) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = null;
        try {
            produits = session.createQuery("from Produit WHERE categorie.id = :cId")
                    .setParameter("cId", c.getId())
                    .list();
        } catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return produits;
    }

    // Afficher les produits commandés entre deux dates
    public List<Produit> findBetweenDates(Date d1, Date d2) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = new ArrayList<>();
        try {
            // Join Produit -> Ligne -> Commande
            // query: Select p from Produit p join Ligne... wait, Ligne is not in Produit
            // directly as a list unless I mapped it.
            // I did NOT map OneToMany in Produit. So I must query LigneCommandeProduit.

            // HQL: Select l.produit from LigneCommandeProduit l where l.commande.date
            // between :d1 and :d2
            produits = session
                    .createQuery(
                            "select l.produit from LigneCommandeProduit l where l.commande.date between :d1 and :d2")
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    // .list() // output might contain duplicates if product ordered multiple times.
                    // Use distinct if needed.
                    .getResultList();
        } catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return produits;
    }

    // Afficher les produits commandés dans une commande donnée
    public List<Produit> findByCommande(Commande c) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = new ArrayList<>();
        try {
            // Select p from Produit p join ... no, from LigneCommandeProduit l where
            // l.commande.id = :id
            produits = session.createQuery("select l.produit from LigneCommandeProduit l where l.commande.id = :id")
                    .setParameter("id", c.getId())
                    .list();

            // But verify requirement: "Exemple d’affichage attendu : ... Quantité".
            // The display needs quantity. Returning List<Produit> loses quantity info.
            // The method requested is "afficher les produits ...".
            // So properly, I should return List<LigneCommandeProduit> or a DTO?
            // "Ajouter une méthode pour afficher les produits commandés dans une commande
            // donnée."
            // Usually returns Void and prints to console for these TP exercises, OR returns
            // List<Object[]> or List<Ligne...>.
            // I will implement a method that PRINTS as per syntax "afficher..." but usually
            // service returns data.
            // I will return List<LigneCommandeProduit> because it contains Produit AND
            // Quantity.
        } catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return produits;
    }

    // Better method for "Display items in an order" which includes quantity
    public List<LigneCommandeProduit> findLignesByCommande(Commande c) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<LigneCommandeProduit> lignes = null;
        try {
            lignes = session.createQuery("from LigneCommandeProduit l where l.commande.id = :id")
                    .setParameter("id", c.getId())
                    .list();
        } catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return lignes;
    }

    // Named Query
    public List<Produit> findPrixSuperieur(float prix) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> produits = null;
        try {
            produits = session.getNamedQuery("Produit.findByPrixSup")
                    .setParameter("prix", prix)
                    .list();
        } catch (HibernateException e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return produits;
    }
}
