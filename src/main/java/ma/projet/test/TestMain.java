package ma.projet.test;

import ma.projet.classes.*;
import ma.projet.dao.*;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestMain {
    public static void main(String[] args) {
        try {
            // Initialisation des services
            EmployeService employeService = new EmployeService();
            ProjetService projetService = new ProjetService();
            TacheService tacheService = new TacheService();
            EmployeTacheService employeTacheService = new EmployeTacheService();
            
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            
            System.out.println("=== TEST 1: Création des employés ===");
            // Création d'employés
            Employe emp1 = new Employe("Alami", "Ahmed", "0612345678");
            Employe emp2 = new Employe("Bennani", "Fatima", "0623456789");
            Employe emp3 = new Employe("Chakir", "Mohamed", "0634567890");
            
            employeService.create(emp1);
            employeService.create(emp2);
            employeService.create(emp3);
            System.out.println("Employés créés avec succès.\n");
            
            System.out.println("=== TEST 2: Création des projets ===");
            // Création de projets
            Projet proj1 = new Projet("Gestion de stock", 
                sdf.parse("2013-01-14"), 
                sdf.parse("2013-06-30"), 
                emp1);
            Projet proj2 = new Projet("Système de paiement", 
                sdf.parse("2013-02-01"), 
                sdf.parse("2013-08-31"), 
                emp2);
            
            projetService.create(proj1);
            projetService.create(proj2);
            System.out.println("Projets créés avec succès.\n");
            
            System.out.println("=== TEST 3: Création des tâches ===");
            // Création de tâches pour le projet 1
            Tache tache1 = new Tache("Analyse", 
                sdf.parse("2013-01-15"), 
                sdf.parse("2013-02-20"), 
                1500.0, 
                proj1);
            Tache tache2 = new Tache("Conception", 
                sdf.parse("2013-02-21"), 
                sdf.parse("2013-03-15"), 
                2000.0, 
                proj1);
            Tache tache3 = new Tache("Développement", 
                sdf.parse("2013-03-16"), 
                sdf.parse("2013-04-25"), 
                3000.0, 
                proj1);
            Tache tache4 = new Tache("Test", 
                sdf.parse("2013-04-26"), 
                sdf.parse("2013-05-15"), 
                800.0, 
                proj1);
            
            tacheService.create(tache1);
            tacheService.create(tache2);
            tacheService.create(tache3);
            tacheService.create(tache4);
            System.out.println("Tâches créées avec succès.\n");
            
            System.out.println("=== TEST 4: Création des assignations (EmployeTache) ===");
            // Création des assignations avec dates réelles
            EmployeTache et1 = new EmployeTache(
                sdf.parse("2013-02-10"), 
                sdf.parse("2013-02-20"), 
                emp2, 
                tache1);
            EmployeTache et2 = new EmployeTache(
                sdf.parse("2013-03-10"), 
                sdf.parse("2013-03-15"), 
                emp2, 
                tache2);
            EmployeTache et3 = new EmployeTache(
                sdf.parse("2013-04-10"), 
                sdf.parse("2013-04-25"), 
                emp3, 
                tache3);
            
            employeTacheService.create(et1);
            employeTacheService.create(et2);
            employeTacheService.create(et3);
            System.out.println("Assignations créées avec succès.\n");
            
            System.out.println("=== TEST 5: Afficher les tâches réalisées par un employé ===");
            employeService.afficherTachesRealiseesParEmploye(emp2.getId());
            System.out.println();
            
            System.out.println("=== TEST 6: Afficher les projets gérés par un employé ===");
            employeService.afficherProjetsGeresParEmploye(emp1.getId());
            System.out.println();
            
            System.out.println("=== TEST 7: Afficher les tâches planifiées pour un projet ===");
            projetService.afficherTachesPlanifieesPourProjet(proj1.getId());
            System.out.println();
            
            System.out.println("=== TEST 8: Afficher les tâches réalisées avec dates réelles ===");
            projetService.afficherTachesRealiseesAvecDatesReelles(proj1.getId());
            System.out.println();
            
            System.out.println("=== TEST 9: Afficher les tâches avec prix > 1000 DH ===");
            tacheService.afficherTachesPrixSuperieur1000();
            System.out.println();
            
            System.out.println("=== TEST 10: Afficher les tâches réalisées entre deux dates ===");
            Date dateDebut = sdf.parse("2013-02-01");
            Date dateFin = sdf.parse("2013-04-30");
            tacheService.afficherTachesRealiseesEntreDates(dateDebut, dateFin);
            System.out.println();
            
            System.out.println("=== TEST 11: Liste de tous les employés ===");
            List<Employe> employes = employeService.findAll();
            for (Employe e : employes) {
                System.out.println(e);
            }
            System.out.println();
            
            System.out.println("=== TEST 12: Liste de tous les projets ===");
            List<Projet> projets = projetService.findAll();
            for (Projet p : projets) {
                System.out.println(p);
            }
            System.out.println();
            
            System.out.println("=== TEST 13: Liste de toutes les tâches ===");
            List<Tache> taches = tacheService.findAll();
            for (Tache t : taches) {
                System.out.println(t);
            }
            
        } catch (ParseException e) {
            System.err.println("Erreur de parsing de date: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Erreur: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Fermeture de la SessionFactory
            ma.projet.util.HibernateUtil.shutdown();
        }
    }
}

