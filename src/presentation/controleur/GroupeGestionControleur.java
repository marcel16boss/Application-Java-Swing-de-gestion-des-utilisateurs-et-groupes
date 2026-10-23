/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation.controleur;

import entite.Groupe;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import presentation.vue.GroupeGestionUI;
import service.GroupeService;

/**
 *
 * @author Marcelineux
 */
public class GroupeGestionControleur {
    private GroupeService service;
    private GroupeControleur groupeControleur;
    
    public GroupeGestionControleur(){
        this.service = new GroupeService();
        this.groupeControleur = new GroupeControleur();
    }
    
    public void gerer(){
        GroupeGestionUI liste = new GroupeGestionUI(service.lister());
        
        liste.getBoutonAjouter().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ar){
                groupeControleur.ajouter();
                liste.rafraichir(service.lister());
            }
        });
        
        liste.getBoutonModifier().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                Groupe selection = liste.getGroupeSelectionne();
                if (selection == null){
                    JOptionPane.showMessageDialog(liste,
                            "Veuillez sélectionner un groupe",
                            "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                groupeControleur.modifier(selection.getId());
                liste.rafraichir(service.lister());
            }
        });
        
        liste.getBoutonSupprimer().addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae){
                Groupe selection = liste.getGroupeSelectionne();
                if (selection == null){
                    JOptionPane.showMessageDialog(liste,
                            "Veuillez sélectionner un groupe.",
                            "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                groupeControleur.supprimer(selection.getId());
                liste.rafraichir(service.lister());
            }
        });
        liste.setVisible(true);
    }
}
