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

import static universite_paris8.iut.mdubois.killer_princess.controleur.ControleurMenu.mapSelectionnee;

public class Controleur implements Initializable {
    private Carte carte;
    private VueCarte vueCarte;
    private VueEnnemis vueEnnemis;
    private VuePiege vuePiege;
    private int temps;
    private Timeline gameLoop;
    private boolean isPaused = false;
    private FabriqueInstance fabriqueInstance;
    private Jeu partie;
    private AppelVagues spawner;
    private Timeline chronoVagues;
    private Timeline actionSpawn;
    private Timeline pauseInterVague;
    private boolean defaite = false;
    private DragAndDrop gnd;
    private boolean modeRapideDeclenche = false;
    @FXML
    BorderPane root;
    @FXML
    private Pane paneEntitee;
    @FXML
    private ImageView iconMenu;
    @FXML
    private Pane menuJeu;
    @FXML
    private ImageView returnMenu;
    @FXML
    private ImageView backToMenu;
    @FXML
    private ImageView restartGame;
    @FXML
    private StackPane inventaire;
    @FXML
    private HBox top;
    @FXML
    private ImageView iconPause;
    @FXML
    private VBox cartePiege1;
    @FXML
    private VBox cartePiege2;
    @FXML
    private VBox cartePiege3;
    @FXML
    private VBox cartePiege4;
    @FXML
    private VBox cartePiege5;
    @FXML
    private VBox cartePiege6;
    @FXML
    private TilePane panneauTuile;
    @FXML
    private Label goldDisplay;
    @FXML
    private Label waveDisplay;
    @FXML
    private ImageView BARRICADE_BOIS;
    @FXML
    private ImageView TRAPPE;
    @FXML
    private ImageView MAGMA;
    @FXML
    private ImageView TOUR_ARCHERS;
    @FXML
    private ImageView CANON;
    @FXML
    private BoxBlur blur;
    @FXML
    private ImageView nouvelleVague;
    @FXML
    private ImageView trois;
    @FXML
    private ImageView deux;
    @FXML
    private ImageView un;
    @FXML
    private StackPane ecranFinPartie;
    @FXML
    private ImageView victoire;
    @FXML
    private ImageView perte;
    @FXML
    private ImageView imagePrincesse;
    @FXML
    private ImageView imageDragon;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        this.carte = new Carte(mapSelectionnee);
        this.partie = new Jeu(mapSelectionnee, carte);
        this.vueCarte = new VueCarte(panneauTuile, carte);
        this.vueEnnemis = new VueEnnemis(paneEntitee);
        this.spawner = new AppelVagues(partie);
        this.vuePiege = new VuePiege();
        this.fabriqueInstance = new FabriqueInstance(partie);
        this.actionSpawn = new Timeline();
        this.pauseInterVague = new Timeline();
        this.blur = new BoxBlur();
        //this.inventaire.setTranslateY(-100); // Déplace l'inventaire de 20 pixels vers le haut

        this.gnd = new DragAndDrop(panneauTuile, fabriqueInstance, paneEntitee, partie, this);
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
                            if (newVal) {
                                this.vueEnnemis.imageEnnemieEnAttaque(nouvelEnnemi);
                            } else {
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

        // mode normal avec des vagues
        if (!ControleurMenu.survie){
            this.spawner = new AppelVagues(partie);
            if(partie.getGestionnaireVagues().getVagueActuelle().getNum()<4) {
                SpawnVagues();
            }
        }
        // survie mode
        else{
            vagueInfini();
        }

        //changement des images du chateau pour la map2
        if (mapSelectionnee == 2) {
            imagePrincesse.setTranslateX(400);
            imagePrincesse.setTranslateY(-45);
            imagePrincesse.setFitWidth(66.66);
            imagePrincesse.setFitHeight(110);
            imageDragon.setTranslateX(-50);
            imageDragon.setTranslateY(-25);
            imageDragon.setFitWidth(48);
            imageDragon.setFitHeight(66);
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
    public void Dragon() {
        if (!isPaused) {
            partie.declencherBouleDeFeu();
        }
    }

    // Menu du Jeu
    @FXML
    public void menuJeu() {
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
        if (!isPaused)
            switchPause();
    }


    @FXML
    public void backToMenu() throws Exception {
        Son.bruitageSelection();
        FXMLLoader vueFx = new FXMLLoader(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/viewMenu.fxml"));
        Pane rootJeu = vueFx.load();
        Stage stage = (Stage) root.getScene().getWindow();
        stage.setScene(new Scene(rootJeu));
        stage.show();

        // toujours inversion bizarre switchSon
        // if(Menu.switchSon.isSelected()){
        // Son.musiqueDeFond(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Musique/NoceEscape.wav"));
        // }
    }

    @FXML
    public void restartGame() throws Exception {
        Son.bruitageSelection();
        FXMLLoader vueFx = new FXMLLoader(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/view.fxml"));
        Pane rootJeu = vueFx.load();
        Stage stage = (Stage) root.getScene().getWindow();
        stage.setScene(new Scene(rootJeu));
        stage.show();
    }

    @FXML
    public void returnToGame() {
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
                Duration.seconds(0.017),
                (ev -> {
                    if (this.isPaused) {
                        return;
                    }
                    if (!partie.estPartiePerdue() && !partie.estPartieGagnee()) {
                        partie.mettreAJour();
                        temps++;

                        if(!ControleurMenu.survie) {
                            skipTimerVagues();
                        }
                    } else {
                        ecranFinPartie.setOpacity(1.0);
                        ecranFinPartie.setMouseTransparent(false);

                        if (partie.estPartiePerdue()) {
                            perte.setOpacity(1);
                            affichageFinPartie(perte);
                        } else {
                            victoire.setOpacity(1);
                            affichageFinPartie(victoire);
                        }
                        finPartie();
                    }
                })
        );
        gameLoop.getKeyFrames().add(kf);
    }

    public void affichageFinPartie(ImageView i) {
        menuJeu();
        menuJeu.getChildren().add(i);
    }

    @FXML
    public void basculerPause() {
        Son.bruitageSelection();
        switchPause();
    }

    public void finPartie() {
        gameLoop.stop();
        chronoVagues.stop();
        actionSpawn.stop();
        pauseInterVague.stop();
    }

    //change l'état du jeu en pause/play
    public void switchPause() {
        this.isPaused = !this.isPaused;         //inverse le booléen de pause
        if (this.isPaused) {            //si le bouton devient vrai on met en pause toutes les TimeLine initialisée dans le Controleur
            gameLoop.pause();
            if (chronoVagues != null) chronoVagues.pause();
            if (actionSpawn != null) actionSpawn.pause();
            if (pauseInterVague != null) pauseInterVague.pause();
        } else {                //sinon (booléen faux) on remet en marche toutes les TimeLine initialisée dans le Controleur
            gameLoop.play();
            if (chronoVagues != null && chronoVagues.getStatus() == Timeline.Status.PAUSED) {
                chronoVagues.play();
            }
            if (actionSpawn != null && actionSpawn.getStatus() == Timeline.Status.PAUSED) {
                actionSpawn.play();
            }
            if (pauseInterVague != null && pauseInterVague.getStatus() == Timeline.Status.PAUSED) {
                pauseInterVague.play();
            }
        }
    }

    public boolean isPaused() {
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
                String ennemiNom = fabriqueInstance.retournerStringEnnemi(aleatoireEnnemi);
                // 31 est mieux que 32 car ennemie a moitié sur la map
                Ennemi ennemi = fabriqueInstance.creerInstanceEnnemi(ennemiNom, 29 * 31, aleatoirePositionY * 31);
                partie.ajouterEnnemi(ennemi);
            }
        }));
        chronoVagues.setCycleCount(Timeline.INDEFINITE);
        chronoVagues.play();
    }

    public void SpawnVagues() {
        if (chronoVagues == null || chronoVagues.getStatus() != Timeline.Status.RUNNING) {
            System.out.println("La vague commence !");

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
        this.spawner.spawnUnGroupe();

        //si  la vague est terminée on arrête son TimeLine
        if (partie.getGestionnaireVagues().vagueTerminee()) {
            if (chronoVagues != null) {
                chronoVagues.stop();
            }

            if (partie.getVague().get() < partie.getGestionnaireVagues().getNbTotalVagues()) {      //Si le nombre de vagues final n'est pas atteint
                //Par défaut, s'il reste des monstres vivants, on lance la pause normale de 30 secondes
                if (!partie.getListeEnnemis().isEmpty()) {
                    declencherPauseInterVague(26, 27, 28, 29, 30);
                }
            }
        }
    }

    private void declencherPauseInterVague(double message, double three, double two, double one, double vague) {
        if (partie.getGestionnaireVagues().vagueTerminee() && partie.getVague().get() < partie.getGestionnaireVagues().getNbTotalVagues()) {
            //Timers pour l'affichage du décompte juste avant la vague
            this.pauseInterVague = new Timeline(
                    new KeyFrame(Duration.seconds(message), event -> {
                        nouvelleVague.setOpacity(1);
                    }),
                    new KeyFrame(Duration.seconds(three), event -> {
                        nouvelleVague.setOpacity(0);
                        trois.setOpacity(1);
                    }),
                    new KeyFrame(Duration.seconds(two), event -> {
                        trois.setOpacity(0);
                        deux.setOpacity(1);
                    }),
                    new KeyFrame(Duration.seconds(one), event -> {
                        deux.setOpacity(0);
                        un.setOpacity(1);
                    }),
                    new KeyFrame(Duration.seconds(vague), event -> {
                        un.setOpacity(0);
                        this.modeRapideDeclenche = false;       //rechanche le boolean pour la prochaine vague

                        partie.passerAVagueSuivante();      //change la vague de la classe Jeu
                        SpawnVagues();      //rappel la méthode pour initialiser une TimeLine avec la taille du nombre de groupes de la vague suivante
                    })
            );
            pauseInterVague.setCycleCount(1);   //programme le timer de pause entre vagues pour se lancer qu'une seule fois
            pauseInterVague.play();         //lance le timer
        }
    }

    private void skipTimerVagues(){
        if (partie.getGestionnaireVagues().vagueTerminee() && partie.getListeEnnemis().isEmpty()) {     //On vérifie si la vague a finie de spawner ET qu'il n'y a plus aucun ennemi
            if (!modeRapideDeclenche && partie.getVague().get() < partie.getGestionnaireVagues().getNbTotalVagues()) {
                System.out.println("Tous les ennemis sont morts ! Passage en mode rapide.");

                modeRapideDeclenche = true; // On verrouille pour ne passer ici qu'UNE seule fois
                declencherPauseInterVague(1, 2, 3, 3.5, 4); //Décompte de 3s
            }
        }
    }
}