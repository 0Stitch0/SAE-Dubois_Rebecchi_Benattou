package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.geometry.Rectangle2D;
import java.util.ArrayList;

public class Carte {

    private int tailleTuile, id;
    private Rectangle2D hitBoxRect;
    private ArrayList<Rectangle2D> listHitBox;
    private ArrayList<Rectangle2D> listPiegeHitBox;

    public Carte(){
        tailleTuile= 32;
        listHitBox = new ArrayList<>();
        listPiegeHitBox = new ArrayList<>();
        creeHitbox();
    }

    private static int[][] carte ={
            {10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 12, 12, 20, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 21, 21, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 20, 12, 12, 12, 12, 12, 12, 21, 20, 21, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 20, 12, 12, 12, 12, 12, 12, 21, 13, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 20, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 20, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 12, 12, 12, 12, 12, 12, 12, 20, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 20, 12, 21, 12, 12, 12, 12, 12, 20, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 20, 20, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 20, 12, 20, 20, 12, 12, 12, 12, 12, 12, 20, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 13, 13, 13, 20, 12, 12, 12, 12, 12, 12, 20, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 13, 13, 13, 13, 20, 21, 12, 12, 12, 12, 12, 20, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 13, 13, 13, 20, 21, 12, 12, 12, 12, 12, 12, 12, 12, 21, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 13, 12, 13, 13, 20, 21, 12, 12, 12, 12, 12, 12, 12, 12, 20, 21, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 13, 20, 12, 12, 12, 12, 12, 12, 12, 12, 12, 20, 12, 12, 12, 20, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 20, 12, 12, 12, 12, 12, 12, 21, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 21, 12, 12, 12, 12, 12, 12, 12, 12, 21, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 20, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 21, 12, 12, 12, 12, 12, 12, 12, 12, 12},
            {10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 20, 12, 12, 12, 12, 12, 12, 12, 12},
    };

    //tile qui sont entre 10 et 19 compris = sol (10=fer, 11=sable, 12=herbe, ...)
    //tile entre 20 et 29 compris = obstacle (20=arbe, 21=buisson, 22=eau?...)
    //tile entre 30 et 39 compris = piege (30= trappe, 31=magma, ...)

    //hitbox des tile entre >=20 et <=29, des "boites" pour les collisions
    public void creeHitbox(){
        for(int i=0; i<carte.length; i++){
            for(int j=0; j< carte[i].length; j++){
                int x= j*tailleTuile;//j=colonne donc colonne=x
                int y= i*tailleTuile;//i=ligne donc ligne=y
                hitBoxRect = new Rectangle2D(x, y, tailleTuile, tailleTuile);
                if(carte[i][j]>19 && carte[i][j]<30){
                    listHitBox.add(hitBoxRect);
                }
                else if(carte[i][j]>9 && carte[i][j]<20){
                    listPiegeHitBox.add(hitBoxRect);
                }
            }
        }
    }
//dit quel tuiles est un obstacle pour la colision
    public boolean estObstacle(double entiteX, double entiteY, int largeur, int hauteur) {
        // Les coins de la hiybox de l'entite
        int[] cointX = {(int) entiteX, (int)(entiteX + largeur - 1)};
        int[] cointY = {(int) entiteY, (int)(entiteY + hauteur - 1)};

        for (int cx : cointX) {
            for (int cy : cointY) {
                int col = cx/tailleTuile; // x = colonne (j)
                int lig = cy/tailleTuile; // y = ligne (i)
                if (lig>=0 && lig<carte.length && col>=0 && col<carte[0].length) {
                    int id = carte[lig][col];
                    if (id>=20 && id<30) {
                        return true; //dit que y a colision
                    }
                }
            }
        }
        return false;
    }

    public int[][] getCarte() {
        return carte;
    }

    public int getTailleTuile(){
        return tailleTuile;
    }

    public  int getColonne(){
        return carte[0].length;
    }

    public int getLigne(){
        return carte.length;
    }

    public Rectangle2D getHitBoxRect(){
        return hitBoxRect;
    }

    public ArrayList<Rectangle2D> getListHitBox(){
        return listHitBox;
    }

    public ArrayList<Rectangle2D> getListPiegeHitBox(){
        return listPiegeHitBox;
    }

    public int getCase(int x, int y){
        if (x >= 0 && x < carte.length && y >= 0 && y < carte[0].length){
            return carte[x][y];
        }
        return 0;
    }

    public int getLigneId(int id){
        for(int i = 0; i < carte.length; i++){
            for(int j = 0; j < carte[0].length ; j++){
                if (carte[i][j] == id) {
                    return i;
                }
            }
        }
        return -1;
    }

    public int getColId(int id){
        for(int i = 0; i < carte.length; i++){
            for(int j = 0; j < carte[0].length ; j++){
                if (carte[i][j] == id) {
                    return j;
                }
            }
        }
        return -1;
    }

    public boolean peutPoserPiege(double pixelX, double pixelY) {
        //Convertit les pixels en index de case (ligne/colonne)
        int col = (int) (pixelX / tailleTuile);
        int lig = (int) (pixelY / tailleTuile);

        //on vérifie qu'on ne clique pas en dehors des limites de la carte
        if (lig >= 0 && lig < carte.length && col >= 0 && col < carte[0].length) {
            int idTuile = carte[lig][col];

            //UNIQUEMENT sur l'herbe
            return idTuile == 12;
        }
        return false; // Hors de la carte = interdit
    }
}
