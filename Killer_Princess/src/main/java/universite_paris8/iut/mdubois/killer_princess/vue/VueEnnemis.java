package universite_paris8.iut.mdubois.killer_princess.vue;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;

import java.net.URL;
import java.util.HashMap;

public class VueEnnemis {
    private HashMap<Integer, Image> imageEn;
    @FXML
    private Pane paneEntitee;
    private ImageView imageViewsEn;

    public VueEnnemis(Pane paneEnnemie){
        imageEn = new HashMap<>();
        this.paneEntitee= paneEntitee;
        this.imageViewsEn = new ImageView();
        imageViewsEn.setFitHeight(35);
        imageViewsEn.setFitWidth(32);
        paneEnnemie.getChildren().add(imageViewsEn);
        initializeEnnemis();
        affichageEn(40); //image de base où il fait rien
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

    public void ajoutPoses(int id, String chemin){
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
        ajoutPoses(40,"/universite_paris8/iut/mdubois/killer_princess/Ennemie/chevalierTest.png");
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
}
