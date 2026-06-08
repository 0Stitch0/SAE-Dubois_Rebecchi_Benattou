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

    @FXML
    public void boutonTestSpawnClique() {
        if (chronoVagues != null && chronoVagues.getStatus() == Timeline.Status.RUNNING) {
            return;
        }

        System.out.println("La vague commence !");

        KeyFrame actionSpawn = new KeyFrame(
                Duration.millis(1500),
                event -> executerUnSpawn()
        );

        chronoVagues = new Timeline(actionSpawn);

        int nbEnnemisDansLaVague = partie.getGestionnaireVagues().getVagueActuelle().getEnnemis().size();
        chronoVagues.setCycleCount(nbEnnemisDansLaVague);

        chronoVagues.play();
    }

    private void executerUnSpawn() {
        Ennemi monstreMetier = this.spawner.spawnUnEnnemi();

        if (monstreMetier != null) {
            this.vueEnnemis.creerVuePourEnnemi(monstreMetier);
        }

        if (partie.getGestionnaireVagues().vagueTerminee() && partie.getListeEnnemis().isEmpty()) {
            System.out.println("Vague terminée et nettoyée ! Prêt pour la suivante.");
            partie.getGestionnaireVagues().vagueSuivante();
        }
    }

    /*private void gererApparitionEnnemi() {
        Ennemi monstreMetier = this.spawner.spawnUnEnnemi();

        if (monstreMetier == null || partie.getGestionnaireVagues().vagueTerminee()) {
            System.out.println("Plus d'ennemis à spawner pour cette vague");
            partie.passerAVagueSuivante();
            return;
        }
        this.vueEnnemis.creerVuePourEnnemi(monstreMetier);
    }

    private void verifierFinDeVague() {
        if (partie.getGestionnaireVagues().vagueTerminee() && partie.getListeEnnemis().isEmpty()) {

            // 1. On met à jour les données dans la classe Jeu
            partie.passerAVagueSuivante();

            // 2. On met à jour le texte à l'écran !
            // On récupère le nouveau numéro (ex: 2) et on l'affiche
            texteVague.setText("Vague : " + partie.getNumeroVagueActuelle());

            System.out.println("L'interface graphique a été mise à jour !");
        }
    }*/
}