package universite_paris8.iut.mdubois.killer_princess.vue;

import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

import java.util.HashMap;

public class VuePiege {
    private HashMap<String, Image> imagesPieges;

    public VuePiege(Pane panePiege) {
        this.imagesPieges = new HashMap<>();
        initialiserImages();
    }

    private void chargerImage(String nomPiege, String chemin) {
        var url = getClass().getResource(chemin);
        if (url != null) {
            imagesPieges.put(nomPiege, new Image(url.toString()));
        } else {
            System.err.println("Image non trouvée : " + chemin);
        }
    }

    private void initialiserImages() {
        chargerImage("BARRICADE_BOIS","/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png");
        chargerImage("TOUR_ARCHERS", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        chargerImage("CANON", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        chargerImage("DRAGON", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        chargerImage("MAGMA", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        chargerImage("TRAPPE", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");

        chargerImage("BARRICADE_BOIS2","/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        chargerImage("TOUR_ARCHERS2", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        chargerImage("CANON2", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        chargerImage("DRAGON2", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        chargerImage("MAGMA2", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        chargerImage("TRAPPE2", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");

        chargerImage("BARRICADE_BOIS3","/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png");
        chargerImage("TOUR_ARCHERS3", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        chargerImage("CANON3", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        chargerImage("DRAGON3", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        chargerImage("MAGMA3", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        chargerImage("TRAPPE3", "/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");

    }

    public Image getImagePour(String libelle) {
        return imagesPieges.get(libelle);
    }
}

/*package universite_paris8.iut.mdubois.killer_princess.vue;

import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import universite_paris8.iut.mdubois.killer_princess.modele.Jeu;
import universite_paris8.iut.mdubois.killer_princess.modele.Piege;

public class VuePiege {

    private Pane panePiege;
    private Jeu partie;

    public VuePiege(Pane panePiege){
        this.panePiege = panePiege;
    }

    public void ajouterPiege(ImageView imagePiege){
        panePiege.getChildren().add(imagePiege);
    }

    public void supprimerPiege(ImageView imagePiege){
        panePiege.getChildren().remove(imagePiege);
    }

    public void rafraichirVue(){
        // Séparer les Panes? car sinon ennemie effacer aussi?
    }
}*/
