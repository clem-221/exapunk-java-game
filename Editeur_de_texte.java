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

public class Editeur_de_texte extends JPanel{
    JTextPane editeur = new JTextPane();
    Font police = getFont();

    public Editeur_de_texte(String nom){
        super(new BorderLayout());
        
        //Nom des robots au dessus de leur éditeur de texte respectif 
        JLabel label = new JLabel(nom);
        label.setFont(police.deriveFont(20.0f));
        label.setForeground(new Color(157, 160, 190));
        add("North", label);

        //Pour définir la taille et l'épaisseur des écritures dans l'éditeur de texte
        Font police = getFont();
        editeur.setFont(police.deriveFont(Font.BOLD,20.0f));

        //Taille de l'éditeur de texte
        editeur.setPreferredSize(new Dimension(500, 300)); // Largeur: 500, Hauteur: 400
        
        //Permet d'avoir une barre de défilement sur l'éditeur de texte
        JScrollPane scroll = new JScrollPane(editeur);
        add("Center",scroll);

        /*
         * Couleur de fond et couleur de premier-plan de l'éditeur de texte 
         */
        editeur.setBackground(new Color(33, 37, 36));
        editeur.setForeground(new Color(157, 160, 190));

        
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
        editeur.setCaret(customCaret);

        setOpaque(false);
        // Désactiver l'édition du texte
        editeur.setEditable(true);   
    }

    /*
     * Méthode pour récupérer le texte écrit dans l'éditeur de texte
     */
    public JTextPane getZoneDeTexte(){
        return editeur;
    }

}
