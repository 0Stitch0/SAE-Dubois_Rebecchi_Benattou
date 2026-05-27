package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import universite_paris8.iut.mdubois.killer_princess.modele.Jeu;
import universite_paris8.iut.mdubois.killer_princess.modele.Carte;
import universite_paris8.iut.mdubois.killer_princess.vue.VueCarte;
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
    @FXML private ImageView MAGMA;
    @FXML private ImageView TOUR_ARCHERS;
    @FXML private ImageView CANON;

    @FXML private ImageView B;
    private Carte map;
    private VueCarte vueMap;
    private int temps;
    private Timeline gameLoop;
    private int currentWave = 1;
    private boolean isPaused = false;
    private FabriquePiege fabriquePiege;
    private Jeu partie;
    @FXML private Pane conteneurObjets;

    @FXML private VBox cartePiege1;
    @FXML private VBox cartePiege2;
    @FXML private VBox cartePiege3;
    @FXML private VBox cartePiege4;
    @FXML private VBox cartePiege5;
    @FXML private VBox cartePiege6;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        map = new Carte();
        vueMap = new VueCarte(panneauTuile, map);
        partie = new Jeu();

        this.fabriquePiege = new FabriquePiege();
        DragAndDrop gnd = new DragAndDrop(map, panneauTuile, fabriquePiege, conteneurObjets, partie);

        gnd.configurerSourceDrag(BARRICADE_BOIS,TRAPPE, MAGMA, TOUR_ARCHERS, CANON);
        gnd.configurerCibleDrag();

        panneauTuile.setPickOnBounds(true);
        panneauTuile.setMinSize(960, 672); // 30 colonnes x 21 lignes en 32px

        if (conteneurObjets != null) {
            conteneurObjets.setPickOnBounds(false);
        }

        goldDisplay.textProperty().bind(
                partie.getOr().asString("Or : %d")
        );

        // Hover sur les cartes
        Style.styleCarteHover(cartePiege1);
        Style.styleCarteHover(cartePiege2);
        Style.styleCarteHover(cartePiege3);
        Style.styleCarteHover(cartePiege4);
        Style.styleCarteHover(cartePiege5);
        Style.styleCarteHover(cartePiege6);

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