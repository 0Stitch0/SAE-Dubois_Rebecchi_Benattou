package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public abstract class Entite {

    private double x, y;
    private DoubleProperty xProp; //x =  droite gauche en deplacement
    private DoubleProperty yProp; //y = haut bas en deplacement
    private Carte carte;
    //private int ptVie;
    private double vitesse; // a voir si certain vont plus vite ex rat plus rapide que soldat ??
    private int hautEntit = 40;
    private int largEntit = 30;
    private final int minCarteX=0;
    private final int maxCarteX=200;
    private final int minCarteY=0;
    private final int maxCarteY=200;

    public Entite(double x, double y, Carte carte, double vitesse){
       xProp= new SimpleDoubleProperty(x);//quand initial = point depart
       yProp=new SimpleDoubleProperty(y);
       this.carte=carte;
       this.vitesse=vitesse;
    }
//manque un metre a jour?? je penses pas vue que y a la loop animation
    // mouvement hitboxObst

    public void deplacement(double deplaX, double deplaY){
        double nextPosiX=getX()+vitesse*deplaX;
        double nextPosiY=getY()+vitesse*deplaY;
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
    public double getX(){
        return getXProp().getValue();
    }

    public double getY(){
        return getYProp().getValue();
    }

    public DoubleProperty getXProp(){
        return xProp;
    }

    public DoubleProperty getYProp(){
        return yProp;
    }

    public abstract void mouvementAutoVersObjctif();

}