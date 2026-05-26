package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.scene.image.Image;
import universite_paris8.iut.mdubois.killer_princess.modele.*;

import java.util.HashMap;

public class FabriquePiege {
    private HashMap<String, Image> imagesPieges;

    public FabriquePiege() {
        this.imagesPieges = new HashMap<>();
        initialiserImages();
    }

    //Crée l'image
    private void initialiserImages() {
        imagesPieges.put("BARRICADE_BOIS", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png").toString()));
        imagesPieges.put("TOUR_ARCHERS", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("CANON", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("DRAGON", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("MAGMA", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
        imagesPieges.put("TRAPPE", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
    }

    //Crée le piège
    public Piege creerInstancePiege(String type) {
        switch (type) {
            case "BARRICADE_BOIS":
                return new BarricadeBois();
            case "TOUR_ARCHERS":
                return new TourDarchers();
            case "CANON":
                return new Canon();
            case "DRAGON":
                return new Dragon();
            case "MAGMA":
                return new Magma();
            case "TRAPPE":
                return new Trappe();
            default:
                return null;
        }
    }

    public int getCoutPour(String type) {
        Piege piegeTemporaire = this.creerInstancePiege(type);

        if (piegeTemporaire != null) {
            return piegeTemporaire.getCout();
        }
        return 0;
    }

    public Image getImagePour(String type) {
        return imagesPieges.get(type);
    }
}