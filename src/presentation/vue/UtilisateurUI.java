/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation.vue;

import entite.Groupe;
import entite.Utilisateur;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 *
 * @author Marcelineux
 */
public class UtilisateurUI extends JDialog{
    
    private final Utilisateur utilisateur;
    private JTextField identifiant;
    private JTextField nom;
    private JTextField prenom;
    private JTextField motDePasse;
    private JComboBox<Groupe> groupe;
    private JButton boutonEnregistrer;
    private JButton boutonAnnuler;
    
    public UtilisateurUI (Utilisateur utilisateur, List<Groupe> groupes){
        super((Frame) null, true);
        this.utilisateur= utilisateur;
        this.setTitle("Utilisateur");
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setSize(500,700);
        
        GridBagLayout layout = new GridBagLayout();
        GridBagConstraints c = new GridBagConstraints();
        
        this.setLayout(layout);
        nom = new JTextField(25);
        prenom = new JTextField(25);
        identifiant = new JTextField(25);
        motDePasse = new JPasswordField(25);
        
        DefaultComboBoxModel<Groupe> modele = new DefaultComboBoxModel<>();
        for (Groupe g : groupes){
            modele.addElement(g);
        }
        groupe = new JComboBox<>(modele);
        
        groupe.setRenderer(new DefaultListCellRenderer(){
            public Component getListCellRendererComponent(JList<?>list, Object value,
                    int index, boolean isSelected, boolean celHasFocus){
                super.getListCellRendererComponent(list, value, index, isSelected, celHasFocus);
                if(value instanceof Groupe){
                    setText(((Groupe) value).getNom());
                }
                return this;
            }
        });
        boutonEnregistrer = new JButton("Enregistrer");
        boutonAnnuler = new JButton("Annuler");
        
        int ligne = 0;
        
        c.gridwidth = 1;
        c.gridx = 0;
        c.gridy = ligne;
        c.insets = new Insets(5,5,5,5);
        this.add(new JLabel("Nom"),c);
        c.gridx = 1;
        this.add(nom,c);
        ligne++;
        
        c.gridx = 0;
        c.gridy = ligne;
        this.add(new JLabel("Prenom"),c);
        c.gridx = 1;
        this.add(prenom,c);
        ligne++;
        
        c.gridx = 0;
        c.gridy = ligne;
        this.add(new JLabel("Identifiant"),c);
        c.gridx = 1;
        this.add(identifiant, c);
        ligne++;
        
        c.gridx = 0;
        c.gridy = ligne;
        this.add(new JLabel("Mot de passe"),c);
        c.gridx = 1;
        this.add(motDePasse, c);
        ligne++;
        
        c.gridx = 0;
        c.gridy = ligne;
        this.add(new JLabel("Groupe"),c);
        c.gridx = 1;
        c.gridwidth = 2;
        this.add(groupe,c);
        ligne++;
        
        c.gridx = 0;
        c.gridy =2;
        
        c.gridx = 0;
        c.gridy = ligne;
        c.gridwidth =2;
        JPanel panelBoutons = new JPanel(new FlowLayout());
        panelBoutons.add(boutonEnregistrer);
        panelBoutons.add(boutonAnnuler);
        this.add(panelBoutons,c);
        this.afficher();
    }
    
    public void modifierUtilisateur(){
        this.utilisateur.setNom(nom.getText());
        this.utilisateur.setPrenom(prenom.getText());
        this.utilisateur.setIdentifiant(identifiant.getText());
        this.utilisateur.setMotDePasse(motDePasse.getText());
        this.utilisateur.setGroupe((Groupe)groupe.getSelectedItem());
    }
    private void afficher(){
        if(this.utilisateur.getNom() != null){
            this.nom.setText(this.utilisateur.getNom());

        }
        if(this.utilisateur.getPrenom() != null){
            this.prenom.setText(this.utilisateur.getPrenom());
        }
        if (this.utilisateur.getIdentifiant() != null){
            this.identifiant.setText(this.utilisateur.getIdentifiant());
            
        }
        if(this.utilisateur.getGroupe() != null){
            this.groupe.setSelectedItem(this.utilisateur.getGroupe());
        }
    }
    
    public Utilisateur getUtilisateur(){
        return this.utilisateur;
    }
    
    public JButton getBoutonEnregistrer(){
        return this.boutonEnregistrer;
    }
    
    public JButton getBoutonAnnuler(){
        return this.boutonAnnuler;
    }
    
}
