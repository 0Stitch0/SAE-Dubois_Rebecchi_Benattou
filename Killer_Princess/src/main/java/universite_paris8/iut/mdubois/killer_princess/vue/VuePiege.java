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
        ImageView imageSurMap = new ImageView(this.getImagePour(type));
        imageSurMap.setFitWidth(tailleTuile);
        imageSurMap.setFitHeight(tailleTuile);



        //Positionnement de l'image
        imageSurMap.setLayoutX(p.getX() * tailleTuile);
        imageSurMap.setLayoutY(p.getY() * tailleTuile);

        //Liaison du système d'amélioration/vente sur cette image
        gestionnaireClic.configurerClic(imageSurMap, (int) p.getY() * tailleTuile, (int) p.getX() * tailleTuile, type, p);

        //On crée la barre de vie
        this.creerVuePourPiege(p, pan, imageSurMap);

        //Ajout final au pane de jeu
        if (pan != null) {
            pan.getChildren().add(imageSurMap);
        }
        System.out.println("Piège créé visuellement [" + p.getX() + "," + p.getY() + "]");
    }

    public void creerVuePourPiege(Piege piege, Pane paneEntitee, ImageView imageSurMap) {
        //Si le piège est destructible, on lui crée et affiche sa barre de vie
        if (piege instanceof Destructible) {
            Destructible piegeDestructible = (Destructible) piege;

            ProgressBar barreDeVie = new ProgressBar();
            barreDeVie.setPrefWidth(tailleTuile);
            barreDeVie.setPrefHeight(10);
            barreDeVie.setStyle("-fx-accent: #2ecc71;");


            //La barre diminue correctement au contact de l'ennemi
            barreDeVie.progressProperty().bind(
                    piegeDestructible.getPdvProperty().divide((double) piegeDestructible.getVie())
            );

            //La barre s'affiche uniquement si les PV actuels sont inférieurs aux PV de base (contact avec l'ennemi)
            barreDeVie.visibleProperty().bind(
                    piegeDestructible.getPdvProperty().lessThan((double) piegeDestructible.getVie())
            );

            barreDeVie.setPrefWidth(32);
            barreDeVie.setPrefHeight(10);

            //Positionnement de la barre juste au-dessus du piège
            barreDeVie.setLayoutX(piege.getX() * tailleTuile);
            barreDeVie.setLayoutY((piege.getY() * tailleTuile) - 8); // 8 pixels au-dessus de l'image

            imageSurMap.getProperties().put("barre", barreDeVie);

            //Ajout de la barre de vie au pane
            if (paneEntitee != null) {
                paneEntitee.getChildren().add(barreDeVie);
            }

            // Supression piège détruit
            ((Destructible) piege).getPdvProperty().addListener((abs, oldVal, newVal) ->{
                if(newVal.intValue() <= 0){
                    paneEntitee.getChildren().remove(imageSurMap);
                }
            });
        }
    }
}