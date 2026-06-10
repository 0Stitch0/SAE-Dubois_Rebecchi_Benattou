package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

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
    private final int maxCarteX=1000;
    private final int minCarteY=0;
    private final int maxCarteY=1000;

    //mettre pointdevie
    public Entite(double x, double y, Carte carte, double vitesse){
       xProp= new SimpleDoubleProperty(x);//quand initial = point depart
       yProp=new SimpleDoubleProperty(y);
       this.carte=carte;
       this.vitesse=vitesse;
    }
    // mouvement hitboxObst

    public void deplacement(double deplaX, double deplaY){
        double nextPosiX=getX()+vitesse*deplaX;
        double nextPosiY=getY()+vitesse*deplaY;
        boolean collisionY = false;
        boolean collisionX = false;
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
        // collision obstacle : tester X et Y séparément
        if(carte.estObstacle(nextPosiX, getY(), largEntit, hautEntit)){
            collisionX = true;
        }
        if(carte.estObstacle(getX(), nextPosiY, largEntit, hautEntit)){
            collisionY = true;
        }
        if(!collisionX){
            xProp.set(nextPosiX);
        }
        if(!collisionY){
            yProp.set(nextPosiY);
        }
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

    public void setX(double x){
        xProp.set(x);
    }
    public void setY(double y){
        yProp.set(y);
    }

    public double getVitesse(){
        return vitesse;
    }

    public abstract void mouvementAutoVersObjctif();

}