package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public abstract class Entite {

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

    // mouvement hitboxObst

    public void deplacment(int deplaX, int deplaY){
        int nextPosiX=getXProp().getValue()+vitesse*deplaX;
        int nextPosiY=getYProp().getValue()+vitesse*deplaY;

        if(nextPosiX < minCarteX && nextPosiY < minCarteY){
            nextPosiX=minCarteX;
            nextPosiY=minCarteY;
        }
        else if(nextPosiX + largEntit >maxCarteX && nextPosiY+hautEntit>maxCarteY){
            nextPosiX=maxCarteX-largEntit;
            nextPosiY=maxCarteY+hautEntit;
        }
    }

    public IntegerProperty getXProp(){
        return xProp;
    }

    public IntegerProperty getYProp(){
        return yProp;
    }

    public abstract void mouvementAutoVersObjctif();


}
