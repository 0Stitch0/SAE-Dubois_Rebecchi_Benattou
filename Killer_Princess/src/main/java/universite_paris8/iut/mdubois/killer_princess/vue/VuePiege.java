package universite_paris8.iut.mdubois.killer_princess.vue;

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
}
