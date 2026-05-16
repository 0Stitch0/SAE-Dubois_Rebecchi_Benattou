package universite_paris8.iut.lrebecchi.killer_princess;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Launcher extends Application {
    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(Launcher.class.getResource("/universite_paris8/iut/lrebecchi/killer_princess/Vue/vue.fxml"));

        Scene scene = new Scene(fxmlLoader.load(),1920,1080);

        stage.setTitle("Killer Princess - Tower Defense");
        stage.setScene(scene);
        stage.setResizable(false);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}