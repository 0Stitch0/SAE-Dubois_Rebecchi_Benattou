package universite_paris8.iut.mdubois.killer_princess.vue;


import javafx.scene.image.Image;
import javafx.scene.layout.TilePane;
import universite_paris8.iut.mdubois.killer_princess.modele.Map;

import java.net.URL;
import java.util.HashMap;

public class VueMap {
    private HashMap<Integer, Image> tileImage;
    private Map map;

    public VueMap(TilePane panneauTuile, Map map){
        tileImage = new HashMap<>();
        this.map = map;
    }

    public Image creerImage(String chemin){
        URL urlIm= getClass().getResource(chemin);
        if(urlIm == null){
            System.out.println("Image non trouvée: "+chemin);
            return null;
        }
        return new Image(urlIm.toString());
    }

    public void ajoutTuile(int id, String chemin){
        Image image = creerImage(chemin);
        if(image != null){
            tileImage.put(id, image);
        }
    }

    public void initialaseTile(){
        ajoutTuile(1,"/Tile/fer.png");
        ajoutTuile(1,"/Tile/chemin.png");
        ajoutTuile(3,"/Tile/herbe.png");
    }
}
