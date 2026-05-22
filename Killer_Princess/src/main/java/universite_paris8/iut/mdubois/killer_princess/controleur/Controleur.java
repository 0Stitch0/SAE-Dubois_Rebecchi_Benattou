package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.image.ImageView;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.TilePane;
import javafx.scene.text.Text;
import javafx.util.Duration;
import universite_paris8.iut.mdubois.killer_princess.modele.BarricadeBois;
import universite_paris8.iut.mdubois.killer_princess.modele.Entite;
import universite_paris8.iut.mdubois.killer_princess.modele.Map;
import universite_paris8.iut.mdubois.killer_princess.modele.Piege;
import universite_paris8.iut.mdubois.killer_princess.vue.VueMap;
import javafx.scene.layout.Pane;

import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class Controleur implements Initializable {

    @FXML
    private TilePane panneauTuile;
    private Map map;
    private VueMap vueMap;
    @FXML private Text goldDisplay;
    @FXML private Text waveDisplay;
    private int temps;
    private Timeline gameLoop;
    private int or = 200;
    private int currentWave = 1;
    private boolean isPaused = false;
    @FXML private ImageView ennemie;
    @FXML private ImageView pi;
    private ArrayList<Piege> listePieges = new ArrayList<>();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        map = new Map();
        vueMap = new VueMap(panneauTuile, map);

        panneauTuile.setPickOnBounds(true);
        panneauTuile.setMinSize(960, 672); // 30 colonnes x 21 lignes en 32px

        Pane conteneurEnnemis = (Pane) pi.getParent();
        if (conteneurEnnemis != null) {
            conteneurEnnemis.setPickOnBounds(false);
        }

        pi.setMouseTransparent(false);
        pi.setPickOnBounds(true);

        configurerSourceDrag();
        configurerCibleDrag();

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

    private void configurerSourceDrag() {
        pi.setOnDragDetected(event -> {
            Dragboard db = pi.startDragAndDrop(TransferMode.ANY);
            String urlImage = pi.getImage().getUrl();
            javafx.scene.image.Image imageFantome = new javafx.scene.image.Image(urlImage, 64, 64, true, true);

            db.setDragView(imageFantome);

            db.setDragViewOffsetX(16);
            db.setDragViewOffsetY(16);

            ClipboardContent content = new ClipboardContent();
            content.putString("BARRICADE_BOIS");
            db.setContent(content);

            event.consume();
        });
    }

    private void configurerCibleDrag() {
        panneauTuile.setOnDragOver(event -> {
            if (event.getGestureSource() != panneauTuile && event.getDragboard().hasString()) {
                event.acceptTransferModes(TransferMode.COPY_OR_MOVE);
            }
            event.consume();
        });

        panneauTuile.setOnDragDropped(event -> {
            double xSouris = event.getX();
            double ySouris = event.getY();

            int tailleTuile = map.getTailleTuile();

            int col = (int) (xSouris / tailleTuile);
            int lig = (int) (ySouris / tailleTuile);

            int nbColonnes = map.getColonne();
            int indexTuile = col + (lig * nbColonnes);

            System.out.println("Calcul effectué -> Case : [" + col + ", " + lig + "] | Index final : " + indexTuile);   //affichage test

            Piege maBarricade = new BarricadeBois();

            maBarricade.setX(col);
            maBarricade.setY(lig);

            listePieges.add(maBarricade);

            or = or-maBarricade.getCout();

            System.out.println("Piège créé ! Total dans la liste : " + listePieges.size()); //affichage test

            ImageView imageSurMap = new ImageView(pi.getImage());
            imageSurMap.setFitWidth(tailleTuile);
            imageSurMap.setFitHeight(tailleTuile);

            panneauTuile.getChildren().set(indexTuile, imageSurMap);    //remplace la tuile par l'image, à changer je pense

            event.consume();
        });
    }
}
