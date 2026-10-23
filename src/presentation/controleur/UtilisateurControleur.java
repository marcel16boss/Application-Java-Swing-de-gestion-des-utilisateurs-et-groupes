/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation.controleur;

import entite.Groupe;
import entite.Utilisateur;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import presentation.vue.UtilisateurUI;
import service.GroupeService;
import service.UtilisateurService;

/**
 *
 * @author Marcelineux
 */
public class UtilisateurControleur {
    private UtilisateurService service;
    private GroupeService groupeService;
    
    public UtilisateurControleur(){
        this.service = new UtilisateurService();
        this.groupeService = new GroupeService();
    }
    
    public void ajouter(){
        List<Groupe> groupes = groupeService.lister();
        if(groupes.isEmpty()){
            JOptionPane.showMessageDialog(null,
                    "Aucun groupe n'existe encore. Créer d'abord un groupe",
                    "Erreur", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        Utilisateur utilisateur = new Utilisateur();
        UtilisateurUI utilisateurUI = new UtilisateurUI(utilisateur, groupes);
        
        utilisateurUI.getBoutonEnregistrer().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                utilisateurUI.modifierUtilisateur();
                Utilisateur u = utilisateurUI.getUtilisateur();
                
                if (u.getNom() == null || u.getNom().isEmpty() || 
                        u.getIdentifiant() == null || u.getIdentifiant().isEmpty()){
                    JOptionPane.showMessageDialog(utilisateurUI,
                            "Veuillez renseigner au moins le nom et l'identifiant.",
                            "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                
                try{
                    service.ajouter(u);
                    JOptionPane.showMessageDialog(utilisateurUI,
                            "Utilisateur enregistré avec succès !","Succès",
                            JOptionPane.INFORMATION_MESSAGE);
                    utilisateurUI.dispose();
                }catch(Exception e){
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(utilisateurUI,
                            "Erreur lors de l'enregistrement : "+e.getMessage(),
                            "Erreur",JOptionPane.ERROR_MESSAGE);
                }
               
            }
        });
        utilisateurUI.getBoutonAnnuler().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                utilisateurUI.dispose();
            }
        });
        utilisateurUI.setVisible(true);
    }
    
    public void modifier(Integer id){
        Utilisateur utilisateur;
        try{
            utilisateur = service.trouver(id);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null,
                    "Erreur lors de la recherche de l'utilisateur : "+e.getMessage(),
            "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        List<Groupe> groupes = groupeService.lister();
        UtilisateurUI utilisateurUI = new UtilisateurUI(utilisateur, groupes);
        utilisateurUI.getBoutonEnregistrer().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                utilisateurUI.modifierUtilisateur();
                Utilisateur u = utilisateurUI.getUtilisateur();
                try{
                service.modifier(u);
                JOptionPane.showMessageDialog(utilisateurUI,
                        "Utilisateur modifié avec succès",
                        "Succès",JOptionPane.INFORMATION_MESSAGE);
                utilisateurUI.dispose();
                }catch(Exception e){
                    JOptionPane.showMessageDialog(utilisateurUI,
                            "Erreur lors de la modification de l'utilisateur : "+e.getMessage(),
                            "Errreur", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        utilisateurUI.getBoutonAnnuler().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                utilisateurUI.dispose();
            }
        });
        utilisateurUI.setVisible(true);
    }
    
    public void supprimer(Integer id){
        try{
            service.supprimer(id);
            JOptionPane.showMessageDialog(null,
                    "Utilisateur supprimé avec succès.",
                    "Succès",JOptionPane.INFORMATION_MESSAGE);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null,
                    "Erreur lors de la suppression  : ",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
        }
        
    }
    
    public void lister(){
        List<Utilisateur> utilisateurs = service.lister();
        if(utilisateurs.isEmpty()){
            System.out.println("Aucun utilisateur enregistré.");
        }
        for (Utilisateur u : utilisateurs){
            System.out.println(u);
        }
    }
}
