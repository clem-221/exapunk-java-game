package exapunks;


import javax.swing.*;
import java.awt.*;

public class ExapunkRobot extends JPanel {
    
    // Méthode pour dessiner le robot
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        
        //Fond sombre pour le contraste
        g2d.setColor(new Color(0, 0, 255, 0));
        g2d.fillRect(0, 0, getWidth(), getHeight());
        
        
        // Corps du robot (forme rectangulaire)
        g2d.setColor(new Color(99, 99, 99));
        g2d.fillRect(50, 50, 65, 65);
        
        // Bras du robot (deux lignes verticales)
        g2d.setColor(new Color(66, 66, 66));
        g2d.fillRect(115, 80, 30, 5);
        g2d.drawLine(145, 63, 145, 100); // Dessine un trait vertical
       
    }
    
    // Méthode principale pour tester
    public static void main(String[] args) {
        JFrame frame = new JFrame("Exapunks Robot");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 400);
        frame.add(new ExapunkRobot());
        frame.setVisible(true);
    }
}
