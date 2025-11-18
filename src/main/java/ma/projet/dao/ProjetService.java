package ma.projet.dao;

import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.classes.EmployeTache;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class ProjetService implements IDao<Projet> {
    
    @Override
    public boolean create(Projet o) {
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
    public boolean update(Projet o) {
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
    public boolean delete(Projet o) {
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
    public Projet findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Projet.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    @Override
    public List<Projet> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Projet> query = session.createQuery("FROM Projet", Projet.class);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    /**
     * Affiche la liste des tâches planifiées pour un projet
     */
    public void afficherTachesPlanifieesPourProjet(int projetId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Projet projet = session.get(Projet.class, projetId);
            if (projet == null) {
                System.out.println("Projet avec l'ID " + projetId + " n'existe pas.");
                return;
            }
            
            System.out.println("Projet ID: " + projet.getId() + 
                             ", Nom: " + projet.getNom() + 
                             ", Date début: " + projet.getDateDebut() + 
                             ", Date fin: " + projet.getDateFin());
            System.out.println("Liste des tâches planifiées:");
            System.out.println("Num\tNom\t\tDate Début\tDate Fin\tPrix");
            
            Query<Tache> query = session.createQuery(
                "SELECT t FROM Tache t WHERE t.projet.id = :projetId",
                Tache.class
            );
            query.setParameter("projetId", projetId);
            List<Tache> taches = query.list();
            
            if (taches.isEmpty()) {
                System.out.println("Aucune tâche planifiée.");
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
     * Affiche la liste des tâches réalisées avec les dates réelles
     */
    public void afficherTachesRealiseesAvecDatesReelles(int projetId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Projet projet = session.get(Projet.class, projetId);
            if (projet == null) {
                System.out.println("Projet avec l'ID " + projetId + " n'existe pas.");
                return;
            }
            
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMMM yyyy", Locale.FRENCH);
            SimpleDateFormat dateFormatSimple = new SimpleDateFormat("dd/MM/yyyy");
            
            System.out.println("Projet : " + projet.getId() + 
                             "\tNom : " + projet.getNom() + 
                             "\tDate début : " + dateFormat.format(projet.getDateDebut()));
            System.out.println("Liste des tâches:");
            System.out.println("Num\tNom\t\t\tDate Début Réelle\tDate Fin Réelle");
            
            Query<EmployeTache> query = session.createQuery(
                "SELECT et FROM EmployeTache et WHERE et.tache.projet.id = :projetId",
                EmployeTache.class
            );
            query.setParameter("projetId", projetId);
            List<EmployeTache> employeTaches = query.list();
            
            if (employeTaches.isEmpty()) {
                System.out.println("Aucune tâche réalisée.");
            } else {
                for (EmployeTache et : employeTaches) {
                    System.out.printf("%d\t%-15s\t%s\t\t%s%n",
                        et.getTache().getId(),
                        et.getTache().getNom(),
                        dateFormatSimple.format(et.getDateDebutReelle()),
                        dateFormatSimple.format(et.getDateFinReelle())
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

