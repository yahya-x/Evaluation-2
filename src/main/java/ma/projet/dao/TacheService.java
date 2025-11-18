package ma.projet.dao;

import ma.projet.classes.Tache;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.Date;
import java.util.List;

public class TacheService implements IDao<Tache> {
    
    @Override
    public boolean create(Tache o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.save(o);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }
    
    @Override
    public boolean update(Tache o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.update(o);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }
    
    @Override
    public boolean delete(Tache o) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.delete(o);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            session.close();
        }
    }
    
    @Override
    public Tache findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Tache.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    @Override
    public List<Tache> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Tache> query = session.createQuery("FROM Tache", Tache.class);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    /**
     * Affiche les tâches dont le prix est supérieur à 1000 DH (requête nommée)
     */
    public void afficherTachesPrixSuperieur1000() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Tache> query = session.createNamedQuery("Tache.findByPrixSuperieur", Tache.class);
            query.setParameter("prix", 1000.0);
            List<Tache> taches = query.list();
            
            System.out.println("Tâches avec prix supérieur à 1000 DH:");
            System.out.println("Num\tNom\t\tDate Début\tDate Fin\tPrix");
            
            if (taches.isEmpty()) {
                System.out.println("Aucune tâche trouvée.");
            } else {
                for (Tache t : taches) {
                    System.out.printf("%d\t%s\t\t%s\t%s\t%.2f DH%n",
                        t.getId(),
                        t.getNom(),
                        t.getDateDebut(),
                        t.getDateFin(),
                        t.getPrix()
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    /**
     * Affiche les tâches réalisées entre deux dates
     */
    public void afficherTachesRealiseesEntreDates(Date dateDebut, Date dateFin) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Tache> query = session.createQuery(
                "SELECT DISTINCT t FROM Tache t " +
                "JOIN t.employeTaches et " +
                "WHERE et.dateDebutReelle >= :dateDebut AND et.dateFinReelle <= :dateFin",
                Tache.class
            );
            query.setParameter("dateDebut", dateDebut);
            query.setParameter("dateFin", dateFin);
            List<Tache> taches = query.list();
            
            System.out.println("Tâches réalisées entre " + dateDebut + " et " + dateFin + ":");
            System.out.println("Num\tNom\t\tDate Début\tDate Fin\tPrix");
            
            if (taches.isEmpty()) {
                System.out.println("Aucune tâche trouvée.");
            } else {
                for (Tache t : taches) {
                    System.out.printf("%d\t%s\t\t%s\t%s\t%.2f DH%n",
                        t.getId(),
                        t.getNom(),
                        t.getDateDebut(),
                        t.getDateFin(),
                        t.getPrix()
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}

