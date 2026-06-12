package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import universite_paris8.iut.mdubois.killer_princess.modele.FabriqueInstance;
import universite_paris8.iut.mdubois.killer_princess.modele.Jeu;
import universite_paris8.iut.mdubois.killer_princess.modele.Piege;
import universite_paris8.iut.mdubois.killer_princess.vue.VuePiege;

public class DragAndDrop {
    private TilePane panneauTuile;
    private FabriqueInstance fabriquePiege;
    private Pane pan;
    private Jeu partie;
    private VuePiege vuePiege;
    private Button bulleAmelioration;
    private Controleur controleur;
    private GestionnaireClic gestionnaireClic;
    private static int tailleTuile = 32;

    public DragAndDrop(TilePane panneauTuile, FabriqueInstance fabriquePiege, Pane pan, Jeu partie, VuePiege vuePiege, Controleur c) {
        this.panneauTuile = panneauTuile;
        this.fabriquePiege = fabriquePiege;
        this.pan = pan;
        this.partie = partie;
        this.vuePiege = vuePiege;
        this.bulleAmelioration = new Button();
        this.controleur = c;

        if (pan != null) {
            pan.getChildren().add(this.bulleAmelioration);
        }
        this.gestionnaireClic = new GestionnaireClic(partie, vuePiege, bulleAmelioration, controleur, pan);

        this.panneauTuile.setOnMouseClicked(e -> {
            if (this.bulleAmelioration.isVisible()) {
                this.bulleAmelioration.setVisible(false);
            }
            if (this.gestionnaireClic.getMenuFlottant() != null) {
                this.gestionnaireClic.getMenuFlottant().setVisible(false);
            }
        });
    }

    public GestionnaireClic getGestionnaireClic() {
        return gestionnaireClic;
    }

    public void configurerSourceDrag(ImageView... boutonsBoutique) {
        for (ImageView bouton : boutonsBoutique) {
            bouton.setOnDragDetected(event -> {
                if (controleur.isPaused()) return;

                ImageView boutonClique = (ImageView) event.getSource();
                String libelleObjet = boutonClique.getId();

                if (partie.getOr().get() >= fabriquePiege.getCoutPour(libelleObjet)) {
                    Dragboard db = boutonClique.startDragAndDrop(TransferMode.ANY);

                    javafx.scene.image.Image imageFantome = new javafx.scene.image.Image(boutonClique.getImage().getUrl(), 64, 64, true, true);
                    db.setDragView(imageFantome);
                    db.setDragViewOffsetX(32);
                    db.setDragViewOffsetY(32);

                    ClipboardContent content = new ClipboardContent();
                    content.putString(libelleObjet);
                    db.setContent(content);

                    event.consume();
                }
            });
        }
    }

    public void configurerCibleDrag() {
        panneauTuile.setOnDragOver(event -> {
            if (event.getGestureSource() != panneauTuile && event.getDragboard().hasString()) {
                double x = event.getX();
                double y = event.getY();

                if (partie.getCarte().peutPoserPiege(x, y)) {
                    event.acceptTransferModes(TransferMode.COPY);
                } else {
                    event.acceptTransferModes(TransferMode.NONE);
                }
            }
            event.consume();
        });

        panneauTuile.setOnDragDropped(event -> {
            Dragboard db = event.getDragboard();
            boolean succes = false;

            if (db.hasString() && !controleur.isPaused()) {
                String typePiegeEnCours = db.getString();
                int col = (int) (event.getX() / tailleTuile);
                int lig = (int) (event.getY() / tailleTuile);

                boolean captureReussie = partie.tenterPlacerPiege(typePiegeEnCours, col, lig, fabriquePiege);

                if (captureReussie) {
                    Piege dernierPiege = partie.getDernierPiegeAjoute();
                    vuePiege.afficherPiegeSurMap(dernierPiege, typePiegeEnCours, pan, gestionnaireClic);
                    succes = true;
                } else {
                    System.out.println("Refus Modèle : Placement impossible.");
                }
            }
            event.setDropCompleted(succes);
            event.consume();
        });
    }
}