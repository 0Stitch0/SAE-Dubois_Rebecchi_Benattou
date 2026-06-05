package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;

import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class ControleurMenu implements Initializable {
    @FXML private Pane root;
    @FXML private BorderPane rootJeu;
    @FXML private ImageView start;
    @FXML private ImageView how;
    @FXML private ImageView settings;
    @FXML private ImageView quit;

    public void initialize(URL url, ResourceBundle resourceBundle) {

        // Hover sur les cartes
        Style.styleMenuHover(start);
        Style.styleMenuHover(how);
        Style.styleMenuHover(settings);
        Style.styleMenuHover(quit);
    }

    @FXML
    public void startGame() throws IOException{
        FXMLLoader vueFx = new FXMLLoader(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/view.fxml"));
        BorderPane rootJeu = vueFx.load();
        Stage stage = (Stage) root.getScene().getWindow();
        stage.setScene(new Scene(rootJeu));
        stage.show();

    }

    @FXML
    public void quitJeu(){
        Platform.exit();
    }
}
