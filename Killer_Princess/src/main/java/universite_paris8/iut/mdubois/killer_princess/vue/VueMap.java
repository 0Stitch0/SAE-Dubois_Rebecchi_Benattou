package universite_paris8.iut.mdubois.killer_princess.vue;


import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.TilePane;
import universite_paris8.iut.mdubois.killer_princess.modele.Map;
import java.net.URL;
import java.util.HashMap;

public class VueMap {
    private HashMap<Integer, Image> tileImage;
    private Map map;
    @FXML
    private TilePane panneauTuile;
    private ImageView[][] imageViewsTiles;;

    public VueMap(TilePane panneauTuile, Map map){
        tileImage = new HashMap<>();
        this.map = map;
        this.panneauTuile = panneauTuile;
        this.panneauTuile.setPrefTileWidth(32);
        this.panneauTuile.setPrefTileHeight(32);
        this.panneauTuile.setPrefColumns(map.getColonne()); // ← ajoute ici
        this.imageViewsTiles = new ImageView[map.getLigne()][map.getColonne()];
        initialaseTuile();
        affichage();
    }

    public void ajoutTuile(int id, String chemin){
        Image image = creerImage(chemin);
        if(image != null){
            tileImage.put(id, image);
        }
    }

    public Image creerImage(String chemin){
        URL urlIm= getClass().getResource(chemin);
        if(urlIm == null){
            System.out.println("Image non trouvée: "+chemin);
            return null;
        }
        return new Image(urlIm.toString());
    }
    //tile qui sont entre 10 et 19 compris = sol (10=fer, 11=sable, 12=herbe, ...)
    //tile entre 20 et 29 compris = obstacle (20=arbe, 21=buisson, ...)
    //tile entre 30 et 39 compris = piege (30= trappe, 31=magma, ...)

    public void initialaseTuile(){
        ajoutTuile(10,"/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png");
        ajoutTuile(11,"/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        ajoutTuile(12,"/universite_paris8/iut/mdubois/killer_princess/Tile/herbes.png");
        ajoutTuile(20,"/universite_paris8/iut/mdubois/killer_princess/Obstacle/arbre.png");
    }

    public void affichage(){
        panneauTuile.getChildren().clear();
        for (int i = 0; i < map.getLigne(); i++) {
            for (int j = 0; j < map.getColonne(); j++) {
                int tileId = map.getCase(i, j);
                Image image = tileImage.get(tileId);
                if (image != null) {
                    ImageView imageView = new ImageView(image);
                    imageView.setFitHeight(32);
                    imageView.setFitWidth(32);
                    imageViewsTiles[i][j] = imageView;
                    panneauTuile.getChildren().add(imageView);
                } else {
                    System.out.println("ID de tile inconnu: " + tileId + " à la position [" + i + ", " + j + "]");
                }
            }
        }
    }
}
