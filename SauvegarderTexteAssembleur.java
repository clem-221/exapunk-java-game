package exapunks;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JTextPane;


public class SauvegarderTexteAssembleur {
    public static File saveToFile(String fileName, JTextPane textPane) {
        File file = new File(fileName);

        try {
            FileWriter writer = new FileWriter(file);
            writer.write(textPane.getText());
            writer.close();
            return file;
        } catch (IOException ex) {
            System.err.println("Error saving file: " + ex.getMessage());
            return null;
        }
    }
}
