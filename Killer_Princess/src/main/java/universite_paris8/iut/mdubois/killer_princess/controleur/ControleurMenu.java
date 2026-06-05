package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;

import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import universite_paris8.iut.mdubois.killer_princess.modele.Son;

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
        Son.musiqueDeFond(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Musique/NoceEscape.wav"));
        // Hover sur les cartes  + bruitage
        Style.styleMenuBouton(start);
        Style.styleMenuBouton(how);
        Style.styleMenuBouton(settings);
        Style.styleMenuBouton(quit);
    }

    @FXML
    public void startGame() throws IOException{
        Son.bruitageSelection();
        FXMLLoader vueFx = new FXMLLoader(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/view.fxml"));
        Pane rootJeu = vueFx.load();
        Stage stage = (Stage) root.getScene().getWindow();
        stage.setScene(new Scene(rootJeu));
        stage.show();
        Son.musiqueDeFond(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Musique/Castle-Cartridge.wav"));
    }

    @FXML
    public void howToPlay(){
        Son.bruitageSelection();
    }

    @FXML
    public void settings(){
        Son.bruitageSelection();
    }

    @FXML
    public void quitJeu(){
        Son.bruitageSelection();
        Platform.exit();
    }
}
