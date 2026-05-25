package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.scene.layout.VBox;

public class Style {

    public static void styleCarteHover(VBox carte){
        carte.setOnMouseEntered(e -> {
            carte.setScaleX(1.15);
            carte.setScaleY(1.15);
        });

        carte.setOnMouseExited(e -> {
            carte.setScaleX(1);
            carte.setScaleY(1);
        });
    }
}
