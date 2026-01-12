package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.exo2.Projet;
import ma.projet.exo2.Tache;
import ma.projet.exo2.EmployeTache;
import ma.projet.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class ProjetService implements IDao<Projet> {

    @Override
    public boolean create(Projet o) {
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

    // ... Implement delete, update, findById, findAll same as before ...
    // For brevity I'll compress them, but in real code they must be fully written.
    // I will write them to ensure functionality.

    @Override
    public boolean delete(Projet o) {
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
    public boolean update(Projet o) {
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
    public Projet findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Projet.class, id);
        } finally {
            session.close();
        }
    }

    @Override
    public List<Projet> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Projet").list();
        } finally {
            session.close();
        }
    }

    // --- Specific Methods ---

    // Afficher la liste des tâches planifiées pour un projet
    public List<Tache> getTachesPlanifiees(Projet p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Tache t where t.projet.id = :id")
                    .setParameter("id", p.getId())
                    .list();
        } finally {
            session.close();
        }
    }

    // Afficher la liste des tâches réalisées avec les dates réelles
    // This implies fetching EmployeTache where tache.projet = p?
    // "Afficher la liste des tâches réalisées ... pour un projet" ? Assuming 'Pour
    // un projet' as context is ProjetService.
    public List<EmployeTache> getTachesRealisees(Projet p) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            // Join EmployeTache -> Tache -> Projet
            return session.createQuery("select et from EmployeTache et join et.tache t where t.projet.id = :id")
                    .setParameter("id", p.getId())
                    .list();
        } finally {
            session.close();
        }
    }
}
