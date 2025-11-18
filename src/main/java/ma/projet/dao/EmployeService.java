package ma.projet.dao;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class EmployeService implements IDao<Employe> {
    
    @Override
    public boolean create(Employe o) {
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
    public boolean update(Employe o) {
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
    public boolean delete(Employe o) {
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
    public Employe findById(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.get(Employe.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    @Override
    public List<Employe> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Employe> query = session.createQuery("FROM Employe", Employe.class);
            return query.list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            session.close();
        }
    }
    
    /**
     * Affiche la liste des tâches réalisées par un employé
     */
    public void afficherTachesRealiseesParEmploye(int employeId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Employe employe = session.get(Employe.class, employeId);
            if (employe == null) {
                System.out.println("Employé avec l'ID " + employeId + " n'existe pas.");
                return;
            }
            
            System.out.println("Employé: " + employe.getPrenom() + " " + employe.getNom());
            System.out.println("Liste des tâches réalisées:");
            System.out.println("Num\tNom\t\tDate Début Réelle\tDate Fin Réelle");
            
            Query<EmployeTache> query = session.createQuery(
                "SELECT et FROM EmployeTache et WHERE et.employe.id = :employeId",
                EmployeTache.class
            );
            query.setParameter("employeId", employeId);
            List<EmployeTache> employeTaches = query.list();
            
            if (employeTaches.isEmpty()) {
                System.out.println("Aucune tâche réalisée.");
            } else {
                for (EmployeTache et : employeTaches) {
                    System.out.printf("%d\t%s\t\t%s\t\t%s%n",
                        et.getTache().getId(),
                        et.getTache().getNom(),
                        et.getDateDebutReelle(),
                        et.getDateFinReelle()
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
     * Affiche la liste des projets gérés par un employé
     */
    public void afficherProjetsGeresParEmploye(int employeId) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Employe employe = session.get(Employe.class, employeId);
            if (employe == null) {
                System.out.println("Employé avec l'ID " + employeId + " n'existe pas.");
                return;
            }
            
            System.out.println("Employé: " + employe.getPrenom() + " " + employe.getNom());
            System.out.println("Liste des projets gérés:");
            
            Query<Projet> query = session.createQuery(
                "SELECT p FROM Projet p WHERE p.chefProjet.id = :employeId",
                Projet.class
            );
            query.setParameter("employeId", employeId);
            List<Projet> projets = query.list();
            
            if (projets.isEmpty()) {
                System.out.println("Aucun projet géré.");
            } else {
                for (Projet p : projets) {
                    System.out.println("Projet ID: " + p.getId() + 
                                     ", Nom: " + p.getNom() + 
                                     ", Date début: " + p.getDateDebut() + 
                                     ", Date fin: " + p.getDateFin());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}

