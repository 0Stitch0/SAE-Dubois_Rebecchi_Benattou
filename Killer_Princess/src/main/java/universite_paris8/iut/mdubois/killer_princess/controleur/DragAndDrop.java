package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import universite_paris8.iut.mdubois.killer_princess.modele.Jeu;
import universite_paris8.iut.mdubois.killer_princess.modele.Map;
import universite_paris8.iut.mdubois.killer_princess.modele.Piege;
import universite_paris8.iut.mdubois.killer_princess.modele.FabriquePiege;

public class DragAndDrop {
    private Map map;
    private TilePane panneauTuile;
    private FabriquePiege fabriquePiege;
    private GestionnaireImage gestionnaireImages;
    private Pane pan;
    private Jeu partie;
    private Button bulleAmelioration;
    private GestionnaireClic gestionnaireClic;

    public DragAndDrop(Map map, TilePane panneauTuile, FabriquePiege fabriquePiege, Pane pan, Jeu partie) {
        this.map = map;
        this.panneauTuile = panneauTuile;
        this.pan = pan;
        this.partie = partie;

        this.fabriquePiege = fabriquePiege;
        this.gestionnaireImages = new GestionnaireImage();

        this.bulleAmelioration = new Button();
        if (pan != null) {
            pan.getChildren().add(this.bulleAmelioration);
        }

        this.panneauTuile.setOnMouseClicked(event -> {
            if (this.bulleAmelioration.isVisible()) {
                this.bulleAmelioration.setVisible(false);
                partie.deselectionner();
                System.out.println("Bulle fermée en cliquant sur le sol.");
            }
        });

        this.gestionnaireClic = new GestionnaireClic(partie, gestionnaireImages, bulleAmelioration);
    }

    public void configurerSourceDrag(ImageView... boutonsBoutique) {
        javafx.event.EventHandler<javafx.scene.input.MouseEvent> auDragSurBouton = event -> {
            ImageView boutonClique = (ImageView) event.getSource();
            String libelleObjet = boutonClique.getId();

            if (partie.getOr().get() < fabriquePiege.getCoutPour(libelleObjet)) {
                event.consume();
                return;
            }
            Dragboard db = boutonClique.startDragAndDrop(TransferMode.ANY);
            String urlImage = boutonClique.getImage().getUrl();
            javafx.scene.image.Image imageFantome = new javafx.scene.image.Image(urlImage, 64, 64, true, true);

            db.setDragView(imageFantome);
            db.setDragViewOffsetX(32);
            db.setDragViewOffsetY(32);

            ClipboardContent content = new ClipboardContent();
            content.putString(libelleObjet);
            db.setContent(content);

            event.consume();
        };
        for (ImageView bouton : boutonsBoutique) {
            bouton.setOnDragDetected(auDragSurBouton);
        }
    }

    private void placerPiege(String type, int col, int lig) {
        Piege nouveauPiege = fabriquePiege.creerInstancePiege(type);

        if (nouveauPiege != null) {
            nouveauPiege.setX(col);
            nouveauPiege.setY(lig);
            partie.ajouterPiege(nouveauPiege);
            partie.depenserOr(nouveauPiege.getCout());
            afficherPiegeSurMap(col, lig, type, nouveauPiege);
        }
    }

    private void afficherPiegeSurMap(int col, int lig, String type, Piege p) {
        int tailleTuile = map.getTailleTuile();

        ImageView imageSurMap = new ImageView(gestionnaireImages.getImagePour(type));
        imageSurMap.setFitWidth(tailleTuile);
        imageSurMap.setFitHeight(tailleTuile);
        imageSurMap.setLayoutX(col * tailleTuile);
        imageSurMap.setLayoutY(lig * tailleTuile);

        gestionnaireClic.configurerClic(imageSurMap, col, lig, tailleTuile, type, p);

        if (pan != null) {
            pan.getChildren().add(imageSurMap);
        }
        System.out.println(" créé [" + col + "," + lig + "]");
        partie.affichage();
    }

    public void configurerCibleDrag() {
        panneauTuile.setOnDragOver(event -> {
            if (event.getGestureSource() != panneauTuile && event.getDragboard().hasString()) {
                event.acceptTransferModes(TransferMode.COPY_OR_MOVE);
            }
            event.consume();
        });
        panneauTuile.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            boolean succes = false;

            if (db.hasString()) {
                String typePiegeEnCours = db.getString();

                double xSouris = event.getX();
                double ySouris = event.getY();
                int tailleTuile = map.getTailleTuile();

                int col = (int) (xSouris / tailleTuile);
                int lig = (int) (ySouris / tailleTuile);

                if (!partie.caseOccupee(lig, col)) {
                    placerPiege(typePiegeEnCours, col, lig);
                    succes = true;
                } else {
                    System.out.println("Case occupée !");
                }
            }
            event.setDropCompleted(succes);
            event.consume();
        });
    }
}