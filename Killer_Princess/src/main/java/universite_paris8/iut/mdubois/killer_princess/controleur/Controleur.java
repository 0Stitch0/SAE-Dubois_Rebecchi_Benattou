package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.TilePane;
import javafx.stage.Stage;
import universite_paris8.iut.mdubois.killer_princess.modele.Map;
import universite_paris8.iut.mdubois.killer_princess.vue.VueMap;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class Controleur implements Initializable {

    @FXML
    private TilePane panneauTuile;
    private Map map;
    private VueMap vueMap;


    @FXML
    private void startGame(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/universite_paris8/iut/mdubois/Killer_Princess/view.fxml"));
        Scene gameScene = new Scene(fxmlLoader.load(), 1920, 1080);
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setTitle("Killer Princess");
        stage.setScene(gameScene);
        stage.show();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        map = new Map();
        vueMap = new VueMap(panneauTuile, map);
    }
}
