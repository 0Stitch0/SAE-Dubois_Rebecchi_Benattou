package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import javafx.util.Duration;
import universite_paris8.iut.mdubois.killer_princess.modele.Carte;
import universite_paris8.iut.mdubois.killer_princess.modele.Ennemis;
import universite_paris8.iut.mdubois.killer_princess.modele.Entite;
import universite_paris8.iut.mdubois.killer_princess.vue.VueCarte;
import universite_paris8.iut.mdubois.killer_princess.vue.VueEnnemis;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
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

    private Carte carte;
    private VueCarte vueCarte;
    private VueEnnemis vueEnnemis;
    private Ennemis ennemis;
    private int temps;
    private Timeline gameLoop;
    private int gold = 200;
    private int enemiesKilled = 0;
    private int currentWave = 1;
    private boolean isPaused = false;
    private ArrayList<Entite> listEntite;
    @FXML
    private TilePane panneauTuile;
    @FXML
    private Pane paneEntitee;
    @FXML
 //   private ImageView ennemie;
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
        carte = new Carte();
        vueCarte = new VueCarte(panneauTuile, carte);
        vueEnnemis = new VueEnnemis(paneEntitee);
        ennemis = new Ennemis(200, 1000, carte, 2.0);
        vueEnnemis.getImageViewsEn().translateXProperty().bind(ennemis.getXProp());
        vueEnnemis.getImageViewsEn().translateYProperty().bind(ennemis.getYProp());
        listEntite = new ArrayList<>();
        listEntite.add(ennemis);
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
                // c'est un eventHandler d'ou le lambda   on définit ce qui se passe à chaque frame
                (ev -> {//pas de if pour mouvement lisse pas sacadé
                        ennemis.mouvementAutoVersObjctif();
                    temps++;
                })
        );
        gameLoop.getKeyFrames().add(kf);
    }
}
