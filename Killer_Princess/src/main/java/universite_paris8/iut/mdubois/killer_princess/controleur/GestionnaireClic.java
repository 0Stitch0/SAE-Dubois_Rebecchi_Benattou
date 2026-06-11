package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import universite_paris8.iut.mdubois.killer_princess.modele.Jeu;
import universite_paris8.iut.mdubois.killer_princess.modele.Piege;
import universite_paris8.iut.mdubois.killer_princess.vue.VuePiege;

public class GestionnaireClic {
    private Jeu partie;
    private VuePiege vuePiege;
    private Button bulleAmelioration;
    private Controleur controleur;
    private Pane paneEntitee;
    private HBox menuFlottant;

    public GestionnaireClic(Jeu partie, VuePiege gestionnaireImages, Button bulleAmelioration, Controleur c, Pane paneEntitee) {
        this.partie = partie;
        this.vuePiege = gestionnaireImages;
        this.bulleAmelioration = bulleAmelioration;
        this.bulleAmelioration.setVisible(false);
        this.controleur = c;
        this.paneEntitee = paneEntitee;

        // Initialisation de la HBox
        this.menuFlottant = new HBox(5);
        this.menuFlottant.setStyle("-fx-padding: 2; -fx-background-radius: 5;");
        this.menuFlottant.setVisible(false);

        this.paneEntitee.getChildren().add(menuFlottant);
    }

    public void configurerClic(ImageView imageSurMap, int caseLigne, int caseColonne, String type, Piege p) {
        imageSurMap.setOnMouseClicked(clickEvent -> {
            if (controleur.isPaused()) {
                clickEvent.consume();
            }
            else {
                boolean bulleEstSurCePiege = this.menuFlottant.isVisible() && this.menuFlottant.getLayoutX() == (caseColonne - 60);

                if (!bulleEstSurCePiege) {
                    partie.selectionnerPiege(p);

                    //Positionnement
                    this.menuFlottant.setLayoutX(caseColonne - 60);
                    this.menuFlottant.setLayoutY(caseLigne - 35);
                    this.menuFlottant.getChildren().clear();

                    Button btnAmeliorer = creerBoutonAmeliorer(imageSurMap, type, p);
                    Button btnVendre = creerBoutonVendre(imageSurMap, p);

                    //Assemblage
                    this.menuFlottant.getChildren().addAll(btnAmeliorer, btnVendre);
                    this.menuFlottant.setVisible(true);
                    this.menuFlottant.toFront();
                } else {
                    this.menuFlottant.setVisible(false);
                }
                clickEvent.consume();
            }
        });
    }

    private Button creerBoutonAmeliorer(ImageView imageSurMap, String type, Piege p) {
        Button btn = new Button();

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
            deco = "-fx-background-color: #2980b9; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 5;";

            btn.setOnAction(e -> {
                if (controleur.isPaused()) {
                    e.consume();
                }
                else {
                    partie.selectionnerPiege(p);
                    partie.AmeliorerPiege();

                    Image nouvelleImage = vuePiege.getImagePour(type + p.getNiveau());
                    if (nouvelleImage != null) {
                        imageSurMap.setImage(nouvelleImage);
                    }
                    this.menuFlottant.setVisible(false);
                }
            });
        }
        btn.setText(texte);
        btn.setStyle(deco);
        btn.setVisible(true);

        return btn;
    }

    private Button creerBoutonVendre(ImageView imageSurMap, Piege p) {
        Button btn = new Button("Vendre: " + p.prixVente());
        btn.setStyle("-fx-background-color: #c0392b; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 4;");

        btn.setOnAction(e -> {
            if (controleur.isPaused()) {
                e.consume();
            } else {
                this.partie.VendrePiege();
                ProgressBar barreAssociee = (ProgressBar) imageSurMap.getProperties().get("barre");

                //Si l'image possède bien une barre de vie, on l'enlève du panneau
                if (barreAssociee != null) {
                    this.paneEntitee.getChildren().remove(barreAssociee);
                }
                this.paneEntitee.getChildren().remove(imageSurMap);
                this.menuFlottant.setVisible(false);
            }
        });
        return btn;
    }

    public HBox getMenuFlottant() {
        return menuFlottant;
    }
}