package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.exo2.EmployeTache;
import ma.projet.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class EmployeTacheService implements IDao<EmployeTache> {
    @Override
    public boolean create(EmployeTache o) {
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

    // Stubbing other methods
    @Override
    public boolean delete(EmployeTache o) {
        return false;
    }

    @Override
    public boolean update(EmployeTache o) {
        return false;
    }

    @Override
    public EmployeTache findById(int id) {
        return null;
    }

    @Override
    public List<EmployeTache> findAll() {
        return null;
    }
}
