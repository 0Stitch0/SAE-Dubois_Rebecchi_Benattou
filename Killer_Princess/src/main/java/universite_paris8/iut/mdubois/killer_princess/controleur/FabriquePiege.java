package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.scene.image.Image;
import universite_paris8.iut.mdubois.killer_princess.modele.BarricadeBois;
import universite_paris8.iut.mdubois.killer_princess.modele.Piege;
import java.util.HashMap;

public class FabriquePiege {
    private HashMap<String, Image> imagesPieges;

    public FabriquePiege() {
        this.imagesPieges = new HashMap<>();
        initialiserImages();
    }

    //Crée l'image
    private void initialiserImages() {
        System.out.println(
                getClass().getResource(
                        "/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png"
                )
        );
        imagesPieges.put("BARRICADE_BOIS", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png").toString()));
        imagesPieges.put("B", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png").toString()));
    }

    //Crée le piège
    public Piege creerInstancePiege(String type) {
        switch (type) {
            case "BARRICADE_BOIS":
                return new BarricadeBois();
            case "B":
                return new BarricadeBois();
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