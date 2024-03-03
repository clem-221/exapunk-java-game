package exapunks;


import java.awt.*;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextPane;
import javax.swing.text.Style;
import javax.swing.text.StyleConstants;

public class ZoneMission extends JPanel{
    JTextPane zoneMission = new JTextPane();
    Font police = getFont();
    public ZoneMission (){
        super(new BorderLayout());
        
        zoneMission.setName( "Mission(s)");
        JLabel label = new JLabel(zoneMission.getName());
        label.setFont(police.deriveFont(20.0f));
        label.setForeground(new Color(157, 160, 190));
        add("North", label);


        zoneMission.setBackground(new Color(33, 37, 36));
        zoneMission.setForeground(new Color(157, 160, 190));

         // Ajout de contenu avec mise en forme
         //StyledDocument doc = zoneDeTexte.getStyledDocument();

         Font police = getFont();

         Style style = zoneMission.addStyle("StyleName", null);
         StyleConstants.setBold(style, true);
         zoneMission.setFont(police.deriveFont(20.0f));
        zoneMission.setText("Mission:\n");
               
        setOpaque(false);
        // Désactiver l'édition du texte
        zoneMission.setEditable(false);   
    }

    public JTextPane getZoneMission(){
        return zoneMission;
    }
}
