package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.BooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableMap;

public abstract class EnMouvement extends Entite {

    Jeu partie;
    private double vitesse;
    private final int minCarteX=0;
    private final int maxCarteX=1000;
    private final int minCarteY=0;
    private final int maxCarteY=1000;
    private int hautEntit= 32;
    private int largEntit= 32;
    private int deplX =-1; //va vers la droite sinon -1 pour aller vers la gauche
    private int deplY =0; //pour aller en haut ou en bas
    private boolean esquive;
    private int directionEsquive, dureeEsquive;
    private BooleanProperty attaque;
    private Piege piegeCible;
    private final ObservableMap<Object, Object> properties = FXCollections.observableHashMap();
    public final ObservableMap<Object, Object> getProperties(){
        return this.properties;
    }

    public EnMouvement(double x, double y, Jeu partie, int vie, int degats, String nom, int prime, double vitesse){
        super(x, y, partie, vie, degats, nom, prime);
        this.vitesse= vitesse;
    }

    public void deplacement(double deplaX, double deplaY){
        double nextPosiX=getX()+vitesse*deplaX;
        double nextPosiY=getY()+vitesse*deplaY;
        System.out.println("tentative deplacement : " + nextPosiX + ", " + nextPosiY);
        //en X
        if( nextPosiX < minCarteX){
            nextPosiX=minCarteX;
        }
        else if(nextPosiX+largEntit > maxCarteX){
            nextPosiX= maxCarteX-largEntit;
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

    public void deplacmentAutoEntit(int deplX, int deplY) {
        if (esquive) {
            deplY = directionEsquive;
            double cheminDroit = getX() + (deplX * getVitesse());
            if (!partie.getCarte().estObstacle(cheminDroit, getY(), 30, 40)) {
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

    public void declencherEsquive(){
        if (!esquive) {
            esquive= true;
            dureeEsquive= 18;
            directionEsquive= (Math.random()<0.5)?1: -1;
        }
    }

    private void gererCollision(){
        double nextX= getX()+(deplX*getVitesse());
        double nextY= getY()+(deplY*getVitesse());
        int col= (int) (nextX/32);
        int lig= (int) (nextY/32);

        if (partie.getCarte().estObstacle(nextX, nextY, 32, 32)) {
            declencherEsquive();
        }
        for(Piege piege: partie.getListePieges()){
            if(piege.getX()==col && piege.getY()==lig){
                piegeCible= piege;
                attaque.set(true);
            }
        }
    }

    public double getVitesse(){
        return vitesse;
    }


    public abstract void mouvementAutoVersObjctif();

}
