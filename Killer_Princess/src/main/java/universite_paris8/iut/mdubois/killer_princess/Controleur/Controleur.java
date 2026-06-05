package universite_paris8.iut.mdubois.killer_princess.Controleur;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import universite_paris8.iut.mdubois.killer_princess.modele.*;
import universite_paris8.iut.mdubois.killer_princess.vue.*;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class Controleur implements Initializable {
    private Carte carte;
    private VueCarte vueCarte;
    private VueEnnemis vueEnnemis;
    private VuePiege vuePiege;
    private Ennemi ennemis;
    private int temps;
    private Timeline gameLoop;
    private int enemiesKilled = 0;
    private int currentWave = 1;
    private boolean isPaused = false;
    private ArrayList<Entite> listEntite;
    private FabriqueInstance fabriquePiege;
    private Jeu partie;
    private AppelVagues spawner;
    private VuePiege gestionnaireImages;
    @FXML private Pane paneEntitee;
    //@FXML private ImageView ennemie;
    @FXML private VBox cartePiege1;
    @FXML private VBox cartePiege2;
    @FXML private VBox cartePiege3;
    @FXML private VBox cartePiege4;
    @FXML private VBox cartePiege5;
    @FXML private VBox cartePiege6;
    @FXML private TilePane panneauTuile;
    @FXML private Label goldDisplay;
    @FXML private Label waveDisplay;
    @FXML private ImageView BARRICADE_BOIS;
    @FXML private ImageView TRAPPE;
    @FXML private ImageView MAGMA;
    @FXML private ImageView TOUR_ARCHERS;
    @FXML private ImageView CANON;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        partie = new Jeu();
        carte = new Carte();
        vueCarte = new VueCarte(panneauTuile, carte);
        vueEnnemis = new VueEnnemis(paneEntitee);
        spawner = new AppelVagues(partie);
        this.gestionnaireImages = new VuePiege();
        ennemis = new Ennemi(7000, 400, 3.0, partie, 50,12, "RAT");
        vueEnnemis.getImageViewsEn().translateXProperty().bind(ennemis.getXProp());
        vueEnnemis.getImageViewsEn().translateYProperty().bind(ennemis.getYProp());
        listEntite = new ArrayList<>();
        listEntite.add(ennemis);
        this.fabriquePiege = new FabriqueInstance(partie);
        DragAndDrop gnd = new DragAndDrop(panneauTuile, fabriquePiege, paneEntitee, partie, vuePiege);

        gnd.configurerSourceDrag(BARRICADE_BOIS,TRAPPE, MAGMA, TOUR_ARCHERS, CANON);
        gnd.configurerCibleDrag();

        panneauTuile.setPickOnBounds(true);
        panneauTuile.setMinSize(960, 672); // 30 colonnes x 21 lignes en 32px

        if (paneEntitee != null) {
            paneEntitee.setPickOnBounds(false);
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

    @FXML
    public void basculerPause(){
        this.isPaused = !this.isPaused;
        if(this.isPaused){
            gameLoop.pause();
        }
        else{
            gameLoop.play();
        }
    }

    public boolean isPaused(){
        return this.isPaused;
    }

    @FXML
    public void boutonTestSpawnClique() {
        Ennemi monstreMetier = this.spawner.spawnUnEnnemi();

        if (monstreMetier != null) {
            creerAffichageEnnemiGraphique(monstreMetier);
        }
    }

    private void creerAffichageEnnemiGraphique(Ennemi monstre) {
        ImageView imageMonstre = new ImageView();

        Image texture = gestionnaireImages.getImagePour(/*monstre.getNom()*/"RAT");
        imageMonstre.setImage(texture);

        imageMonstre.setLayoutX(/*monstre.getX()*/50+temps);
        imageMonstre.setLayoutY(/*monstre.getY()*/50+temps);

        this.paneEntitee.getChildren().add(imageMonstre);
    }
}
