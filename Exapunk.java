package exapunks;
 
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;


public class Exapunk extends JFrame {
    public Robot robot1;
    public Robot robot2;
    public Map map;
    JPanel zoneExecution = new JPanel(new BorderLayout());
    JPanel zoneEdition = new JPanel(new GridLayout(10,1, 0, 20));
    Editeur_de_texte exa_1 = new Editeur_de_texte("EXA 1");
    Editeur_de_texte exa_2 = new Editeur_de_texte("EXA 2");
    Zone_boutons zoneBoutons = new Zone_boutons(this) ;
    ZoneMission mission = new ZoneMission();
    Zone_de_jeu terrain = new Zone_de_jeu();


    public Exapunk(Robot robot1, Robot robot2, Map map){
        super( "Exapunk");
        this.robot1 = robot1;
        this.robot2 = robot2;
        this.map = map;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(2000,1100);
        Container cf = getContentPane();
        
        /*Modification de la zone d'édition */
        zoneEdition.setOpaque(true); // Rend la zone d'édition opaque
        zoneEdition.setBackground(new Color(82, 104, 101)); // Définir la couleur RVB (82, 104, 101) comme couleur de fond 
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
        zoneExecution.add("Center", terrain);
        zoneExecution.add("South", zoneBoutons);
        zoneExecution.setBorder(BorderFactory.createEmptyBorder(15,50,0,50));

        cf.add("Center", zoneExecution);



        /* Rend la fenêtre visible  */
        setVisible(true);

    }
    
    //Méthode pour vérifier si la mission est accomplie
    public boolean isMissionAccomplished() {
        return true;
    }

    // Méthode pour afficher un message à l'utilisateur sous forme de boîte de dialogue
    public void afficherMessage(String message) {
        JOptionPane.showMessageDialog(null, message);
    }

    public static void main(String[] args) {
        Exapunk game = new Exapunk();
        // Simulation : vérifier si la mission est accomplie
        if (game.isMissionAccomplished()) {
            game.afficherMessage("Mission accomplie!");
        } else {
            game.afficherMessage("Echec de la mission!");
        }
    }
}