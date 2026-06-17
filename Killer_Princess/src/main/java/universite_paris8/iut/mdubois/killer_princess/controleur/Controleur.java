package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.effect.BoxBlur;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import org.controlsfx.control.ToggleSwitch;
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
    private IntegerProperty chronometre = new SimpleIntegerProperty();
    private Timeline gameLoop;
    private int gold = 200;
    private int enemiesKilled = 0;
    private int currentWave = 1;
    private boolean isPaused = false;
    private ArrayList<Entite> listEntite;
    private FabriqueInstance fabriquePiege;
    private FabriqueInstance creationEnnemi;
    private Jeu partie;
    private AppelVagues spawner;
    private Timeline chronoVagues;
    private Timeline actionSpawn;
    private Timeline pauseInterVague;
    private boolean partieTerminee;
    private boolean defaite = false;
    private  DragAndDrop gnd;
    @FXML BorderPane root;
    @FXML private Pane paneEntitee;
    @FXML private ImageView iconMenu;
    @FXML private Pane menuJeu;
    @FXML private ImageView returnMenu;
    @FXML private ImageView backToMenu;
    @FXML private ImageView restartGame;
    @FXML private StackPane inventaire;
    @FXML private HBox top;
    @FXML private ImageView iconPause;
    @FXML private VBox cartePiege1;
    @FXML private VBox cartePiege2;
    @FXML private VBox cartePiege3;
    @FXML private VBox cartePiege4;
    @FXML private VBox cartePiege5;
    @FXML private VBox cartePiege6;
    @FXML private TilePane panneauTuile;
    @FXML private Label goldDisplay;
    @FXML private Label waveDisplay;
    @FXML private Label chrono;
    @FXML private ImageView BARRICADE_BOIS;
    @FXML private ImageView TRAPPE;
    @FXML private ImageView MAGMA;
    @FXML private ImageView TOUR_ARCHERS;
    @FXML private ImageView CANON;
    @FXML private BoxBlur blur;
    @FXML private ImageView nouvelleVague;
    @FXML private ImageView trois;
    @FXML private ImageView deux;
    @FXML private ImageView un;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        partie = new Jeu();
        carte = new Carte();
        vueCarte = new VueCarte(panneauTuile, carte);
        vueEnnemis = new VueEnnemis(paneEntitee);
        spawner = new AppelVagues(partie);
        vuePiege = new VuePiege();
        fabriquePiege = new FabriqueInstance(partie);
        creationEnnemi = new FabriqueInstance(partie);
        actionSpawn = new Timeline();
        pauseInterVague = new Timeline();
        blur = new BoxBlur();
       this.inventaire.setTranslateY(-100); // Déplace l'inventaire de 20 pixels vers le haut

        gnd = new DragAndDrop(panneauTuile, fabriquePiege, paneEntitee, partie, this);
        inventaire.setTranslateY(-100); // Déplace l'inventaire de 20 pixels vers le haut

        gnd.configurerSourceDrag(BARRICADE_BOIS, TRAPPE, MAGMA, TOUR_ARCHERS, CANON);
        gnd.configurerCibleDrag();

        panneauTuile.setPickOnBounds(true);
        panneauTuile.setMinSize(960, 740); // 30 colonnes x 21 lignes en 32px

        if (paneEntitee != null) {
            paneEntitee.setPickOnBounds(false);
        }
        goldDisplay.textProperty().bind(
                partie.getOr().asString("Or : %d")
        );
        waveDisplay.textProperty().bind(
                partie.getVague().asString("Vague : %d /4")
        );
        //Listener des pièges
        partie.getListePieges().addListener((ListChangeListener<Piege>) change -> {
            while (change.next()) {
                //Un piège est ajouté via drag and drop
                if (change.wasAdded()) {
                    for (Piege nouveauPiege : change.getAddedSubList()) {
                        vuePiege.afficherPiegeSurMap(nouveauPiege, nouveauPiege.getNom(), paneEntitee, gnd.getGestionnaireClic());
                    }
                }
                //Un piège est vendu ou détruit pas ennemis
                if (change.wasRemoved()) {
                    for (Piege piegeSupprime : change.getRemoved()) {
                        vuePiege.supprimerPiegeDeLaMap(piegeSupprime, paneEntitee);
                    }
                }
            }
        });
        //Listener des Ennemis Vie
        partie.getListeEnnemis().addListener((ListChangeListener<Ennemi>) change -> {
            while (change.next()) {
                //Un ennemi apparait pendant les vagues
                if (change.wasAdded()) {
                    for (Ennemi nouvelEnnemi : change.getAddedSubList()) {
                        vueEnnemis.creerVuePourEnnemi(nouvelEnnemi);
                        // Change image si attaque ou run
                        nouvelEnnemi.attaqueProperty().addListener((obs, oldVal, newVal) -> {
                            if(newVal){
                                vueEnnemis.imageEnnemieEnAttaque(nouvelEnnemi);
                            }
                            else{
                                vueEnnemis.imageEnnemieEnRun(nouvelEnnemi);
                            }
                        });
                    }
                }
                //Un ennemi meurt
                if (change.wasRemoved()) {
                    for (Ennemi ennemiMort : change.getRemoved()) {
                        vueEnnemis.supprimerEnnemiDeLaMap(ennemiMort, paneEntitee);
                    }
                }
            }
        });
        

        // mode normal avec des vagues
        if (!ControleurMenu.survie){
            this.spawner = new AppelVagues(partie);
            if(partie.getGestionnaireVagues().getVagueActuelle().getNum()<4) {
                boutonTestSpawnClique();
            }
        }
        // survie mode
        else{
            vagueInfini();
        }

        // Hover sur les cartes
        Style.styleCarteHover(cartePiege1);
        Style.styleCarteHover(cartePiege2);
        Style.styleCarteHover(cartePiege3);
        Style.styleCarteHover(cartePiege4);
        Style.styleCarteHover(cartePiege5);
        Style.styleCarteHover(cartePiege6);

        // Hover menu Bouton
        Style.styleMenuBouton(iconMenu);
        Style.styleMenuBouton(iconPause);
        Style.styleMenuBouton(backToMenu);
        Style.styleMenuBouton(restartGame);
        Style.styleMenuBouton(returnMenu);

        initAnimation();
        gameLoop.play();

        chrono.textProperty().bind(chronometre.asString());
    }

    // Menu du Jeu
    @FXML
    public void menuJeu(){
        Son.bruitageSelection();
        blur.setIterations(1);
        panneauTuile.setEffect(blur);
        paneEntitee.setEffect(blur);
        inventaire.setEffect(blur);
        top.setEffect(blur);

        menuJeu.setOpacity(1);
        menuJeu.setMouseTransparent(false);
        top.setMouseTransparent(true);
        inventaire.setMouseTransparent(true);
        if(!isPaused)
            switchPause();
    }


    @FXML
    public void backToMenu() throws Exception{
        Son.bruitageSelection();
        FXMLLoader vueFx = new FXMLLoader(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/viewMenu.fxml"));
        Pane rootJeu = vueFx.load();
        Stage stage = (Stage) root.getScene().getWindow();
        stage.setScene(new Scene(rootJeu));
        stage.show();

        //toujours inversion bizarre switchSon
//        if(Menu.switchSon.isSelected()){
//            Son.musiqueDeFond(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Musique/NoceEscape.wav"));
//        }
    }

    @FXML
    public void restartGame() throws Exception{
        Son.bruitageSelection();
        FXMLLoader vueFx = new FXMLLoader(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/view.fxml"));
        Pane rootJeu = vueFx.load();
        Stage stage = (Stage) root.getScene().getWindow();
        stage.setScene(new Scene(rootJeu));
        stage.show();
    }

    @FXML
    public void returnToGame(){
        Son.bruitageSelection();
        blur.setIterations(0);
        menuJeu.setOpacity(0);
        menuJeu.setMouseTransparent(true);
        top.setMouseTransparent(false);
        inventaire.setMouseTransparent(false);
        switchPause();
    }

    private void initAnimation() {
        gameLoop = new Timeline();
        gameLoop.setCycleCount(Timeline.INDEFINITE);

        KeyFrame kf = new KeyFrame(
                // on définit le FPS (nbre de frame par seconde)
             Duration.seconds(0.017),
                // c'est un eventHandler d'ou le lambda   on définit ce qui se passe à chaque frame
                (ev -> {//pas de if pour mouvement lisse pas sacadé
                    partie.mettreAJour();
                    temps++;
                    chronometre.set((int)(temps*0.017));
                })
        );
        gameLoop.getKeyFrames().add(kf);
    }

    @FXML
    public void basculerPause(){
        Son.bruitageSelection();
        switchPause();
    }

    public void switchPause(){
        this.isPaused = !this.isPaused;
        if(this.isPaused){
            gameLoop.pause();
            chronoVagues.pause();
            actionSpawn.pause();
            pauseInterVague.pause();
        }
        else{
            gameLoop.play();
            chronoVagues.play();
            actionSpawn.play();
            pauseInterVague.play();
        }
    }


    public boolean isPaused(){
        return this.isPaused;
    }

    // Mode survie Vague infini
    public void vagueInfini(){
        System.out.println("La vague infini commence");
        chronoVagues = new Timeline(new KeyFrame(Duration.seconds(2), e -> {
            if(!defaite){
                int aleatoireEnnemi;
                int aleatoirePositionY;
                aleatoireEnnemi = (int) (Math.random() * 100) + 1;
                aleatoirePositionY = (int) (Math.random() * 19) + 1;
                String ennemiNom = creationEnnemi.retournerStringEnnemi(aleatoireEnnemi);
                // 31 est mieux que 32 car ennemie a moitié sur la map
                Ennemi ennemi = creationEnnemi.creerInstanceEnnemi(ennemiNom, 29 * 31, aleatoirePositionY * 31);
                partie.ajouterEnnemi(ennemi);
            }
        }));
        chronoVagues.setCycleCount(Timeline.INDEFINITE);
        chronoVagues.play();
    }

    // Appel Vague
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
        int nbGroupesDansLaVague = partie.getGestionnaireVagues().getVagueActuelle().getNombreDeGroupes();
        chronoVagues.setCycleCount(nbGroupesDansLaVague);

        chronoVagues.play();
    }

    private void gererApparitionEnnemi() {
        if(!partie.estPartieGagnee()){
            this.spawner.spawnUnGroupe(); // plus besoin de récupérer la liste

            if (partie.getGestionnaireVagues().vagueTerminee()) {
                if (chronoVagues != null) chronoVagues.stop();

                if (partie.getVague().get() < 4){
                    Timeline pauseInterVague = new Timeline(
                            new KeyFrame(Duration.seconds(26), event -> {
                                nouvelleVague.setOpacity(1);
                            }),
                            new KeyFrame(Duration.seconds(27), event -> {
                                nouvelleVague.setOpacity(0);
                                trois.setOpacity(1);
                            }),
                            new KeyFrame(Duration.seconds(28), event -> {
                                trois.setOpacity(0);
                                deux.setOpacity(1);
                            }),
                            new KeyFrame(Duration.seconds(29), event -> {
                                deux.setOpacity(0);
                                un.setOpacity(1);
                            }),
                            new KeyFrame(Duration.seconds(30), event -> {
                                un.setOpacity(0);
                                partie.passerAVagueSuivante();
                                boutonTestSpawnClique();
                            })
                    );
                    pauseInterVague.setCycleCount(1);
                    pauseInterVague.play();
                } else{
                    System.out.println("Victoire !");
                    chronoVagues.stop();
                }
            }
        }
    }
}