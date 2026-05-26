package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public abstract class Entite {

    private int x, y;
    private IntegerProperty xProp; //x =  droite gauche en deplacement
    private IntegerProperty yProp; //y = haut bas en deplacement
    private Carte carte;
    //private int ptVie;
    int vitesse; // a voir si certain vont plus vite ex rat plus rapide que soldat ??
    private int hautEntit = 40;
    private int largEntit = 30;
    private final int minCarteX=0;
    private final int maxCarteX=200;
    private final int minCarteY=0;
    private final int maxCarteY=200;

    public Entite(int x, int y, Carte carte, int vitesse){
       xProp= new SimpleIntegerProperty(x);//quand initial = point depart
       yProp=new SimpleIntegerProperty(y);
       this.carte=carte;
       this.vitesse=vitesse;
    }
//manque un metre a jour?? je penses pas vue que y a la loop animation
    // mouvement hitboxObst

    public void deplacement(int deplaX, int deplaY){
        int nextPosiX=getX()+vitesse*deplaX;
        int nextPosiY=getY()+vitesse*deplaY;
        //en X
        if( nextPosiX < minCarteX){
            nextPosiX=minCarteX;
        }
        else if(nextPosiX + largEntit >maxCarteX){
            nextPosiX=maxCarteX-largEntit;
        }
        //en Y
        if(nextPosiY < minCarteY){
            nextPosiY=minCarteY;
        }
        else if( nextPosiY+hautEntit>maxCarteY){
            nextPosiY=maxCarteY+hautEntit;
        }
        xProp.set(nextPosiX);
        yProp.set(nextPosiY);
    }
    public int getX(){
        return getXProp().getValue();
    }

    public int getY(){
        return getYProp().getValue();
    }

    public IntegerProperty getXProp(){
        return xProp;
    }

//    public IntegerProperty setXProp(int xProp){
//        this.xProp=xProp;
//    }

    public IntegerProperty getYProp(){
        return yProp;
    }

//    public IntegerProperty setYProp(int yProp){
//        this.yProp=yProp;
//    }

    public abstract void mouvementAutoVersObjctif();

}
