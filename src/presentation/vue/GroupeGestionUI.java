/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentation.vue;

import entite.Groupe;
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
import javax.swing.ListSelectionModel;

/**
 *
 * @author Marcelineux
 */
public class GroupeGestionUI extends JFrame {
    private JList<Groupe> liste;
    private DefaultListModel<Groupe> modele;
    private JButton boutonAjouter;
    private JButton boutonModifier;
    private JButton boutonSupprimer;
    
    public GroupeGestionUI (List<Groupe> groupes){
        this.setTitle("Gestion des groupes");
        this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        this.setSize(400,350);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout(10,10));
        
        modele = new DefaultListModel<>();
        liste = new JList<>(modele);
        liste.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        liste.setCellRenderer(new DefaultListCellRenderer(){
        public Component getListCellRendererComponent(JList<?> list,Object value, int index,
                boolean isSelected, boolean cellHasFocus){
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof Groupe){
                setText((index+1)+"-     " +((Groupe)value).getNom());
            }
            return this;
        }
        });
        
        this.rafraichir(groupes);
        JScrollPane scroll = new JScrollPane(liste);
        this.add(scroll, BorderLayout.CENTER);
        
        boutonAjouter = new JButton("Ajouter");
        boutonModifier = new JButton("Modifier");
        boutonSupprimer = new JButton("Supprimer");
        
        JPanel boutons = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        boutons.add(boutonAjouter);
        boutons.add(boutonModifier);
        boutons.add(boutonSupprimer);
        this.add(boutons, BorderLayout.SOUTH);
        
        
    }
    
    public void rafraichir(List<Groupe> groupes){
        modele.clear();
        for (Groupe g : groupes){
            modele.addElement(g);
        }
    }
    
    public Groupe getGroupeSelectionne(){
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