package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import universite_paris8.iut.mdubois.killer_princess.modele.*;
import universite_paris8.iut.mdubois.killer_princess.vue.*;

public class DragAndDrop {
    public final static int tailleTuile=32;
    private TilePane panneauTuile;
    private FabriqueInstance fabriquePiege;
    private VuePiege gestionnaireImages;
    private Pane pan;
    private Jeu partie;
    private VuePiege vuePiege;
    private Button bulleAmelioration;
    private GestionnaireClic gestionnaireClic;
    private Controleur controleur;

    public DragAndDrop(TilePane panneauTuile, FabriqueInstance fabriquePiege, Pane pan, Jeu partie, VuePiege vuePiege, Controleur c) {
        this.panneauTuile = panneauTuile;
        this.fabriquePiege = fabriquePiege;
        this.pan = pan;
        this.partie = partie;
        this.vuePiege = vuePiege;
        this.gestionnaireImages = new VuePiege();
        this.bulleAmelioration = new Button();
        this.controleur = c;

        if (pan != null) {
            pan.getChildren().add(this.bulleAmelioration);
        }

        this.panneauTuile.setOnMouseClicked(e -> {
            if (this.bulleAmelioration.isVisible()) {
                this.bulleAmelioration.setVisible(false);
                System.out.println("Bulle fermée en cliquant sur le sol.");
            }
        });
        this.gestionnaireClic = new GestionnaireClic(partie, gestionnaireImages, bulleAmelioration, controleur, pan);
    }

    public void configurerSourceDrag(ImageView... boutonsBoutique) {
        javafx.event.EventHandler<javafx.scene.input.MouseEvent> auDragSurBouton = event -> {
            ImageView boutonClique = (ImageView) event.getSource();
            String libelleObjet = boutonClique.getId();

            if (partie.getOr().get() >= fabriquePiege.getCoutPour(libelleObjet) && !controleur.isPaused()) {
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
            }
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

    /*monPaneDeGrille.setOnDragDropped(dragEvent -> {
        Dragboard db = dragEvent.getDragboard();
        boolean success = false;

        if (db.hasString()) {
            // 1. Récupérer le nom du piège qui était dragué (ex: "BARRICADE_BOIS")
            String nomPiege = db.getString();

            // 2. Calculer les coordonnées X et Y en pixels sur ton Pane
            // (Exemple : si tes tuiles font 32x32)
            double pixelX = calculerCoordonneeX();
            double pixelY = calculerCoordonneeY();

            // 3. CODE MÉTIER (Modèle)
            // On crée le piège (qui doit être un Destructible si tu veux la barre de vie !)
            Destructible nouveauPiege = partie.getFabrique().creerPiegeDestructible(nomPiege, pixelX, pixelY);
            partie.ajouterPiege(nouveauPiege); // On l'ajoute à la liste du modèle pour les collisions

            // 4. CODE GRAPHIQUE (Vue) - C'EST ICI QU'ON L'APPELLE !
            // On passe le piège qu'on vient de créer et le pane pour qu'il s'affiche dedans
            this.vuePiege.creerVuePourPiege(nouveauPiege, this.paneEntitee);

            success = true;
        }

        dragEvent.setDropCompleted(success);
        dragEvent.consume();
    });*/

    private void afficherPiegeSurMap(int col, int lig, String type, Piege p) {
        ImageView imageSurMap = new ImageView(vuePiege.getImagePour(type));
        imageSurMap.setFitWidth(tailleTuile);
        imageSurMap.setFitHeight(tailleTuile);
        imageSurMap.setLayoutX(col * tailleTuile);
        imageSurMap.setLayoutY(lig * tailleTuile);

        gestionnaireClic.configurerClic(imageSurMap, lig * tailleTuile, col * tailleTuile, type, p);
        //vuePiege.creerVuePourPiege(p, pan);

        if (pan != null) {
            pan.getChildren().add(imageSurMap);
        }
        System.out.println(" créé [" + col + "," + lig + "]");
        //partie.affichage();
    }

    public void configurerCibleDrag() {
        panneauTuile.setOnDragOver(event -> {
            if (event.getGestureSource() != panneauTuile && event.getDragboard().hasString()) {
                double x = event.getX();
                double y = event.getY();

                // On vérifie en temps réel si la souris survole de l'herbe
                if (partie.getCarte().peutPoserPiege(x, y)) {
                    //C'est de l'herbe -> Le curseur montre qu'on peut lâcher
                    event.acceptTransferModes(TransferMode.COPY);
                } else {
                    //C'est un obstacle -> L'image est relâchée dans le gestionnaire
                    event.acceptTransferModes(TransferMode.NONE);
                }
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

                int col = (int) (xSouris / tailleTuile);
                int lig = (int) (ySouris / tailleTuile);

                // Double sécurité : On vérifie que la case finale est libre ET que c'est bien de l'herbe
                if (!partie.caseOccupee(lig, col) && partie.getCarte().peutPoserPiege(xSouris, ySouris)) {
                    placerPiege(typePiegeEnCours, col, lig);
                    succes = true;
                } else {
                    System.out.println("Placement impossible (Case occupée ou mauvais terrain) !");
                }
            }
            event.setDropCompleted(succes);
            event.consume();
        });
    }
}