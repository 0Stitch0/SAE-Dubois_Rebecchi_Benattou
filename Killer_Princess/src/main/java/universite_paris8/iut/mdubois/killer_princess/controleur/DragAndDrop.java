package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.Pane;
import javafx.scene.layout.TilePane;
import universite_paris8.iut.mdubois.killer_princess.modele.Map;
import universite_paris8.iut.mdubois.killer_princess.modele.Piege;
import universite_paris8.iut.mdubois.killer_princess.controleur.FabriquePiege;

import java.util.ArrayList;

public class DragAndDrop {
    private Map map;
    private TilePane panneauTuile;
    private FabriquePiege fabriquePiege;
    private ArrayList<Piege> listePieges;
    private Controleur controleur;
    private Pane pan;

    public DragAndDrop(Controleur controleur, Map map, TilePane panneauTuile, FabriquePiege fabriquePiege, ArrayList<Piege> listePieges, Pane pan) {
        this.controleur = controleur;
        this.map = map;
        this.panneauTuile = panneauTuile;
        this.fabriquePiege = fabriquePiege;
        this.listePieges = listePieges;
        this.pan = pan;
    }

    public void configurerSourceDrag(ImageView... boutonsBoutique) {
        javafx.event.EventHandler<javafx.scene.input.MouseEvent> auClicSurBoutonBoutique = event -> {
            ImageView boutonClique = (ImageView) event.getSource();

            String libelleObjet = boutonClique.getId();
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
            bouton.setOnDragDetected(auClicSurBoutonBoutique);
        }
    }

    public boolean caseOccupee(int ligne, int colonne){
        boolean caseOcc = false;

        int i=0;
        while (i < listePieges.size() && !caseOcc) {
            if (listePieges.get(i).getX() == colonne && listePieges.get(i).getY() == ligne) {
                caseOcc = true;
            }
            i++;
        }
        return caseOcc;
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

                if (!caseOccupee(lig, col)) {
                    Piege nouveauPiege = fabriquePiege.creerInstancePiege(typePiegeEnCours);

                    if (nouveauPiege != null) {
                        nouveauPiege.setX(col);
                        nouveauPiege.setY(lig);
                        listePieges.add(nouveauPiege);

                        double xIm = col * tailleTuile;
                        double yIm = lig * tailleTuile;

                        Image imageCorrespondante = fabriquePiege.getImagePour(typePiegeEnCours);

                        ImageView imageSurMap = new ImageView(imageCorrespondante);
                        imageSurMap.setFitWidth(tailleTuile);

                        imageSurMap.setFitHeight(tailleTuile);
                        imageSurMap.setLayoutX(xIm);
                        imageSurMap.setLayoutY(yIm);

                        if (pan != null) {
                            pan.getChildren().add(imageSurMap);
                        }
                        succes = true;
                        System.out.println(typePiegeEnCours + " créé [" + col + "," + lig + "]");
                    }
                } else {
                    System.out.println("Case occupée !");
                }
            }
            event.setDropCompleted(succes);
            event.consume();
        });
    }
}