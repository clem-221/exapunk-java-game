package exapunks;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.GridLayout;

import javax.swing.JPanel;

public class Zone_de_jeu extends JPanel{
    ExapunkRobot exa = new ExapunkRobot();
    MusiqueDeFond musiqueZoneDeJeu = new MusiqueDeFond();
    Map map;
    int[][] matrixJeu ;
    
    public Zone_de_jeu(Map map){
        super(new GridLayout());
        setBackground(new Color(44, 68, 54));
        this.map = map;
        matrixJeu = new int[5][5];
        matrixJeu[map.getX1()][map.getY1()] = 1;
        matrixJeu[map.getX2()][map.getY2()] = 2;
    }

    /*
     * Dessin des 25 plateformes de la zone de jeu
     */

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(0, 120, 141));
        for(int i = 0; i < 5; i++){
            for (int j = 0; j < 5; j++){
                g.fillRect(130 + (i * 160) + (i*50), 25 + (j * 130) + (j*50),  160, 130);

                //dessin des ponts entre les plateformes
                
                if (j < 4) {
                    g.setColor(new Color(157, 160, 190));
                    g.fillRect(130 + 160 + (50 + 160) * j, 25 + 40 + (50 + 130) * i, 50, 50);
                    g.setColor(new Color(0, 120, 141));
                }

                if(i < 4){
                    g.setColor(new Color(157, 160, 190));
                    g.fillRect(130 + 55 + (210 * j), 25 + 130 + (50 + 130) * i, 50, 50);
                    g.setColor(new Color(0, 120, 141));
                }
            }
        }

        /*
         * Matrice pour afficher les robots EXA dans la zone de jeu
         */

        g.setColor(Color.PINK);
        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                if(matrixJeu[i][j] >0){
                    exa.paintExa(g, i, j, matrixJeu[i][j]);
                }
            }
        }
    }

    /*
     * Affichage de la matrice de jeu sur le terminal
     */

    public void afficherMatriceJeu(){
        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                System.out.print(matrixJeu[i][j]+" ");
            }
            System.out.println();
        }
    }
}

