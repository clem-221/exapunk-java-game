import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;

public class Editeur_de_texte extends JPanel{
    JTextPane zoneDeTexte = new JTextPane();

    public Editeur_de_texte(){
        super(new BorderLayout());
        zoneDeTexte.add("NEW EXA", new JButton("NEW EXA"));
        zoneDeTexte.setPreferredSize(new Dimension(500, 300)); // Largeur: 500, Hauteur: 400
        JScrollPane scroll = new JScrollPane(zoneDeTexte);
        add("Center",scroll);

        zoneDeTexte.setBackground(new Color(33, 37, 36));
        zoneDeTexte.setForeground(new Color(157, 160, 190));

         // Ajout de contenu avec mise en forme
         //StyledDocument doc = zoneDeTexte.getStyledDocument();
         Style style = zoneDeTexte.addStyle("StyleName", null);
         StyleConstants.setBold(style, true);
        zoneDeTexte.setText("Saisissez votre code assembleur ici!\n");
       
        JButton newExa = new JButton("NEW EXA");
        add("South",newExa);
        
        setOpaque(false);
        // Désactiver l'édition du texte
        zoneDeTexte.setEditable(true);   
    }

    public JTextPane getZoneDeTexte(){
        return zoneDeTexte;
    }
}
