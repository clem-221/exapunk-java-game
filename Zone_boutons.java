package exapunks;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

//import java.awt.event.KeyListener;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.BorderFactory;
import javax.swing.InputMap;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

public class Zone_boutons extends JPanel {
    JButton step = new JButton("STEP");
    JButton run = new JButton("RUN");
    JButton stop = new JButton("STOP");
    JButton pause = new JButton("PAUSE");
    private File currentFile1 = null;
    private File currentFile2 = null;
    Exapunk zoneAction;


    public Zone_boutons(Exapunk exa) {
        
        zoneAction = exa;

        setLayout(new GridLayout(1, 3, 50, 50));
        add(step);
        add(run);
        add(stop);
        add(pause);

        /*
         * Définition de la taille des boutons
         */
        step.setPreferredSize(new Dimension(10, 75));
        run.setPreferredSize(new Dimension(10, 75));
        stop.setPreferredSize(new Dimension(10, 75));
        pause.setPreferredSize(new Dimension(10, 75));

        /*
         * Définition de la couleur de fond des boutons
         */

        step.setBackground(new Color(44, 68, 54));
        run.setBackground(new Color(44, 68, 54));
        stop.setBackground(new Color(44, 68, 54));
        pause.setBackground(new Color(44, 68, 54));

        /*
         * Définition de la taille des noms des boutons
         */

        Font police = getFont();
        step.setFont(police.deriveFont(20.0f));
        run.setFont(police.deriveFont(20.0f));
        stop.setFont(police.deriveFont(20.0f));
        pause.setFont(police.deriveFont(20.0f));

        /*
         * Définitoion de la couleur des noms des boutons
         */

        step.setForeground(new Color(133, 142, 158));
        run.setForeground(new Color(133, 142, 158));
        stop.setForeground(new Color(133, 142, 158));
        pause.setForeground(new Color(133, 142, 158));

        setBorder(BorderFactory.createEmptyBorder(20, 350, 10, 350));
        setOpaque(false);


        // Ajout des raccourcis clavier
        addKeyBindings();
    }

    /*
     * Mis en place des raccourcis claviers pour les boutons RUN, STEP, PAUSE et STOP
     */

    private void addKeyBindings() {
        action();
        InputMap inputMap = getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getActionMap();

        // Action pour Ctrl + R
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_R, InputEvent.CTRL_DOWN_MASK), "runAction");
        actionMap.put("runAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                run.doClick();
            }
        });

        // Action pour Ctrl + P
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_P, InputEvent.CTRL_DOWN_MASK), "pauseAction");
        actionMap.put("pauseAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pause.doClick();
            }
        });

        // Action pour Ctrl + S
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK), "stepAction");
        actionMap.put("stepAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                step.doClick();
            }
        });

        // Action pour Ctrl + ESPACE
        inputMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_SPACE, InputEvent.CTRL_DOWN_MASK), "stopAction");
        actionMap.put("stopAction", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                stop.doClick();
            }
        });
    }

    public void action(){
        run.addActionListener(e->{
            //Rendre les éditeurs de texte inutilisables après appuie sur le bouton RUN
            zoneAction.exa_1.editeur.setEditable(false);
            zoneAction.exa_2.editeur.setEditable(false);

            currentFile1 = SauvegarderTexteAssembleur.saveToFile("Exa1",zoneAction.exa_1.getZoneDeTexte());
            currentFile2 = SauvegarderTexteAssembleur.saveToFile("Exa2",zoneAction.exa_2.getZoneDeTexte());
            if (currentFile1 != null && currentFile2 != null)  {
                InputStream is1;
                try {
                    is1 = new FileInputStream("Exa1");
                } catch (FileNotFoundException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                    return;
                }
                InputStream is2;
                try {
                    is2 = new FileInputStream("Exa2");
                } catch (FileNotFoundException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                    return;
                }
                InputStreamReader isr1 = new InputStreamReader(is1);
                InputStreamReader isr2 = new InputStreamReader(is2);
                @SuppressWarnings("resource")
                BufferedReader br1 = new BufferedReader(isr1);
                @SuppressWarnings("resource")
                BufferedReader br2 = new BufferedReader(isr2);
                String instr1;
                try {
                    instr1 = br1.readLine();
                } catch (IOException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                    return;
                }
                String instru2;
                try {
                    instru2 = br2.readLine();
                } catch (IOException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                    return;
                }
                StringBuilder build1 = new StringBuilder();
                StringBuilder build2 = new StringBuilder();
                while (instr1 != null) {
                    build1.append(instr1).append("\n");
                    try {
                        instr1 = br1.readLine();
                    } catch (IOException e1) {
                        // TODO Auto-generated catch block
                        e1.printStackTrace();
                        return;
                    }
                }
                while (instru2!= null) {
                    build2.append(instru2).append("\n");
                    try {
                        instru2 = br2.readLine();
                    } catch (IOException e1) {
                        // TODO Auto-generated catch block
                        e1.printStackTrace();
                        return;
                    }
                }
                String str1 = build1.toString();
                String str2 = build2.toString();
                try {
                    is1.close();
                } catch (IOException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
                try {
                    is2.close();
                } catch (IOException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
                try {
                    br1.close();
                } catch (IOException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
                try {
                    br2.close();
                } catch (IOException e1) {
                    // TODO Auto-generated catch block
                    e1.printStackTrace();
                }
                build1.delete(0, build1.length());
                build2.delete(0, build2.length());
                GameLogic.parsing(str1,zoneAction.robot1);
                GameLogic.parsing(str2,zoneAction.robot2);
                GameLogic.execution(zoneAction.robot1, zoneAction.robot2, zoneAction.map);
            }

            deplacement();
        });

        step.addActionListener(e->{
            //Rendre les éditeurs de texte inutilisables après appuie sur le bouton STEP
            zoneAction.exa_1.editeur.setEditable(false);
            zoneAction.exa_2.editeur.setEditable(false);

            currentFile1 = SauvegarderTexteAssembleur.saveToFile("Exa1",zoneAction.exa_1.getZoneDeTexte());
            currentFile2 = SauvegarderTexteAssembleur.saveToFile("Exa2",zoneAction.exa_2.getZoneDeTexte());
            if (currentFile1 != null && currentFile2 != null)  {
                executeNextLine(currentFile1);
                executeNextLine(currentFile2);
            }
        });

        stop.addActionListener(e->{
            //Rendre les éditeurs de texte à nouveau éditable après appuie sur le bouton STOP
            zoneAction.exa_1.editeur.setEditable(true);
            zoneAction.exa_2.editeur.setEditable(true);
            currentFile1.delete();
            currentFile2.delete();
        });

        pause.addActionListener(e->{
            //Rendre les éditeurs de texte à nouveau éditable après appuie sur le bouton PAUSE
            zoneAction.exa_1.editeur.setEditable(true);
            zoneAction.exa_2.editeur.setEditable(true);
        });
    }
    
    public void executeFile(File currentFile) {
        if (currentFile == null) {
            JOptionPane.showMessageDialog(null, "No file selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(currentFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Execute each line here (for demonstration purposes, let's just display each line)
                JOptionPane.showMessageDialog(null, line);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error reading file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void executeNextLine(File currentFile) {
        if (currentFile == null) {
            JOptionPane.showMessageDialog(null, "No file selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(currentFile))) {
            String line;
            if ((line = reader.readLine()) != null) {
                // Execute the next line here (for demonstration purposes, let's just display it)
                JOptionPane.showMessageDialog(null, line);
            } else {
                JOptionPane.showMessageDialog(null, "End of file reached.", "Message", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error reading file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void deplacement(){
        zoneAction.terrain.afficherMatriceJeu();
        System.out.println("\n \n");
        System.out.println("x1= "+zoneAction.robot1.getX()+"  y1= "+zoneAction.robot1.getY()+"\n");
        System.out.println("x2= "+zoneAction.robot2.getX()+"  y2= "+zoneAction.robot2.getY()+"\n");
            // Mettre à jour la position du robot 1 dans la carte
        zoneAction.map.setX1(zoneAction.robot1.getX());
        zoneAction.map.setY1(zoneAction.robot1.getY());
        
        // Mettre à jour la position du robot 2 dans la carte
        zoneAction.map.setX2(zoneAction.robot2.getX());
        zoneAction.map.setY2(zoneAction.robot2.getY());

        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                if(!zoneAction.map.terrains[i][j].isEstObstacle()){
                    zoneAction.terrain.matrixJeu[j][i] = 0;

                }
                if(zoneAction.map.terrains[i][j].isEstObstacle()){
                    if(zoneAction.robot1.getX() == i && zoneAction.robot1.getY()==j){
                        zoneAction.terrain.matrixJeu[j][i] = 1;
                    }else{
                        zoneAction.terrain.matrixJeu[j][i] = 2;
                    }
                }
            }
        }
            // Mettre à jour la position du robot 1 dans la carte
            zoneAction.map.setX1(zoneAction.robot1.getX());
            zoneAction.map.setY1(zoneAction.robot1.getY());
            
            // Mettre à jour la position du robot 2 dans la carte
            zoneAction.map.setX2(zoneAction.robot2.getX());
            zoneAction.map.setY2(zoneAction.robot2.getY());
        zoneAction.terrain.afficherMatriceJeu();
        System.out.println("\n \n");
        System.out.println("x1= "+zoneAction.robot1.getX()+"  y1= "+zoneAction.robot1.getY()+"\n");
        System.out.println("x2= "+zoneAction.robot2.getX()+"  y2= "+zoneAction.robot2.getY()+"\n");
        zoneAction.terrain.repaint();
    }
}
