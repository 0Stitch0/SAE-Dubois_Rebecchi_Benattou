package universite_paris8.iut.mdubois.killer_princess.vue;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import universite_paris8.iut.mdubois.killer_princess.modele.Ennemi;

import java.net.URL;
import java.util.HashMap;

public class VueEnnemis {
    private HashMap<String, Image> imageEn;
    @FXML private Pane paneEntitee;
    private ImageView imageViewsEn;

    public VueEnnemis(Pane paneEnnemie){
        imageEn = new HashMap<>();
        this.paneEntitee = paneEnnemie;
        this.imageViewsEn = new ImageView();
        imageViewsEn.setFitHeight(35);
        imageViewsEn.setFitWidth(32);
        paneEnnemie.getChildren().add(imageViewsEn);
        initializeEnnemis();
        affichageEn(40);
    }

    //sencé recup le chemin
    public Image creerImage(String chemin){
        URL urlIm= getClass().getResource(chemin);
        if(urlIm == null){
            System.out.println("Image non trouvée: "+chemin);
            return null;
        }
        return new Image(urlIm.toString());
    }

    public void ajoutPoses(String id, String chemin){
        Image image = creerImage(chemin);
        if(image != null){
            imageEn.put(id, image);
        }
    }

    //tile qui sont entre 10 et 19 compris = sol (10=fer, 11=sable, 12=herbe, ...)
    //tile entre 20 et 29 compris = obstacle (20=arbe, 21=buisson, 22=eau?...)
    //tile entre 30 et 39 compris = piege (30= trappe, 31=magma, ...)
    //id 40 a 49(a augmenter si besoin) compris = images des ennemis

    //va chercher les images dans ressources
    public void initializeEnnemis(){
        ajoutPoses("CHEVALIER","/universite_paris8/iut/mdubois/killer_princess/Ennemie/chevalierTest.png");
        ajoutPoses("RAT","/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png");
        ajoutPoses("SHREK","/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png");
        ajoutPoses("PRINCE","/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png");
    }

    //affiche les images via leurs id
    public void affichageEn(int id){
        Image nouvIm = imageEn.get(id);
        if(nouvIm != null){
            imageViewsEn.setImage(nouvIm);
        }
    }

    public ImageView getImageViewsEn(){
        return imageViewsEn;
    }

    public void creerVuePourEnnemi(Ennemi monstre) {
        ImageView imageViewsEn = new ImageView();
        imageViewsEn.setFitHeight(35);
        imageViewsEn.setFitWidth(32);

        System.out.println(monstre.getNom());

        Image texture = imageEn.get(monstre.getNom());
        if (texture != null) {
            imageViewsEn.setImage(texture);
        }

        imageViewsEn.layoutXProperty().bind(monstre.getXProp());
        imageViewsEn.layoutYProperty().bind(monstre.getYProp());

        this.paneEntitee.getChildren().add(imageViewsEn);
    }
}
