/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.UtilisateurDao;
import entite.Utilisateur;
import java.util.List;

/**
 *
 * @author Marcelineux
 */
public class UtilisateurService {
    private final UtilisateurDao dao;
    
    public UtilisateurService(){
        this.dao = new UtilisateurDao();
    }
    
    public void ajouter(Utilisateur utilisateur){
        this.dao.ajouter(utilisateur);
    }
    
    public Utilisateur trouver(Integer id){
        return dao.trouver(id);
    }
    
    public Utilisateur trouver(String identifiant){
        return this.dao.trouver(identifiant);
    }
    
    public void modifier(Utilisateur utilisateur){
        this.dao.modifier(utilisateur);
    }
    
    public void supprimer(Utilisateur utilisateur){
       this.dao.supprimer(utilisateur);
    }
    
    public void supprimer(Integer id){
        this.dao.supprimer(id);
    }
    
    public List<Utilisateur> lister(){
        return this.dao.lister();
    }
    
    
    
}
