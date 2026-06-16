package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.*;

import java.util.ArrayList;

public class Entite {

    Jeu partie;
    private DoubleProperty xProp; //x =  droite gauche en deplacement
    private DoubleProperty yProp; //y = haut bas en deplacement
    private BooleanProperty attaque;
    private IntegerProperty pdv;
    private String nom;
    private Piege piegeCible;
    private int vie, degats, prime;
    private double vitesse; // a voir si certain vont plus vite ex rat plus rapide que soldat ??
    private int hautEntit = 32;
    private int largEntit = 32;
    private int temps = 0;

    //mettre pointdevie
    public Entite(double x, double y, Jeu partie, int vie, int degats, String nom, int prime) {
        xProp= new SimpleDoubleProperty(x);//quand initial = point depart
        yProp=new SimpleDoubleProperty(y);
        this.partie=partie;
        this.vie = vie;
        this.degats = degats;
        this.nom = nom;
        this.prime = prime;
        this.attaque = new SimpleBooleanProperty(false);
    }

    public void colisionDetect(double nextPosiX, double nextPosiY){
        boolean collisionY = false;
        boolean collisionX = false;
        // collision obstacle : tester X et Y séparément
        if(partie.getCarte().estObstacle(nextPosiX, getY(), largEntit, hautEntit)){
            collisionX = true;
        }
        if(partie.getCarte().estObstacle(getX(), nextPosiY, largEntit, hautEntit)){
            collisionY = true;
        }
        if(!collisionX){
            xProp.set(nextPosiX);
        }
        if(!collisionY){
            yProp.set(nextPosiY);
        }
    }

    // Attaque de l'ennemie (spécifiquement à barricade)
    public void attaque() {
         int deplX= 0;
         int deplY= 0;

        if (piegeCible instanceof BarricadeBois) {
            BarricadeBois barricade = (BarricadeBois)piegeCible;
            if (temps == 60){
                System.out.println("Attaque du chevalier");
                barricade.pdvPerdus(5);
                enleviePointDeVie(barricade.getDegat());
                System.out.println("Barricade blesse ennemie");
                temps = 0;
            }
            else
                temps += 1;
            if (barricade.getVie() <= 0) {
                partie.getListePieges().remove(barricade);
                System.out.println("Barricade détruite");
                attaque.set(true);
            }
        }

    }
    // l'ennemie perd des points de vie
    public void enleviePointDeVie(int degat){
        vie = vie - degat;
    }

    public BooleanProperty attaqueProperty() {
        return attaque;
    }

    public void setX(double x){
        xProp.set(x);
    }

    public void setY(double y){
        yProp.set(y);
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

    public String getNom() {
        return this.nom;
    }

    public int getPrime(){
        return this.prime;
    }

    public IntegerProperty pdvProperty() {
        return this.pdv;
    }

    public int getVie(){
        return vie;
    }

    public int getDegats(){
        return degats;
    }

    public double getVitesse(){
        return vitesse;
    }
}