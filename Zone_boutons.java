package exapunks;

import java.awt.*;
import javax.swing.*;


public class Zone_boutons extends JPanel{
    JButton step = new JButton("STEP");
    JButton run = new JButton("RUN");
    JButton stop = new JButton("STOP");

    public Zone_boutons(){

        setLayout(new GridLayout(1,3, 50, 50));
        add(step);
        add(run);
        add(stop);

        step.setPreferredSize(new Dimension(10,75));
        run.setPreferredSize(new Dimension(10,75));
        stop.setPreferredSize(new Dimension(10,75));

        step.setBackground(new Color(44, 68, 54));
        run.setBackground(new Color(44, 68, 54));
        stop.setBackground(new Color(44, 68, 54));

        Font police = getFont();
        step.setFont(police.deriveFont(20.0f));
        run.setFont(police.deriveFont(20.0f));
        stop.setFont(police.deriveFont(20.0f));


        step.setForeground(new Color(133, 142, 158));
        run.setForeground(new Color(133, 142, 158));
        stop.setForeground(new Color(133, 142, 158));


        setBorder(BorderFactory.createEmptyBorder(20,400,10,400));
        setOpaque(false);
    }

}
