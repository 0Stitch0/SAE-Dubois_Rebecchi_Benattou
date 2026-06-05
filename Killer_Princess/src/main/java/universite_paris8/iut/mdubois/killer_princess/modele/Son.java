package universite_paris8.iut.mdubois.killer_princess.modele;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineEvent;
import java.net.URL;

public class Son {
    private static Clip clipMusique;

    public static void musiqueDeFond(URL chemin){
        try {
            if (clipMusique != null)
                clipMusique.stop();
            AudioInputStream audio = AudioSystem.getAudioInputStream(chemin);
            clipMusique = AudioSystem.getClip();
            clipMusique.open(audio);
            clipMusique.start();
        } catch (Exception exception){
            exception.printStackTrace();
            System.out.println(exception.getMessage());
        }
    }

    public static void bruitage (URL chemin){
        try {
            AudioInputStream audio = AudioSystem.getAudioInputStream(chemin);
            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            clip.addLineListener(event -> {
                if (event.getType() == LineEvent.Type.STOP) {
                    clip.close();
                }
            });
            clip.start();
        } catch (Exception exception){
            System.out.println(exception.getMessage());
        }
    }

    public static void bruitageSelection(){
        Son.bruitage(Son.class.getResource("/universite_paris8/iut/mdubois/killer_princess/Musique/Choix.wav"));
    }
}
