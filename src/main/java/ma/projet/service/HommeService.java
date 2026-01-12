package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.exo3.Homme;
import ma.projet.exo3.Femme;
import ma.projet.exo3.Mariage;
import ma.projet.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class HommeService implements IDao<Homme> {

    @Override
    public boolean create(Homme o) {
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
    public boolean delete(Homme o) {
        return false;
    }

    @Override
    public boolean update(Homme o) {
        return false;
    }

    @Override
    public Homme findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return session.get(Homme.class, id);
    }

    @Override
    public List<Homme> findAll() {
        return null;
    }

    public List<Femme> epousesEntreDates(Homme h, Date d1, Date d2) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session
                    .createQuery(
                            "select m.femme from Mariage m where m.homme.id = :id and m.dateDebut between :d1 and :d2")
                    .setParameter("id", h.getId())
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .list();
        } finally {
            session.close();
        }
    }

    public List<Homme> hommesMariesQuatreFemmes(Date d1, Date d2) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return session.createQuery(
                "select h from Homme h join h.mariages m where m.dateDebut between :d1 and :d2 group by h having count(m) >= 4")
                .setParameter("d1", d1)
                .setParameter("d2", d2)
                .list();
    }

    // Afficher les mariages d’un homme donné
    public void afficherMariages(Homme h) {
        // Reload Homme to get Mariages to avoid LazyInitEx if passed detached object
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Homme homme = session.get(Homme.class, h.getId()); // Re-attach
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            System.out.println("Nom : " + homme.getNom().toUpperCase() + " " + homme.getPrenom());

            List<Mariage> enCours = new ArrayList<>();
            List<Mariage> echoues = new ArrayList<>();

            for (Mariage m : homme.getMariages()) {
                if (m.getDateFin() == null) {
                    enCours.add(m);
                } else {
                    echoues.add(m);
                }
            }

            System.out.println("Mariages En Cours :");
            int i = 1;
            for (Mariage m : enCours) {
                System.out.println(i++ + ". Femme : " + m.getFemme().getNom() + " " + m.getFemme().getPrenom()
                        + "   Date Début : " + sdf.format(m.getDateDebut()) + "    Nbr Enfants : " + m.getNbrEnfant());
            }

            System.out.println("\nMariages échoués :");
            i = 1;
            for (Mariage m : echoues) {
                System.out.println(i++ + ". Femme : " + m.getFemme().getNom() + " " + m.getFemme().getPrenom()
                        + "   Date Début : " + sdf.format(m.getDateDebut()) + "    Date Fin : "
                        + sdf.format(m.getDateFin()) + "    Nbr Enfants : " + m.getNbrEnfant());
            }

        } finally {
            session.close();
        }
    }
}
