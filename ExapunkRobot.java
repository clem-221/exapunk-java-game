package exapunks;
import javax.swing.*;
import java.awt.*;

public class ExapunkRobot extends JPanel {
    
    // Méthode pour dessiner le robot
    public void paintExa(Graphics g, int y, int x, int rt){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g.fillOval(130 + (x * 160) + (x*50) + 5, 25 + (y * 130) + (y*50) + 25, 80,80);
        g2d.setStroke(new BasicStroke(4));
        g2d.drawLine(130 + (x * 160) + (x*50) + 85, 90 + (y * 130) + (y*50), 130 + (x * 160) + (x*50) +92, 100 + (y * 130) + (y*50));
        g2d.drawLine(130 + (x * 160) + (x*50) + 100, 100 + (y * 130) + (y*50), 130 + (x * 160) + (x*50) + 107, 90 + (y * 130) + (y*50));

        g2d.drawLine(130 + (x * 160) + (x*50) + 115, 90 + (y * 130) + (y*50), 130 + (x * 160) + (x*50) + 122, 90 + (y * 130) + (y*50));

        g2d.drawLine(130 + (x * 160) + (x*50) + 122, 73 + (y * 130) + (y*50), 130 + (x * 160) + (x*50) + 122, 107 + (y * 130) + (y*50));
        g2d.drawLine(130 + (x * 160) + (x*50) + 122, 73 + (y * 130) + (y*50), 130 + (x * 160) + (x*50) + 137, 73 + (y * 130) + (y*50));
        g2d.drawLine(130 + (x * 160) + (x*50) + 122, 107 + (y * 130) + (y*50), 130 + (x * 160) + (x*50) + 137, 107+ (y * 130) + (y*50));
        
        g2d.setColor(Color.WHITE);
        g2d.fillRect(120 + (x * 160) + (x*50)+138, 76 + (y * 130) + (y*50), 20, 28);

        g.setColor(Color.BLACK);
        g2d.setStroke(new BasicStroke(1));

        for(int i = 0; i < 5; i++){
            g.drawLine(120 + (x * 160) + (x*50)+ 140, 79 + (y * 130) + (y*50) + (i*5), 120 + (x * 160) + (x*50)+156, 79 + (y * 130) + (y*50) + (i*5));
        }

        //Ecriture du nom de chaque robot sur les robots respectifs
        Font police=getFont();
        g.setFont(police.deriveFont(Font.BOLD,20.0f));
        g.setColor(Color.WHITE);
        g.drawString("XA " + rt, 130 + (x * 160) + (x*50) + 20 , 25 + (y * 130) + (y*50) + 75);
        g.setColor(Color.lightGray);
    }
}
