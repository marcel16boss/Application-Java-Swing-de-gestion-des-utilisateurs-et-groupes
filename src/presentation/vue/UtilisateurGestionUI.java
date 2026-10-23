/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation.vue;

import entite.Utilisateur;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.util.List;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

/**
 *
 * @author Marcelineux
 */
public class UtilisateurGestionUI extends JFrame{
    private JList<Utilisateur> liste;
    private DefaultListModel<Utilisateur> modele;
    private JButton boutonAjouter;
    private JButton boutonModifier;
    private JButton boutonSupprimer;
    
    public UtilisateurGestionUI(List<Utilisateur> utilisateurs){
        this.setTitle("Gestion des utilisateurs");
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setSize(420, 350);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout(10, 10));
        
        modele = new DefaultListModel<>();
        liste = new JList<>(modele);
        
        liste.setCellRenderer(new DefaultListCellRenderer(){
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus){
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if(value instanceof Utilisateur){
                    Utilisateur u = (Utilisateur)value;
                    setText((index+1)+ "-   " + u.getNom()+ "   "+ u.getPrenom()+ "     (" + u.getIdentifiant()+")");
                }
                return this;
            }
        });
        this.rafraichir(utilisateurs);
        
        JScrollPane scroll = new JScrollPane(liste);
        this.add(scroll, BorderLayout.CENTER);
        
        boutonAjouter = new JButton("Ajouter");
        boutonModifier = new JButton("Modifier");
        boutonSupprimer = new JButton("Supprimer");
        
        JPanel boutons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        boutons.add(boutonAjouter);
        boutons.add(boutonModifier);
        boutons.add(boutonSupprimer);
        this.add(boutons, BorderLayout.SOUTH);
    }
    
    public void rafraichir(List<Utilisateur> utilisateurs){
        modele.clear();
        for(Utilisateur u : utilisateurs){
            modele.addElement(u);
        }
    }
    
    public Utilisateur getUtilisateurSelectionne(){
        return liste.getSelectedValue();
    }
    
    public JButton getBoutonAjouter(){
        return boutonAjouter;
    }
    
    public JButton getBoutonModifier(){
        return boutonModifier;
    }
    
    public JButton getBoutonSupprimer(){
        return boutonSupprimer;
    }
}