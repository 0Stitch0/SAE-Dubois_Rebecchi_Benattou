package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.scene.image.Image;

import java.util.HashMap;

public class FabriquePiege {
    private HashMap<String, Image> imagesPieges;

    public FabriquePiege() {
        this.imagesPieges = new HashMap<>();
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