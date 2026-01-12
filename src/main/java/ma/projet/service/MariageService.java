package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.exo3.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class MariageService implements IDao<Mariage> {

    @Override
    public boolean create(Mariage o) {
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
    public boolean delete(Mariage o) {
        return false;
    }

    @Override
    public boolean update(Mariage o) {
        return false;
    }

    @Override
    public Mariage findById(int id) {
        return null;
    }

    @Override
    public List<Mariage> findAll() {
        return null;
    }
}
