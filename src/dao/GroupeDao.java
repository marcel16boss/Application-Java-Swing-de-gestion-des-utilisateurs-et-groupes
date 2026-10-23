/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import entite.Groupe;
import entite.Utilisateur;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;
import util.ObjetNotFoundException;

/**
 *
 * @author Marcelineux
 */
public class GroupeDao {
    
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("jpaPU");

    public GroupeDao(){
        
    }
    
    public void ajouter(Groupe groupe){
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try{
            transaction.begin();
            em.persist(groupe);
            transaction.commit();
        }catch(Exception e){
            if (transaction.isActive()){
                transaction.rollback();
            }
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de l'ajout du groupe : "+e.getMessage(),e);
        }finally{
            em.close();
        }
        
    }   
    
    public Groupe trouver(Integer id){
        EntityManager em = emf.createEntityManager();
        try{
            Groupe groupe = em.find(Groupe.class, id);
            if(groupe == null){
                throw new ObjetNotFoundException("Aucun groupe trouvé avec l'id: "+String.valueOf(id)); 
            }
            return groupe;
        }catch(ObjetNotFoundException e){
            throw new RuntimeException(e.getMessage(),e);
        }catch(Exception e){
            e.printStackTrace();
            throw new RuntimeException("Erreur technique lors de la recherche du groupe (id"+ id + ") : "+e.getMessage(),e);
        }finally{
            em.close();
        }
    }
    
    public void modifier (Groupe groupe){
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        
        try{
            transaction.begin();
            em.merge(groupe);
            transaction.commit();
        }catch(Exception e){
            if(transaction.isActive()){
                transaction.rollback();
            }
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la modification du groupe : "+e.getMessage(),e);
        }finally{
            em.close();
        }
    }
    
    public void supprimer(Groupe groupe){
        this.supprimer(groupe.getId());
    }
    
    public void supprimer(Integer id){
        EntityManager em = emf.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        
        try{
            transaction.begin();
            Groupe groupe = em.find(Groupe.class, id);
            if(groupe == null){
                transaction.rollback();
                throw new RuntimeException("Aucun groupe trouvé avec l'id : "+ String.valueOf(id));
            }
            for(Utilisateur u : groupe.getUtilisateurs()){
                u.setGroupe(null);
            }
            em.remove(groupe);
            transaction.commit();
            System.out.println("Le Groupe "+groupe.getNom()+" avec l'id "+ id+" a bien été supprimé.");
        }catch(RuntimeException e){
            if (transaction.isActive()){
                transaction.rollback();
            }     
            throw e;
        }catch(Exception e){
            if (transaction.isActive()){
                transaction.rollback();
            }            
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la suppression du groupe : "+e.getMessage(),e);
            
        }finally{
            em.close();
        }
    }
    
    public List<Groupe> lister(){
        EntityManager em = emf.createEntityManager();
        try{
            TypedQuery<Groupe> query = em.createQuery(
            "SELECT g FROM Groupe g", Groupe.class);
            return query.getResultList();
        }catch(Exception e){
            e.printStackTrace();
            return new ArrayList<>();
        }finally{
            em.close();
        }
    }
}