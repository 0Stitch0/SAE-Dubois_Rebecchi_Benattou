package universite_paris8.iut.mdubois.killer_princess.vue;


import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.TilePane;
import universite_paris8.iut.mdubois.killer_princess.modele.Carte;
import java.net.URL;
import java.util.HashMap;

public class VueCarte {
    private HashMap<Integer, Image> tileImage;
    private Carte map;
    @FXML
    private TilePane panneauTuile;
    private ImageView[][] imageViewsTiles;;

    public VueCarte(TilePane panneauTuile, Carte map){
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
//tile de sol sont entre 10 et 19 compris (10=fer, 12=sable, 13=herbe, ...)
//tile obstacle sont entre 20 et 29 compris (20=arbre, 21=buisson, 22=butteDeTerre, ...)
//tile piege sont entre 30 et 39 comrpis (30=trape, 31=magma, ...)
    public void initialaseTuile(){
        ajoutTuile(10,"/universite_paris8/iut/mdubois/killer_princess/Tile/fer.png");
        ajoutTuile(12,"/universite_paris8/iut/mdubois/killer_princess/Tile/sable.png");
        ajoutTuile(13,"/universite_paris8/iut/mdubois/killer_princess/Tile/herbes.png");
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
