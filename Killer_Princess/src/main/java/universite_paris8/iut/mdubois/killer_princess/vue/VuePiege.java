package universite_paris8.iut.mdubois.killer_princess.vue;

import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import universite_paris8.iut.mdubois.killer_princess.controleur.GestionnaireClic;
import universite_paris8.iut.mdubois.killer_princess.modele.Destructible;
import universite_paris8.iut.mdubois.killer_princess.modele.Piege;
import java.util.HashMap;

public class VuePiege {
    private HashMap<String, Image> imagesPieges;
    private int tailleTuile = 32;

    public VuePiege() {
        this.imagesPieges = new HashMap<>();
        initialiserImages();
    }

    private void initialiserImages() {
        imagesPieges.put("BARRICADE_BOIS", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Inventaire/Barricade.png").toString()));
        imagesPieges.put("TOUR_ARCHERS", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Tour_Archer.png").toString()));
        imagesPieges.put("CANON", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Canon.png").toString()));
        imagesPieges.put("DRAGON", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("MAGMA", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Magma.png").toString()));
        imagesPieges.put("TRAPPE", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Trappe.png").toString()));

        imagesPieges.put("BARRICADE_BOIS2", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Inventaire/Barricade.png").toString()));
        imagesPieges.put("TOUR_ARCHERS2", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Tour_Archer.png").toString()));
        imagesPieges.put("CANON2", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Canon.png").toString()));
        imagesPieges.put("DRAGON2", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("MAGMA2", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Magma.png").toString()));
        imagesPieges.put("TRAPPE2", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Trappe.png").toString()));

        imagesPieges.put("BARRICADE_BOIS3", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Inventaire/Barricade.png").toString()));
        imagesPieges.put("TOUR_ARCHERS3", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Tour_Archer.png").toString()));
        imagesPieges.put("CANON3", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Canon.png").toString()));
        imagesPieges.put("DRAGON3", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("MAGMA3", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Magma.png").toString()));
        imagesPieges.put("TRAPPE3", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Trappe.png").toString()));

        imagesPieges.put("BARRICADE_BOIS4", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Inventaire/Barricade.png").toString()));
        imagesPieges.put("TOUR_ARCHERS4", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Tour_Archer.png").toString()));
        imagesPieges.put("CANON4", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Canon.png").toString()));
        imagesPieges.put("DRAGON4", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("MAGMA4", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Magma.png").toString()));
        imagesPieges.put("TRAPPE4", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Trappe.png").toString()));

        imagesPieges.put("BARRICADE_BOIS5", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Inventaire/Barricade.png").toString()));
        imagesPieges.put("TOUR_ARCHERS5", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Tour_Archer.png").toString()));
        imagesPieges.put("CANON5", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Canon.png").toString()));
        imagesPieges.put("DRAGON5", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("MAGMA5", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Magma.png").toString()));
        imagesPieges.put("TRAPPE5", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Piege/Trappe.png").toString()));
    }

    public Image getImagePour(String libelle) {
        return imagesPieges.get(libelle);
    }

    public void afficherPiegeSurMap(Piege p, String type, Pane pan, GestionnaireClic gestionnaireClic) {
        ImageView imageSurMap = new ImageView(this.getImagePour(type));
        imageSurMap.setFitWidth(tailleTuile);
        imageSurMap.setFitHeight(tailleTuile);
        imageSurMap.setLayoutX(p.getX());  // déjà en pixels
        imageSurMap.setLayoutY(p.getY());

        //Ajout d'attributs à l'image et au piège pour les associer
        imageSurMap.getProperties().put("modele", p);
        p.getProperties().put("node_image", imageSurMap);

        //gestionnaireClic.configurerClic(imageSurMap, (int) p.getY() * tailleTuile, (int) p.getX() * tailleTuile, type, p);
        gestionnaireClic.configurerClic(imageSurMap, (int) p.getY(), (int) p.getX(), type, p);

        //Création de la barre de vie
        if (p instanceof Destructible) {
            Destructible piegeDestructible = (Destructible) p;
            ProgressBar barreDeVie = new ProgressBar();
            barreDeVie.setLayoutX(p.getX());
            barreDeVie.setLayoutY(p.getY() - 8);
            barreDeVie.setStyle("-fx-accent: #2ecc71;");
            barreDeVie.setLayoutX(p.getX() * tailleTuile);
            barreDeVie.setLayoutY((p.getY() * tailleTuile) - 8);

            //La barre diminue correctement au contact de l'ennemi
            barreDeVie.progressProperty().bind(
                    piegeDestructible.getPdvProperty().divide((double) piegeDestructible.getVie())
            );

            //La barre s'affiche uniquement si les PV actuels sont inférieurs aux PV de base (contact avec l'ennemi)
            barreDeVie.visibleProperty().bind(
                    piegeDestructible.getPdvProperty().lessThan((double) piegeDestructible.getVie())
            );

            //Stockage de la barre de vie dans le piège
            p.getProperties().put("node_barre", barreDeVie);

            if (pan != null) {
                pan.getChildren().add(barreDeVie);
                barreDeVie.toBack();
            }
        }

        if (pan != null) {
            pan.getChildren().add(imageSurMap);
            imageSurMap.toBack();//pour avoir les images des piege en dessous des ennemsi utile dasn visuel trappe
        }
    }

    public void supprimerPiegeDeLaMap(Piege p, Pane pan) {
        if (p != null && pan != null) {
            ImageView imageSurMap = (ImageView) p.getProperties().get("node_image");
            ProgressBar barreDeVie = (ProgressBar) p.getProperties().get("node_barre");

            if (imageSurMap != null) {
                pan.getChildren().remove(imageSurMap);
            }
            if (barreDeVie != null) {
                pan.getChildren().remove(barreDeVie);
            }
            System.out.println("Piège nettoyé de la carte.");
        }
    }
}