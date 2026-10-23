/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation.controleur;

import entite.Groupe;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import presentation.vue.GroupeUI;
import service.GroupeService;


/**
 *
 * @author Marcelineux
 */
public class GroupeControleur {
    private GroupeService service;
    
    public GroupeControleur(){
        this.service = new GroupeService();
    }
    
    public void ajouter(){
        Groupe groupe = new Groupe();
        GroupeUI groupeUI = new GroupeUI(groupe);
        
        groupeUI.getBoutonEnregistrer().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                groupeUI.modifierGroupe();
                Groupe g = groupeUI.getGroupe();
                
                if(g.getNom() == null || g.getNom().isEmpty()){
                    JOptionPane.showMessageDialog(groupeUI,
                            "Veuillez renseigner le nom du groupe.",
                            "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                try{
                    service.ajouter(g);
                    JOptionPane.showMessageDialog(groupeUI,
                            "Groupe enregistré avec succès !","Succès",
                            JOptionPane.INFORMATION_MESSAGE);
                    groupeUI.dispose();
                }catch(Exception e){
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(groupeUI,
                            "Erreur lors de l'enregistrement : "+e.getMessage(),
                            "Erreur",JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        groupeUI.getBoutonAnnuler().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                groupeUI.dispose();
            }
        });
        groupeUI.setVisible(true);
    }
    
    public void modifier(Integer id){
        Groupe groupe;
        try{
             groupe = service.trouver(id);
        }catch(Exception e){
                JOptionPane.showMessageDialog(null,
                        "Erreur lors de la recherche du groupe : "+e.getMessage(),
                        "Erreur",JOptionPane.ERROR_MESSAGE);
            return;
        }
            
        GroupeUI groupeUI = new GroupeUI(groupe);
       
        groupeUI.getBoutonEnregistrer().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                groupeUI.modifierGroupe();
                Groupe g = groupeUI.getGroupe();
                try{
                    service.modifier(g);
                    JOptionPane.showMessageDialog(groupeUI,
                            "Groupe modifié avec succès !", "Succès",
                            JOptionPane.INFORMATION_MESSAGE);
                    groupeUI.dispose();

                }catch(Exception e){
                    JOptionPane.showMessageDialog(groupeUI,
                            "Erreur lors de la modification : "+e.getMessage(),
                            "Erreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        groupeUI.getBoutonAnnuler().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                groupeUI.dispose();
            }
        });
        groupeUI.setVisible(true);
}
    
    public void supprimer(Integer id){
        try{
            service.supprimer(id);
            JOptionPane.showMessageDialog(null,
                    "Groupe supprimé avec succès.",
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null,
                    "Erreur lors de la suppression du groupe" +e.getMessage(),
                    "Erreur",JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void lister(){
        List<Groupe> groupes = service.lister();
        if (groupes.isEmpty()){
            System.out.println("Aucun groupe enregistré.");
            return;
        }
        for(Groupe g : groupes){
            System.out.println(g);
        }
        
    }
}
