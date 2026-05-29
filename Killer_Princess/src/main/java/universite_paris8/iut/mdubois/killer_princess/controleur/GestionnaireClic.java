package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import universite_paris8.iut.mdubois.killer_princess.modele.Jeu;
import universite_paris8.iut.mdubois.killer_princess.modele.Piege;

public class GestionnaireClic {
    private Jeu partie;
    private GestionnaireImage gestionnaireImages;
    private Button bulleAmelioration;

    public GestionnaireClic(Jeu partie, GestionnaireImage gestionnaireImages, Button bulleAmelioration) {
        this.partie = partie;
        this.gestionnaireImages = gestionnaireImages;
        this.bulleAmelioration = bulleAmelioration;
        this.bulleAmelioration.setVisible(false);
    }

    public void configurerClic(ImageView imageSurMap, int col, int lig, int tailleTuile, String type, Piege p) {
        imageSurMap.setOnMouseClicked(clickEvent -> {
            boolean bulleEstSurCePiege = this.bulleAmelioration.isVisible() && this.bulleAmelioration.getLayoutX() == (col * tailleTuile);

            if (!bulleEstSurCePiege) {
                partie.selectionnerPiege(p);

                this.bulleAmelioration.setLayoutX(col * tailleTuile);
                this.bulleAmelioration.setLayoutY((lig * tailleTuile) - 30);

                if (p.getNiveau() >= p.getNivMax()) {
                    this.bulleAmelioration.setText("Niveau Max !");
                    this.bulleAmelioration.setStyle("-fx-background-color: green; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;");
                }
                else if (p.getCoutAmelioration() > this.partie.getOr().get()) {
                    this.bulleAmelioration.setText("Plus d'or !");
                    this.bulleAmelioration.setStyle("-fx-background-color: darkgrey; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;");
                }
                else {
                    this.bulleAmelioration.setText(p.getCoutAmelioration() + " pieces");
                    this.bulleAmelioration.setStyle("-fx-background-color: lightblue; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;");
                }

                this.bulleAmelioration.setVisible(true);
                this.bulleAmelioration.toFront();
            }

            else {
                if (p.getNiveau() < p.getNivMax()) {
                    partie.selectionnerPiege(p);

                    executerActionSurPiegeSelectionne();

                    Image nouvelleImage = gestionnaireImages.getImagePour(type + p.getNiveau());
                    if (nouvelleImage != null) {
                        imageSurMap.setImage(nouvelleImage);
                    }
                }

                this.bulleAmelioration.setVisible(false);
            }

            clickEvent.consume();
        });
    }

    public void executerActionSurPiegeSelectionne() {
        Piege piege = partie.getPiegeSelectionne();

        if (piege != null) {
            int cout = piege.getCoutAmelioration();
            if (partie.getOr().get() >= cout && piege.getNiveau() < 5) {
                partie.depenserOr(cout);
                piege.amelioration();
            } else {
                System.out.println("Pas assez d'or pour améliorer !");
            }

            partie.deselectionner();
        }
    }
}