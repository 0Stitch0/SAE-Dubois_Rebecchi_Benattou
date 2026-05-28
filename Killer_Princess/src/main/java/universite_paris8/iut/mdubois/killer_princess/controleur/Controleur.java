package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.TilePane;
import javafx.util.Duration;
import universite_paris8.iut.mdubois.killer_princess.modele.FabriquePiege;
import universite_paris8.iut.mdubois.killer_princess.modele.Jeu;
import universite_paris8.iut.mdubois.killer_princess.modele.Map;
import universite_paris8.iut.mdubois.killer_princess.vue.VueMap;
import javafx.scene.layout.Pane;

import java.net.URL;
import java.util.ResourceBundle;

public class Controleur implements Initializable {
    @FXML private TilePane panneauTuile;
    @FXML private Label goldDisplay;
    @FXML private Label waveDisplay;
    @FXML private ImageView ennemie;
    @FXML private ImageView BARRICADE_BOIS;
    @FXML private ImageView TRAPPE;
    //@FXML private ImageView MAGMA;
    private Map map;
    private VueMap vueMap;
    private int temps;
    private Timeline gameLoop;
    private int currentWave = 1;
    private boolean isPaused = false;
     private FabriquePiege fabriquePiege;
    private Jeu partie;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        map = new Map();
        vueMap = new VueMap(panneauTuile, map);
        partie = new Jeu();

        this.fabriquePiege = new FabriquePiege();
        Pane conteneurObjets = (Pane) BARRICADE_BOIS.getParent();
        DragAndDrop gnd = new DragAndDrop(map, panneauTuile, fabriquePiege, conteneurObjets, partie);

        gnd.configurerSourceDrag(BARRICADE_BOIS,TRAPPE);
        gnd.configurerCibleDrag();

        panneauTuile.setPickOnBounds(true);
        panneauTuile.setMinSize(960, 672); // 30 colonnes x 21 lignes en 32px

        if (conteneurObjets != null) {
            conteneurObjets.setPickOnBounds(false);
        }

        goldDisplay.textProperty().bind(
                partie.getOr().asString("Or : %d")
        );

        initAnimation();
        gameLoop.play();
    }

    private void initAnimation() {
        gameLoop = new Timeline();
        temps = 0;
        gameLoop.setCycleCount(Timeline.INDEFINITE);

        KeyFrame kf = new KeyFrame(
                // on définit le FPS (nbre de frame par seconde)
                Duration.seconds(0.017),
                // on définit ce qui se passe à chaque frame
                // c'est un eventHandler d'ou le lambda
                (ev -> {
                    if (temps % 5 == 0) {
                        ennemie.setLayoutX(ennemie.getLayoutX() - 5);
                    }
                    temps++;
                })
        );
        gameLoop.getKeyFrames().add(kf);
    }
}