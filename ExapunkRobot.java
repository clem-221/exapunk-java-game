package exapunks;
import javax.swing.*;
import java.awt.*;

public class ExapunkRobot extends JPanel {
    
    /*
    * Méthode pour dessiner le robot avec pour attributs Graphics g pour dessiner
    * les différents composant de robot, les entiers x et y représentant les coordonnées
    * des robot dans la matrice et l'entier rt qui représente le numéro de l'EXA
    */ 
    public void paintExa(Graphics g, int y, int x, int rt){
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        if (rt == 1){
            g.setColor((Color.PINK));
        }else
            g.setColor(Color.LIGHT_GRAY);

        //Dessin du cercle avec l'aide des coordonnées d'une plateforme de la zone de jeu
        g.fillOval(130 + (x * 160) + (x*50) + 5, 25 + (y * 130) + (y*50) + 25, 80,80);
        g2d.setStroke(new BasicStroke(4));

        //Dessin de l'extention qui représente le bras du robot
        g2d.drawLine(130 + (x * 160) + (x*50) + 85, 90 + (y * 130) + (y*50), 130 + (x * 160) + (x*50) +92, 100 + (y * 130) + (y*50));
        g2d.drawLine(130 + (x * 160) + (x*50) + 100, 100 + (y * 130) + (y*50), 130 + (x * 160) + (x*50) + 107, 90 + (y * 130) + (y*50));

        g2d.drawLine(130 + (x * 160) + (x*50) + 115, 90 + (y * 130) + (y*50), 130 + (x * 160) + (x*50) + 122, 90 + (y * 130) + (y*50));

        g2d.drawLine(130 + (x * 160) + (x*50) + 122, 73 + (y * 130) + (y*50), 130 + (x * 160) + (x*50) + 122, 107 + (y * 130) + (y*50));
        g2d.drawLine(130 + (x * 160) + (x*50) + 122, 73 + (y * 130) + (y*50), 130 + (x * 160) + (x*50) + 137, 73 + (y * 130) + (y*50));
        g2d.drawLine(130 + (x * 160) + (x*50) + 122, 107 + (y * 130) + (y*50), 130 + (x * 160) + (x*50) + 137, 107+ (y * 130) + (y*50));
        
        //Dessin du fichier tenu par le robot EXA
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
    }
}
