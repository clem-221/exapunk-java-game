package exapunks;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class Exapunk extends JFrame {
    JPanel zoneExecution = new JPanel(new BorderLayout());
    JPanel zoneEdition = new JPanel(new GridLayout(10,1, 0, 20));
    Zone_boutons zoneBoutons = new Zone_boutons();
    Editeur_de_texte exa_1 = new Editeur_de_texte();
    Editeur_de_texte exa_2 = new Editeur_de_texte();
    ZoneMission mission = new ZoneMission();


    public Exapunk(){
        super( "Exapunk");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(2000,1100);
        Container cf = getContentPane();
        
        /*Modification de la zone d'édition */
        zoneEdition.setOpaque(true); // Rend la zone d'édition opaque
        zoneEdition.setBackground(new Color(82, 104, 101)); // Définir la couleur RVB (82, 104, 101) comme couleur de fond 
         
        exa_1.setName("EXA 1");  
        exa_2.setName("EXA 2"); 
       

        zoneEdition.add(exa_1);
        zoneEdition.add(exa_2);
        zoneEdition.setBorder(BorderFactory.createEmptyBorder(10,10,10,30));

        mission.add(mission.getZoneMission());
        zoneEdition.add("South", mission);

        JScrollPane scrollPane = new JScrollPane(zoneEdition);
        scrollPane.setBackground(new Color(82, 104, 101));
        cf.add("West",scrollPane);

        /*Modification de la zone d'exécution du jeu */
        zoneExecution.setOpaque(true);
        zoneExecution.setBackground(new Color(82, 104, 101)); // Définir la couleur RVB (82, 104, 101) comme couleur de fond    

        zoneExecution.add("Center", new Zone_de_jeu());
        zoneExecution.add("South", zoneBoutons);
        zoneExecution.setBorder(BorderFactory.createEmptyBorder(15,50,0,50));
        cf.add("Center", zoneExecution);

        /* Rend la fenêtre visible  */
        setVisible(true);

    }
        
    public static void main(String[] args) {
        new Exapunk();
        new Zone_boutons();
    }
}
