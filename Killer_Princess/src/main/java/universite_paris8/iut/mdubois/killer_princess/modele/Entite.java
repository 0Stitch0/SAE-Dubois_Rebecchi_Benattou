package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;

import java.util.ArrayList;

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
    private int deplX =-1; //va vers la droite sinon -1 pour aller vers la gauche
    private int deplY =0; //pour aller en haut ou en bas
    private int temps = 0;
    private Jeu partie;
    private boolean esquive;
    private boolean attaque;
    private Piege piegeCible;
    private int directionEsquive, dureeEsquive;


    //mettre pointdevie
    public Entite(double x, double y, Carte carte, double vitesse, Jeu partie){
        xProp= new SimpleDoubleProperty(x);//quand initial = point depart
        yProp=new SimpleDoubleProperty(y);
        this.carte=carte;
        this.vitesse=vitesse;
        this.partie=partie;
    }

    public void deplacement(double deplaX, double deplaY){
        double nextPosiX=getX()+vitesse*deplaX;
        double nextPosiY=getY()+vitesse*deplaY;
        System.out.println("tentative deplacement : " + nextPosiX + ", " + nextPosiY);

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
        colisionDetect(nextPosiX, nextPosiY);
    }

    public void colisionDetect(double nextPosiX, double nextPosiY){
        boolean collisionY = false;
        boolean collisionX = false;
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

    public void deplacmentAutoEntit(int deplX, int deplY) {
        if (esquive) {
            deplY = directionEsquive;
            double cheminDroit = getX() + (deplX * getVitesse());
            if (!carte.estObstacle(cheminDroit, getY(), 30, 40)) {
                esquive = false;
                deplY = 0;
            }
            // secu si reste bloque y a un timer
            dureeEsquive--;
            if (dureeEsquive <= 0) {
                esquive = false;
                deplY = 0;
            }
        }
        else {
            gererCollision();
        }
//        if (attaque){
//            attaque();
//        }
        deplacement(deplX, deplY);
    }

    private void gererCollision(){
        double nextX= getX()+(deplX*getVitesse());
        double nextY= getY()+(deplY*getVitesse());
        int col= (int) (nextX/32);
        int lig= (int) (nextY/32);

        if (carte.estObstacle(nextX, nextY, 25, 40)) {
            declencherEsquive();
        }
        for (Piege piege: partie.getListePieges()) {
            if (piege.getX()==col && piege.getY()==lig) {
                piegeCible= piege;
                attaque= true;
            }
        }
    }

    public void declencherEsquive(){
        if (!esquive) {
            esquive= true;
            dureeEsquive= 18;
            directionEsquive= (Math.random()<0.5)?1: -1;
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

    public double getVitesse(){
        return vitesse;
    }

    public abstract void mouvementAutoVersObjctif();

}