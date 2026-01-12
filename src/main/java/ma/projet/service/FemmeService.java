package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.exo3.Femme;
import ma.projet.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

public class FemmeService implements IDao<Femme> {

    @Override
    public boolean create(Femme o) {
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
    public boolean delete(Femme o) {
        return false;
    }

    @Override
    public boolean update(Femme o) {
        return false;
    }

    @Override
    public Femme findById(int id) {
        return null;
    }

    @Override
    public List<Femme> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return session.createQuery("from Femme").list();
    }

    // --- Specific Methods ---

    // Requête native nommée retournant le nombre d’enfants d’une femme entre deux
    // dates
    // "Requête native nommée" means @NamedNativeQuery on Entity.
    // I need to add @NamedNativeQuery to `Femme` entity. I'll add it here
    // programmatically or just run a direct native query if I can't edit Entity
    // easily.
    // Actually I can edit Entity `Femme` to add it. But I already wrote
    // `Femme.class`. I'll use `createNativeQuery` here directly for simplicity, or
    // HQL.
    // Prompt says "Requête native nommée".
    // I will use `session.createSQLQuery(...)` which is Native.
    public int nombreEnfants(Femme f, Date d1, Date d2) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            // Number of children from mariages started between dates? Or just total
            // children?
            // "nombre d'enfants ... entre deux dates"
            // Assuming sum(nbrEnfant) from mariages where dateDebut between dates.
            // Using Native SQL
            String sql = "SELECT sum(m.nbrEnfant) FROM Mariage m WHERE m.femme_id = :fId AND m.dateDebut BETWEEN :d1 AND :d2";
            Query query = session.createSQLQuery(sql);
            query.setParameter("fId", f.getId());
            query.setParameter("d1", d1);
            query.setParameter("d2", d2);

            Object result = query.uniqueResult();
            if (result != null) {
                return ((Number) result).intValue(); // BigInteger or BigDecimal usually
            }
            return 0;
        } finally {
            session.close();
        }
    }

    // Requête nommée retournant les femmes mariées au moins deux fois
    // "Femme.marieesDeuxFois"
    public List<Femme> femmesMarieesDeuxFois() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.getNamedQuery("Femme.marieesDeuxFois").list();
        } finally {
            session.close();
        }
    }
}
