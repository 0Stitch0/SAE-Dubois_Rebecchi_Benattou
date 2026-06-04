package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.image.ImageView;
import java.net.URL;
import java.util.ResourceBundle;

public class ControleurMenu implements Initializable {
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
}
