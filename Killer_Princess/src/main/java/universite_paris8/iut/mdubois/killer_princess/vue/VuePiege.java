package universite_paris8.iut.mdubois.killer_princess.vue;

import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

import java.util.HashMap;

public class VuePiege {
    private HashMap<String, Image> imagesPieges;
    private HashMap<String, Image> imagesEnnemis;

    public VuePiege() {
        this.imagesPieges = new HashMap<>();
        this.imagesEnnemis = new HashMap<>();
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

        imagesPieges.put("RAT", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png").toString()));
        imagesPieges.put("CHEVALIER", new Image(getClass().getResource("/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png").toString()));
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
