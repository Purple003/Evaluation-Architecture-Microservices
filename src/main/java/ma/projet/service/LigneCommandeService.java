package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.exo1.LigneCommandeProduit;
import ma.projet.exo1.LigneCommandeProduitId;
import ma.projet.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class LigneCommandeService implements IDao<LigneCommandeProduit> {

    @Override
    public boolean create(LigneCommandeProduit o) {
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
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public boolean delete(LigneCommandeProduit o) {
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
    public boolean update(LigneCommandeProduit o) {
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
    public LigneCommandeProduit findById(int id) {
        // LigneCommandeProduit has composite ID, so int id is not sufficient.
        // This suggests IDao<T> might need a generic ID type or we just ignore this
        // method
        // or overload it.
        // For this TP, returning null is acceptable if not used, or we assume a PK
        // wrapper.
        return null;
    }

    // Overload for composite key if needed
    public LigneCommandeProduit findById(LigneCommandeProduitId id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(LigneCommandeProduit.class, id);
        } finally {
            session.close();
        }
    }

    @Override
    public List<LigneCommandeProduit> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from LigneCommandeProduit").list();
        } finally {
            session.close();
        }
    }
}
