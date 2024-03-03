package exapunks;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridLayout;

import javax.swing.JPanel;

public class Zone_de_jeu extends JPanel{
    
    public Zone_de_jeu(){
        super(new GridLayout());
        setBackground(new Color(44, 68, 54));

    }

    @Override
    protected void paintComponent(Graphics g) {
        // TODO Auto-generated method stub
        super.paintComponent(g);
        g.setColor(new Color(82, 104, 101));
        for(int i = 0; i < 5; i++){
            for (int j = 0; j < 5; j++){
                g.fillRect(130 + (i * 130) + (i*90), 25 + (j * 130) + (j*50),  160, 130);
            }
        }
    }
}
