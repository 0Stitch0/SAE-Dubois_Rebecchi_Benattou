package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import javafx.util.Duration;
import universite_paris8.iut.mdubois.killer_princess.modele.Carte;
import universite_paris8.iut.mdubois.killer_princess.modele.Ennemis;
import universite_paris8.iut.mdubois.killer_princess.modele.Entite;
import universite_paris8.iut.mdubois.killer_princess.vue.VueCarte;
import universite_paris8.iut.mdubois.killer_princess.vue.VueEnnemis;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class Controleur implements Initializable {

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

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        carte = new Carte();
        vueCarte = new VueCarte(panneauTuile, carte);
        vueEnnemis = new VueEnnemis(paneEntitee);
        ennemis = new Ennemis(500, 155, carte, 20);
        vueEnnemis.getImageViewsEn().translateXProperty().bind(ennemis.getXProp());
        vueEnnemis.getImageViewsEn().translateYProperty().bind(ennemis.getYProp());
        listEntite = new ArrayList<>();
        listEntite.add(ennemis);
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
                    if (temps % 5 == 0) { //ici mettre truc qui "arrive" tel que le deplacment??
                       // System.out.println("un tour");
                        ennemis.mouvementAutoVersObjctif();
                    }
                    temps++;
                })
        );
        gameLoop.getKeyFrames().add(kf);
    }
}
