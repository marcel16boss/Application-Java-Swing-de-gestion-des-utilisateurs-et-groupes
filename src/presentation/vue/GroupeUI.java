/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation.vue;

import entite.Groupe;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author Marcelineux
 */
public class GroupeUI extends JDialog {
    private final Groupe groupe;
    
    private JTextField nom;
    private JTextField description;
    private JButton boutonEnregistrer;
    private JButton boutonAnnuler;
    
    public GroupeUI(Groupe groupe){
        super((Frame) null, true);
        this.groupe = groupe;
        this.setTitle("Groupe");
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setSize(500, 700);
        
        GridBagLayout layout = new GridBagLayout();
        this.setLayout(layout);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5,5,5,5);
        
        nom = new JTextField (25);
        description = new JTextField(25);
        boutonEnregistrer = new JButton("Enregistrer");
        boutonAnnuler = new JButton("Annuler");
        
        c.gridx = 0;
        c.gridy = 0;
        this.add(new JLabel("Nom"),c);
        
        c.gridx = 1;
        this.add(nom, c);
        c.gridx = 0;
        c.gridy = 1;
        this.add(new JLabel("Description"),c);
        
        c.gridx = 1;
        c.gridx = 1;
        this.add(description,c);
        
        JPanel panelBoutons = new JPanel(new FlowLayout());
        panelBoutons.add(boutonEnregistrer);
        panelBoutons.add(boutonAnnuler);
        
        c.gridx = 0;
        c.gridy = 2;
        c.gridwidth = 2;
        c.insets = new Insets(20,10,10,10);
        this.add(panelBoutons,c);
        this.afficher();
    }
    public void modifierGroupe(){
        this.groupe.setNom(nom.getText());
        this.groupe.setDescription(description.getText());
    }
    
    public void afficher(){
        this.nom.setText(this.groupe.getNom());
        this.description.setText(this.groupe.getDescription());
    }
    
    public Groupe getGroupe(){
        return this.groupe;
    }
    
    public JButton getBoutonEnregistrer(){
        return this.boutonEnregistrer;
    }
    
    public JButton getBoutonAnnuler(){
        return this.boutonAnnuler;
    }
}
