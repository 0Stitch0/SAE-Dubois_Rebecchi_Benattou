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
    private Timeline chronoVagues;
    private boolean partieTerminee;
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

        waveDisplay.textProperty().bind(
                partie.getVague().asString("Vague : %d /4")
        );

        if(partie.getGestionnaireVagues().getVagueActuelle().getNum()<4) {
            boutonTestSpawnClique();
        }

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
                    partie.mettreAJour();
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
            chronoVagues.pause();
        }
        else{
            gameLoop.play();
            chronoVagues.play();
        }
    }

    public boolean isPaused(){
        return this.isPaused;
    }

    public void boutonTestSpawnClique() {
        if (chronoVagues != null && chronoVagues.getStatus() == Timeline.Status.RUNNING) {
            return;
        }

        System.out.println("La vague commence !");

        KeyFrame actionSpawn = new KeyFrame(
                Duration.millis(1500),
                event -> gererApparitionEnnemi()
        );

        chronoVagues = new Timeline(actionSpawn);

        int nbEnnemisDansLaVague = partie.getGestionnaireVagues().getVagueActuelle().getEnnemis().size();
        chronoVagues.setCycleCount(nbEnnemisDansLaVague);

        chronoVagues.play();
    }

    private void gererApparitionEnnemi() {
        if (!partieTerminee) {
            Ennemi monstreMetier = this.spawner.spawnUnEnnemi();

            if (monstreMetier != null) {
                this.vueEnnemis.creerVuePourEnnemi(monstreMetier);
            }

            if (partie.getGestionnaireVagues().vagueTerminee()) {
                System.out.println("Tous les monstres de la vague sont sortis !");

                if (chronoVagues != null) {
                    chronoVagues.stop();
                }

                partie.getGestionnaireVagues().vagueSuivante();

                if (partie.getVague().get() < 4) {
                    System.out.println("Préparation de la vague suivante... Pause de 30 secondes.");

                    Timeline pauseInterVague = new Timeline(new KeyFrame(
                            Duration.millis(3000),
                            event -> {
                                // Dès que les 30 secondes sont écoulées, on simule le clic sur le bouton
                                // pour reconfigurer et démarrer le chrono avec la nouvelle taille de vague !
                                partie.passerAVagueSuivante();
                                boutonTestSpawnClique();
                            }
                    ));
                    pauseInterVague.setCycleCount(1); // On ne le fait tourner qu'une seule fois
                    pauseInterVague.play();
                } else {
                    System.out.println("Félicitations, toutes les vagues sont terminées ! Fin de la partie.");
                    partieTerminee = true;
                }
            }
        }
    }
}