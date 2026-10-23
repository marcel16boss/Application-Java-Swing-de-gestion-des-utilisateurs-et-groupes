/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entite.Utilisateur;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;
import util.ObjetNotFoundException;

/**
 *
 * @author Marcelineux
 */
public class UtilisateurDao {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpaPU");
    
    public UtilisateurDao(){
        
    }
    
    public void ajouter(Utilisateur utilisateur){
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try{
           transaction.begin();
           em.persist(utilisateur);
           transaction.commit();
        }catch(Exception e){
            if(transaction.isActive()){
                transaction.rollback();
            }
            e.printStackTrace();
            throw new RuntimeException ("Erreur lors de l'ajout de l'utilisateur : "+ e.getMessage(),e);
        }finally{
            em.close();
        }
    }
    
    
    public Utilisateur trouver(Integer id){
        EntityManager em = emf.createEntityManager();
        try{
            Utilisateur user = em.find(Utilisateur.class, id);
            if (user == null){
                throw new ObjetNotFoundException("Aucun utilisateur trouvé avec l'id : "+ id);
            }
            return user;
        }catch(ObjetNotFoundException e){
            throw new RuntimeException(e.getMessage(),e);
        }catch(Exception e){
            e.printStackTrace();
            throw new RuntimeException("Erreur technique lors de la recherche de l'utilisateur ("+id + ") : "+e.getMessage(),e);
        }finally{
            em.close();
        }
    }
    
    public Utilisateur trouver(String identifiant){
        EntityManager em = emf.createEntityManager();
        try{
            TypedQuery<Utilisateur> query = em.createQuery(
                    "SELECT u FROM Utilisateur u WHERE u.identifiant = :identifiant",Utilisateur.class);
            query.setParameter("identifiant", identifiant);
            return query.getSingleResult();
        }catch(NoResultException e){
            return null;
        }catch(Exception e){
            e.printStackTrace();
            throw new RuntimeException("Erreur technique lors de la recherche de l'utilisateur(identifiant "+identifiant+") : "+e.getMessage(),e);
        }finally{
            em.close();
        }
    }
    
    public void modifier(Utilisateur utilisateur){
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try{
           transaction.begin();
           Utilisateur user = em.merge(utilisateur);
           transaction.commit();
        }catch(Exception e){
            if(transaction.isActive()){
            transaction.rollback();
            }
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la modification de l'utilisateur : " + e.getMessage(),e);
        }finally{
            em.close();
        }
    }
    
    public void supprimer(Utilisateur utilisateur){
        this.supprimer(utilisateur.getId());
    }
    
    public void supprimer(Integer id){
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try{
            transaction.begin();
            Utilisateur user = em.find(Utilisateur.class,id);
            if (user == null){
                transaction.rollback();
                throw new RuntimeException ("Aucun utilisateur trouvé avec l'id : "+String.valueOf(id));
            }
            em.remove(user);
            transaction.commit();
            System.out.println("L'utilisateur "+user.getNom()+ " avec l'id "+ id +" a bien été supprimé.");
        }catch(Exception e){
            if (transaction.isActive()){
                transaction.rollback();
            }
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la suppression de l'utilisateur : "+ e.getMessage(),e);
        }finally{
            em.close();
        }
    }
    
    public List<Utilisateur> lister(){
        EntityManager em = emf.createEntityManager();
        try{
            TypedQuery<Utilisateur> query = em.createQuery(
            "SELECT u FROM Utilisateur u", Utilisateur.class);
            return query.getResultList();
        }catch(Exception e){
            e.printStackTrace();
            return new ArrayList<>();
        }finally{
            em.close();
        }
    }
}