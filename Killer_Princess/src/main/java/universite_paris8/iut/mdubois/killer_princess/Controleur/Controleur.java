package universite_paris8.iut.mdubois.killer_princess.Controleur;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.util.Duration;
import universite_paris8.iut.mdubois.killer_princess.Controleur.*;

import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ResourceBundle;

public class Controleur implements Initializable {

    @FXML
    private Pane gamePane;
    @FXML
    private Text goldDisplay;
    @FXML
    private Text waveDisplay;
    private int temps;
    private Timeline gameLoop;
    private int gold = 200;
    private int enemiesKilled = 0;
    private int currentWave = 1;
    private boolean isPaused = false;
    private Circle c1;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        c1 = new Circle();
        initAnimation();
        gameLoop.play();
    }

    private void initAnimation() {
        c1.setFill(Color.GREEN);
        c1.setCenterX(10);
        c1.setCenterY(10);
        c1.setRadius(10);
        c1.setLayoutX(10);
        c1.setLayoutY(10);
        gameLoop = new Timeline();
        temps = 0;
        gameLoop.setCycleCount(Timeline.INDEFINITE);

        KeyFrame kf = new KeyFrame(
                // on définit le FPS (nbre de frame par seconde)
                Duration.seconds(0.017),
                // on définit ce qui se passe à chaque frame
                // c'est un eventHandler d'ou le lambda
                (ev -> {
                    if (temps == 100) {
                        System.out.println("fini");
                        gameLoop.stop();
                    } else if (temps % 5 == 0) {
                        System.out.println("un tour");
                        c1.setTranslateX(c1.getLayoutX()+5);
                        c1.setTranslateY(c1.getLayoutY()+5);
                    }
                    temps++;
                })
        );
        gameLoop.getKeyFrames().add(kf);
    }
}
