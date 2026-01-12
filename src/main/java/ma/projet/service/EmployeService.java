package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.exo2.Employe;
import ma.projet.exo2.Projet;
import ma.projet.exo2.EmployeTache;
import ma.projet.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class EmployeService implements IDao<Employe> {

    @Override
    public boolean create(Employe o) {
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
    public boolean delete(Employe o) {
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
    public boolean update(Employe o) {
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
    public Employe findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Employe.class, id);
        } finally {
            session.close();
        }
    }

    @Override
    public List<Employe> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Employe").list();
        } finally {
            session.close();
        }
    }

    // --- Specific Methods ---

    // Afficher la liste des tâches réalisées par un employé
    public List<EmployeTache> getTachesRealisees(Employe e) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from EmployeTache et where et.employe.id = :id")
                    .setParameter("id", e.getId())
                    .list();
        } finally {
            session.close();
        }
    }

    // Afficher la liste des projets gérés par un employé (Chef de projet)
    public List<Projet> getProjetsGeres(Employe e) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Projet p where p.chef.id = :id")
                    .setParameter("id", e.getId())
                    .list();
        } finally {
            session.close();
        }
    }
}
