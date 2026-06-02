package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import universite_paris8.iut.mdubois.killer_princess.modele.Jeu;
import universite_paris8.iut.mdubois.killer_princess.modele.Piege;
import universite_paris8.iut.mdubois.killer_princess.vue.VueUpdatePiege;

public class GestionnaireClic {
    private Jeu partie;
    private VueUpdatePiege gestionnaireImages;
    private Button bulleAmelioration;

    public GestionnaireClic(Jeu partie, VueUpdatePiege gestionnaireImages, Button bulleAmelioration) {
        this.partie = partie;
        this.gestionnaireImages = gestionnaireImages;
        this.bulleAmelioration = bulleAmelioration;
        this.bulleAmelioration.setVisible(false);
    }

    public void configurerClic(ImageView imageSurMap, int caseLigne, int caseColonne, String type, Piege p) {
        imageSurMap.setOnMouseClicked(clickEvent -> {
            boolean bulleEstSurCePiege = this.bulleAmelioration.isVisible() && this.bulleAmelioration.getLayoutX() == (caseColonne-15);

            if (!bulleEstSurCePiege) {
                partie.selectionnerPiege(p);

                this.bulleAmelioration.setLayoutX(caseColonne-15);
                this.bulleAmelioration.setLayoutY(caseLigne - 30);

                String texte;
                String deco;

                if (p.getNiveau() >= p.getNivMax()) {
                    texte = "Niveau Max !";
                    deco = "-fx-background-color: green; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;";
                }
                else if (p.getCoutAmelioration() > this.partie.getOr().get()) {
                    texte = "Plus d'or !";
                    deco = "-fx-background-color: darkgrey; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;";
                }
                else {
                    texte = p.getCoutAmelioration() + " pieces";
                    deco = "-fx-background-color: lightblue; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;";
                }
                this.bulleAmelioration.setText(texte);
                this.bulleAmelioration.setStyle(deco);

                this.bulleAmelioration.setVisible(true);
                this.bulleAmelioration.toFront();
            }

            else {
                if (p.getNiveau() < p.getNivMax()) {
                    partie.selectionnerPiege(p);

                    partie.executerActionSurPiegeSelectionne();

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
}