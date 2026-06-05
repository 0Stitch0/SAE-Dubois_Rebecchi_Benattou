package universite_paris8.iut.mdubois.killer_princess.modele;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.net.URL;

public class Son {

    public static void sonMenu(URL chemin){
        try {
            AudioInputStream audio = AudioSystem.getAudioInputStream(chemin);
            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            clip.start();
        } catch (Exception exception){
            System.out.println(exception.getMessage());
        }

    }
}
