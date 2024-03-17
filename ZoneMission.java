package exapunks;
import java.awt.*;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextPane;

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


        Font police = getFont();
        zoneMission.setFont(police.deriveFont(20.0f));

        //Mission à accomplir
        zoneMission.setText("Mission:\n");
        zoneMission.setText("Faites en sorte que les robots intervertissent\nleurs positions initiales:\n\n-EXA1 doit prendre la place de EXA2,\n-EXA2 doit prendre la place de EXA1.");

        
        setOpaque(false);
        // Désactiver l'édition du texte
        zoneMission.setEditable(false);   
    }

    public JTextPane getZoneMission(){
        return zoneMission;
    }
}
