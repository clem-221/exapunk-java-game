package exapunks;
import java.io.*;
import javax.sound.sampled.*;

public class MusiqueDeFond{
    
    // Chemin vers le fichier audio
    private static final String AUDIO_FILE_PATH = "exapunks/Let_s-Hacking.wav";
    
    // Constructeur
    public MusiqueDeFond() {        
        // Chargement et lecture de la musique de fond
        playBackgroundMusic();
    }
    
    // Méthode pour charger et lire la musique de fond
    private void playBackgroundMusic() {
        try {
            // Chargement du fichier audio
            File audioFile = new File(AUDIO_FILE_PATH);
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
            
            // Configuration de la source de données de l'audio
            DataLine.Info info = new DataLine.Info(Clip.class, audioStream.getFormat());
            Clip clip = (Clip) AudioSystem.getLine(info);
            
            // Ouverture et lecture de l'audio en boucle
            clip.open(audioStream);
            clip.loop(Clip.LOOP_CONTINUOUSLY);
            clip.start();
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
}
