/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jpa;
import dao.UtilisateurDao;
import entite.Groupe;
import entite.Utilisateur;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import javax.swing.JOptionPane;
import presentation.controleur.GroupeControleur;
import presentation.controleur.GroupeGestionControleur;
import presentation.controleur.UtilisateurGestionControleur;
import presentation.vue.UtilisateurUI;
/**
 *
 * @author Marcelineux
 */
public class Jpa {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {  
        // TODO code application logic here
//        test2();
//        UtilisateurDao u1 = new UtilisateurDao();
//        u1.supprimer(2);
//        Utilisateur utilisateur = new Utilisateur();
//        UtilisateurUI utilisateurUI = new UtilisateurUI(utilisateur);
//        utilisateurUI.ajouter(utilisateur);
//        System.out.println(a);
//        new GroupeControleur().ajouter();
//        new GroupeControleur().modifier(11);
//        new GroupeControleur().lister();
//        new GroupeControleur().supprimer(9);
//        new UtilisateurControleur().ajouter();
//        new UtilisateurControleur().modifier(11);
//        new UtilisateurControleur().supprimer(12);




//            new GroupeGestionControleur().gerer();
            new UtilisateurGestionControleur().gerer();
//        }
    }
    private static void test1(){
         EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpaPU");
        EntityManager em = emf.createEntityManager();
        
        Groupe g1 = new Groupe("Groupe 1", "Premier groupe");
        
        EntityTransaction transaction = em.getTransaction();
        try{
            transaction.begin();
            em.persist(g1);
            transaction.commit();
        }catch(Exception e){
            transaction.rollback();
        }finally{
            em.close();
        }
    }
    
    private static void test2(){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpaPU");
        EntityManager em = emf.createEntityManager();
        
        Groupe g1 = new Groupe("Groupe 2", "Deuxième groupe");
        Utilisateur utilisateur = new Utilisateur("MARCELINEEUX","Bg","blabla","1234",g1);
        
        EntityTransaction transaction = em.getTransaction();
        try{
            transaction.begin();
            em.persist(utilisateur);
            transaction.commit();
        }catch(Exception e){
            transaction.rollback();
        }finally{
            em.close();
        }
    }
    
    
}
