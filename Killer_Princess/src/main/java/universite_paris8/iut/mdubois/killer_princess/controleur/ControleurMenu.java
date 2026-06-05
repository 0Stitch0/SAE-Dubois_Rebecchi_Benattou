package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;

import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ControleurMenu implements Initializable {
    @FXML private Pane root;
    @FXML private ImageView start;
    @FXML private ImageView how;
    @FXML private ImageView settings;
    @FXML private ImageView quit;

    public void initialize(URL url, ResourceBundle resourceBundle){
        son();
        // Hover sur les cartes
        Style.styleMenuHover(start);
        Style.styleMenuHover(how);
        Style.styleMenuHover(settings);
        Style.styleMenuHover(quit);
    }

    @FXML
    public void startGame() throws IOException{
        FXMLLoader vueFx = new FXMLLoader(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/view.fxml"));
        Pane rootJeu = vueFx.load();
        Stage stage = (Stage) root.getScene().getWindow();
        stage.setScene(new Scene(rootJeu));
        stage.show();

    }

    @FXML
    public void quitJeu(){
        Platform.exit();
    }


    public void son(){
        try {
            AudioInputStream audio = AudioSystem.getAudioInputStream(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Musique/NoceEscape.wav"));
            Clip clip = AudioSystem.getClip();
            clip.open(audio);
            clip.start();
        } catch (Exception exception){
            System.out.println(exception.getMessage());
        }

    }

}
