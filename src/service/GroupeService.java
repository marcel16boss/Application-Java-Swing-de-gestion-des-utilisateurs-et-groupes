/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.GroupeDao;
import entite.Groupe;
import java.util.List;

/**
 *
 * @author Marcelineux
 */
public class GroupeService {
    private final GroupeDao dao;
    
    public GroupeService(){
        this.dao = new GroupeDao();
    }
    
    public void ajouter(Groupe groupe){
        this.dao.ajouter(groupe);
    }
    
    public Groupe trouver(Integer id){
        return this.dao.trouver(id);
    }
    
    public void modifier(Groupe groupe){
        this.dao.modifier(groupe);
    }
    
    public void supprimer(Groupe groupe) throws Exception{
            this.dao.supprimer(groupe);
    }
    
    public void supprimer(Integer id) throws Exception{
        this.dao.supprimer(id);
    }
    public List<Groupe>lister(){
        return this.dao.lister();
    }
    
}
