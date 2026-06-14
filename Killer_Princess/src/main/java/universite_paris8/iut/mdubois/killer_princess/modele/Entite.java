package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.*;

import java.util.ArrayList;

public abstract class Entite {

    private Carte carte;
    private DoubleProperty xProp; //x =  droite gauche en deplacement
    private DoubleProperty yProp; //y = haut bas en deplacement
    private BooleanProperty attaque;
    private int vie, degats, prime;
    private IntegerProperty pdv;
    private String nom;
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
    private Piege piegeCible;
    private int directionEsquive, dureeEsquive;



    //mettre pointdevie
    public Entite(double x, double y, double vitesse, Jeu partie, int vie, int degats, String nom, int prime) {
        xProp= new SimpleDoubleProperty(x);//quand initial = point depart
        yProp=new SimpleDoubleProperty(y);
        this.carte=carte;
        this.vitesse=vitesse;
        this.partie=partie;
        this.vie = vie;
        this.degats = degats;
        this.nom = nom;
        this.prime = prime;
        this.attaque = new SimpleBooleanProperty(false);
    }
    // mouvement hitboxObst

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
        if (attaque.get()){
            attaque();
        }
        deplacement(deplX, deplY);
    }


    //  Attaque de l'ennemie (spécifiquement à barricade)
    public void attaque() {
        deplX = 0;
        deplY = 0;

        if (piegeCible instanceof BarricadeBois) {
            BarricadeBois barricade = (BarricadeBois) piegeCible;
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
                attaque.set(true);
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