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


    //Associe les types à leur images (en fonction de leur niveau d'amélioration également)
    private void initialiserImages() {
        imagesPieges.put("BARRICADE_BOIS", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png").toString()));
        imagesPieges.put("TOUR_ARCHERS", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("CANON", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("DRAGON", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("MAGMA", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("TRAPPE", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));

        imagesPieges.put("BARRICADE_BOIS2", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("TOUR_ARCHERS2", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("CANON2", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("DRAGON2", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("MAGMA2", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("TRAPPE2", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png").toString()));

        imagesPieges.put("BARRICADE_BOIS3", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png").toString()));
        imagesPieges.put("TOUR_ARCHERS3", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("CANON3", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("DRAGON3", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("MAGMA3", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("TRAPPE3", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));

        imagesPieges.put("BARRICADE_BOIS4", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("TOUR_ARCHERS4", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("CANON4", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("DRAGON4", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("MAGMA4", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("TRAPPE4", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png").toString()));

        imagesPieges.put("BARRICADE_BOIS5", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png").toString()));
        imagesPieges.put("TOUR_ARCHERS5", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("CANON5", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("DRAGON5", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("MAGMA5", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("TRAPPE5", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
    }

    public Image getImagePour(String libelle) {
        return imagesPieges.get(libelle);
    }

    public void afficherPiegeSurMap(Piege p, String type, Pane pan, GestionnaireClic gestionnaireClic) {
        //création de l'image du piège en fonction de son type
        ImageView imageSurMap = new ImageView(this.getImagePour(type));
        imageSurMap.setFitWidth(tailleTuile);
        imageSurMap.setFitHeight(tailleTuile);
        imageSurMap.setLayoutX(p.getX() * tailleTuile);
        imageSurMap.setLayoutY(p.getY() * tailleTuile);

        //Ajout d'attributs à l'image et au piège pour les associer
        imageSurMap.getProperties().put("modele", p);
        p.getProperties().put("node_image", imageSurMap);

        gestionnaireClic.configurerClic(imageSurMap, (int) p.getY() * tailleTuile, (int) p.getX() * tailleTuile, type, p);

        //Création de la barre de vie seulement pour les pièges destructibles (avec pdv)
        if (p instanceof Destructible) {
            Destructible piegeDestructible = (Destructible) p;

            //création de la barre de vie
            ProgressBar barreDeVie = new ProgressBar();
            barreDeVie.setPrefWidth(tailleTuile);    //sa longueur
            barreDeVie.setPrefHeight(10);   //sa largeur
            barreDeVie.setStyle("-fx-accent: #2ecc71;");    //sa couleur (verte)

            //on la place sur la même colonne que le piège mais un peu au dessus (de 8px)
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

            //ajout de ma barre de vie au pan
            if (pan != null) {
                pan.getChildren().add(barreDeVie);
            }
        }

        //ajout du piège au pan
        if (pan != null) {
            pan.getChildren().add(imageSurMap);
        }
    }

    public void supprimerPiegeDeLaMap(Piege p, Pane pan) {
        if (p != null && pan != null) {
            //rangement de ma barre de vie ET de son image dans son "bagage" personnel
            ImageView imageSurMap = (ImageView) p.getProperties().get("node_image");
            ProgressBar barreDeVie = (ProgressBar) p.getProperties().get("node_barre");

            //surrpime l'image du piège si elle est non nulle
            if (imageSurMap != null) {
                pan.getChildren().remove(imageSurMap);
            }
            //surrpime l'image du piège si il en possède une
            if (barreDeVie != null) {
                pan.getChildren().remove(barreDeVie);
            }
        }
    }
}