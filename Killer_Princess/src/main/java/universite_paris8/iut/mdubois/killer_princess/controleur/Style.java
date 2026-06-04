package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.scene.layout.VBox;

import javax.swing.text.html.ImageView;


public class Style {

    public static void styleCarteHover(VBox cartePiege){
        //changement nom carte piège

        cartePiege.setOnMouseEntered(e -> {
            cartePiege.setScaleX(1.15);
            cartePiege.setScaleY(1.15);
        });

        cartePiege.setOnMouseExited(e -> {
            cartePiege.setScaleX(1);
            cartePiege.setScaleY(1);
        });
    }
}
