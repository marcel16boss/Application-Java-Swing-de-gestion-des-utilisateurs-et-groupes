/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation.controleur;

import entite.Utilisateur;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import presentation.vue.UtilisateurGestionUI;
import service.UtilisateurService;

/**
 *
 * @author Marcelineux
 */
public class UtilisateurGestionControleur {
    private UtilisateurService service;
    private UtilisateurControleur utilisateurControleur;
    
    public UtilisateurGestionControleur(){
        this.service = new UtilisateurService();
        this.utilisateurControleur = new UtilisateurControleur();
    }
    
    public void gerer(){
        
        UtilisateurGestionUI liste = new UtilisateurGestionUI(service.lister());
        liste.getBoutonAjouter().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                utilisateurControleur.ajouter();
                liste.rafraichir(service.lister());
            }
        });
        
        liste.getBoutonModifier().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                Utilisateur selection = liste.getUtilisateurSelectionne();
                if(selection == null){
                    JOptionPane.showMessageDialog(liste,
                            "Veuillez sélectionner un utilisateur.",
                            "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                utilisateurControleur.modifier(selection.getId());
                liste.rafraichir(service.lister());
            }
        });
        
        liste.getBoutonSupprimer().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                Utilisateur selection = liste.getUtilisateurSelectionne();
                if(selection == null){
                    JOptionPane.showMessageDialog(liste,
                            "Veuillez sélectionner un utilisateur.",
                            "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                utilisateurControleur.supprimer(selection.getId());
                liste.rafraichir(service.lister());
            }
        });
        
        liste.setVisible(true);
    }
}
