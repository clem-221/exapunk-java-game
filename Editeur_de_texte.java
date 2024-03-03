package exapunks;


import java.awt.*;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.text.BadLocationException;
import javax.swing.text.Caret;
import javax.swing.text.DefaultCaret;
import javax.swing.text.JTextComponent;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;

public class Editeur_de_texte extends JPanel{
    JTextPane zoneDeTexte = new JTextPane();
    Font police = getFont();
    public Editeur_de_texte(){
        super(new BorderLayout());
        
        JLabel label = new JLabel(zoneDeTexte.getName());

        label.setFont(police.deriveFont(20.0f));
        label.setForeground(new Color(157, 160, 190));
        add("North", label);

        Font police = getFont();
        zoneDeTexte.setFont(police.deriveFont(20.0f));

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

         // Création et application d'un caret personnalisé
        Caret customCaret = new DefaultCaret() {
            @SuppressWarnings("deprecation")
            @Override
            public void paint(Graphics g) {
                // Définition de la couleur du caret
                g.setColor(new Color(157, 160, 190)); 
                
                // Récupération des coordonnées du caret
                JTextComponent component = getComponent();
                if (component == null) {
                    return;
                }
                Rectangle rect;
                try {
                    rect = component.modelToView(getDot());
                    if (rect == null) {
                        return;
                    }
                } catch (BadLocationException e) {
                    return;
                }
                
                // Dessin du caret
                g.drawLine(rect.x, rect.y, rect.x, rect.y + rect.height - 1);
            }
        };
        zoneDeTexte.setCaret(customCaret);

        setOpaque(false);
        // Désactiver l'édition du texte
        zoneDeTexte.setEditable(true);   
    }

    public JTextPane getZoneDeTexte(){
        return zoneDeTexte;
    }

}
