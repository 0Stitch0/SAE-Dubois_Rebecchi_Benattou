package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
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
import java.util.ResourceBundle;

public class Controleur implements Initializable {
    private Carte carte;
    private VueCarte vueCarte;
    private VueEnnemis vueEnnemis;
    private VuePiege vuePiege;
    private int temps;
    private Timeline gameLoop;
    private boolean isPaused = false;
    private FabriqueInstance fabriquePiege;
    private Jeu partie;
    private AppelVagues spawner;
    private Timeline chronoVagues;
    private Timeline actionSpawn;
    private Timeline pauseInterVague;
    private  DragAndDrop gnd;
    @FXML BorderPane root;
    @FXML private Pane paneEntitee;
    @FXML private ImageView iconMenu;
    @FXML private Pane menuJeu;
    @FXML private ImageView returnMenu;
    @FXML private ImageView settings;
    @FXML private ImageView backToMenu;
    @FXML private ImageView restartGame;
    @FXML private Pane settingsMenu;
    @FXML private Slider sliderMusique;
    @FXML private ToggleSwitch switchSon;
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
    @FXML private StackPane ecranFinPartie;
    @FXML private Label texteFin;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.partie = new Jeu();
        this.carte = new Carte();
        this.vueCarte = new VueCarte(panneauTuile, carte);
        this.vueEnnemis = new VueEnnemis(paneEntitee);
        this.spawner = new AppelVagues(partie);
        this.vuePiege = new VuePiege();
        this.fabriquePiege = new FabriqueInstance(partie);
        this.actionSpawn = new Timeline();
        this.pauseInterVague = new Timeline();
        this.blur = new BoxBlur();
        this.inventaire.setTranslateY(-100); // Déplace l'inventaire de 20 pixels vers le haut

        this.gnd = new DragAndDrop(panneauTuile, fabriquePiege, paneEntitee, partie, this);
        this.gnd.configurerSourceDrag(BARRICADE_BOIS, TRAPPE, MAGMA, TOUR_ARCHERS, CANON);
        this.gnd.configurerCibleDrag();

        this.panneauTuile.setPickOnBounds(true);
        this.panneauTuile.setMinSize(960, 672); // 30 colonnes x 21 lignes en 32px

        if (this.paneEntitee != null) {
            this.paneEntitee.setPickOnBounds(false);
        }
        this.goldDisplay.textProperty().bind(
                this.partie.getOr().asString("Or : %d")
        );
        this.waveDisplay.textProperty().bind(
                this.partie.getVague().asString("Vague : %d /4")
        );
        //Listener des pièges
        this.partie.getListePieges().addListener((ListChangeListener<Piege>) change -> {
            while (change.next()) {
                //Un piège est ajouté via drag and drop
                if (change.wasAdded()) {
                    for (Piege nouveauPiege : change.getAddedSubList()) {
                        this.vuePiege.afficherPiegeSurMap(nouveauPiege, nouveauPiege.getNom(), this.paneEntitee, this.gnd.getGestionnaireClic());
                    }
                }
                //Un piège est vendu ou détruit pas ennemis
                if (change.wasRemoved()) {
                    for (Piege piegeSupprime : change.getRemoved()) {
                        this.vuePiege.supprimerPiegeDeLaMap(piegeSupprime, this.paneEntitee);
                    }
                }
            }
        });
        //Listener des Ennemis Vie
        this.partie.getListeEnnemis().addListener((ListChangeListener<Ennemi>) change -> {
            while (change.next()) {
                //Un ennemi apparait pendant les vagues
                if (change.wasAdded()) {
                    for (Ennemi nouvelEnnemi : change.getAddedSubList()) {
                        this.vueEnnemis.creerVuePourEnnemi(nouvelEnnemi);
                        // Change image si attaque ou run
                        nouvelEnnemi.attaqueProperty().addListener((obs, oldVal, newVal) -> {
                            if(newVal){
                                this.vueEnnemis.imageEnnemieEnAttaque(nouvelEnnemi);
                            }
                            else{
                                this.vueEnnemis.imageEnnemieEnRun(nouvelEnnemi);
                            }
                        });
                    }
                }
                //Un ennemi meurt
                if (change.wasRemoved()) {
                    for (Ennemi ennemiMort : change.getRemoved()) {
                        this.vueEnnemis.supprimerEnnemiDeLaMap(ennemiMort, paneEntitee);
                    }
                }
            }
        });
        this.spawner = new AppelVagues(this.partie);
        if(this.partie.getGestionnaireVagues().getVagueActuelle().getNum()<4) {
            SpawnVagues();
        }
        else{
            System.out.println("perdu !");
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
        this.gameLoop.play();
    }

    @FXML
    public void Dragon(){
        if(!isPaused) {
            partie.declencherBouleDeFeu();
        }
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

        // toujours inversion bizarre switchSon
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
        temps = 0;
        gameLoop.setCycleCount(Timeline.INDEFINITE);

        KeyFrame kf = new KeyFrame(
                // on définit le FPS (nbre de frame par seconde)
             Duration.seconds(0.017),
                // c'est un eventHandler d'ou le lambda   on définit ce qui se passe à chaque frame
                (ev -> {//pas de if pour mouvement lisse pas sacadé

                    //met à jour la partie si elle n'est toujours pas gagnée ou perdue
                    if (!partie.estPartiePerdue() && !partie.estPartieGagnee()) {
                        partie.mettreAJour();
                        temps++;
                    }
                    else{
                        if(partie.estPartiePerdue()){
                            affichageFinPartie("Game Over");
                        }
                        else {
                            affichageFinPartie("WINNER");
                        }
                        finPartie();
                    }
                })
        );
        gameLoop.getKeyFrames().add(kf);
    }

    public void affichageFinPartie(String texte) {
        menuJeu();
        this.texteFin.setText(texte);
        menuJeu.getChildren().add(texteFin);
    }

    @FXML
    public void basculerPause(){
        Son.bruitageSelection();
        switchPause();
    }

    public void finPartie(){
        gameLoop.stop();
        chronoVagues.stop();
        actionSpawn.stop();
        pauseInterVague.stop();
    }

    //change l'état du jeu en pause/play
    public void switchPause(){
        this.isPaused = !this.isPaused;     //inverse le booléen de pause
        if(this.isPaused){      //si le bouton devient vrai on met en pause toutes les TimeLine initialisée dans le Controleur
            gameLoop.pause();
            chronoVagues.pause();
            actionSpawn.pause();
            pauseInterVague.pause();
        }
        else{           //sinon (booléen faux) on remet en marche toutes les TimeLine initialisée dans le Controleur
            gameLoop.play();
            chronoVagues.play();
            actionSpawn.play();
            pauseInterVague.play();
        }
    }

    public boolean isPaused(){
        return this.isPaused;
    }

    public void SpawnVagues() {
        //On vérifie si le chrono n'existe pas ENCORE ou s'il est ARRÊTÉ pour éviter de relancer un deuxième chrono en
        //même temps si le joueur clique plusieurs fois
        if (chronoVagues == null || chronoVagues.getStatus() != Timeline.Status.RUNNING) {
            System.out.println("La vague commence !");

            //On crée une KeyFrame de 1,5 seconde
            KeyFrame actionSpawn = new KeyFrame(
                    Duration.millis(1500),
                    event -> gererApparitionEnnemi()    //À chaque fois que ces 1,5 seconde se terminent, JavaFX exécute la méthode "gererApparitionEnnemi()"
            );
            chronoVagues = new Timeline(actionSpawn);       //On initialise la Timeline avec l'action qu'on vient de définir (gererApparitionEnnemi)

            int nbGroupesDansLaVague = partie.getGestionnaireVagues().getVagueActuelle().getNombreDeGroupes();

            chronoVagues.setCycleCount(nbGroupesDansLaVague);       //On dit au chrono de se répéter à chaque groupe de chaque vague, puis de s'arrêter tout seul.
            chronoVagues.play();    //On lance le chronomètre
        }
    }

    private void gererApparitionEnnemi() {
            this.spawner.spawnUnGroupe();   //Appel la méthode qui initialise les ennemis par Groupe

        if (partie.getGestionnaireVagues().vagueTerminee()) {   //si  la vague est terminée
                if (chronoVagues != null) {
                    chronoVagues.stop();
                }

                if (partie.getVague().get() < partie.getGestionnaireVagues().getNbTotalVagues()) {      //Si le nombre de vagues final n'est pas atteint
                    //Timers pour l'affichage du décompte juste avant la vague
                    this.pauseInterVague = new Timeline(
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
                            //Au bout de 30 secondes
                            new KeyFrame(Duration.seconds(30), event -> {
                                un.setOpacity(0);
                                partie.passerAVagueSuivante();      //change la vague de la classe Jeu
                                SpawnVagues();          //rappel la méthode pour initialiser une TimeLine avec la taille du nombre de groupes de la vague suivante
                            })
                    );
                    pauseInterVague.setCycleCount(1);       //programme le timer de pause entre vagues pour se lancer qu'une seule fois
                    pauseInterVague.play();         //appelle le timer
                } else {
                    System.out.println("Victoire !");
                    chronoVagues.stop();
                }
            }
    }
}