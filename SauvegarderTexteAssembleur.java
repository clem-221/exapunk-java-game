package exapunks;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JTextPane;

/*
 * Cette classe permet de faire la sauvegarde dans un fichier du code assembleur
 * rédigé dans un éditeur de texte. dans cette classe est implémentée une méthode
 * appelée saveToFile qui prend comme paramètre le nom que le fichier aura après 
 * sauvegarde String fileName et un editeur de texte JTextPane textPane dans lequel
 * est écrit le code assembleur. Cette méthode renvoie le fichier sauvegardé en tant
 * que telle.
 * 
 * @return file fichier sauvegardé
 * @exception IOException
 */

public class SauvegarderTexteAssembleur {
    public static File saveToFile(String fileName, JTextPane textPane) {
        File file = new File(fileName);

        try {
            FileWriter writer = new FileWriter(file);

            /* 
             * Permet de récupérer le texte qui se trouve dans le textPane et de  
             * l'écrire dans le fichier file à travers le FileWriter writer.
             */ 
            writer.write(textPane.getText());
            writer.close();
            return file;
        } catch (IOException ex) {
            System.err.println("Error saving file: " + ex.getMessage());
            return null;
        }
    }
}
