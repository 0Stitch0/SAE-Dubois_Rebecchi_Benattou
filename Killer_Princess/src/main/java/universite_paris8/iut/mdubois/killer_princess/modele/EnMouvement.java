package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableMap;

import java.util.ArrayList;

public abstract class EnMouvement extends Entite {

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
    //bfs
    private Bfs bfs;
    private Case source;
    private Case cible;
    private ArrayList<Case> chemin;
    private int positionActuelle;
    //bindings
    private DoubleProperty cibleXProp;
    private DoubleProperty cibleYProp;
    private DoubleBinding distanceBinding;

    public EnMouvement(double x, double y, Jeu partie, int vie, int degats, String nom, double vitesse, int prime){
        super(x, y, partie, vie, degats, nom, prime);
        this.vitesse= vitesse;
        initBFS(x, y); //methode pour a leger le constructeur
        initBindings();
    }

    //initialise les
    private void initBFS(double x, double y){
        int colonne= (int)(x/partie.getCarte().getTailleTuile());
        int ligne= (int)(y/partie.getCarte().getTailleTuile());

        source= partie.getCarte().getCaseAlgo(colonne, ligne);
        cible= partie.getCarte().trouverTuile(100);
        bfs= new Bfs(partie.getCarte(), source);
        chemin= bfs.cheminVersSource(cible);
        if(chemin==null || chemin.isEmpty()){
            System.out.println("Chemin introuvable pour l'ennemi à " + x + ", " + y);
            positionActuelle= 0;
        }else{
            positionActuelle= chemin.size()-1;
        }
    }

    private void initBindings(){
        cibleXProp= new SimpleDoubleProperty();
        cibleYProp= new SimpleDoubleProperty();

        DoubleBinding dxBind= cibleXProp.subtract(getXProp());
        DoubleBinding dyBind= cibleYProp.subtract(getYProp());
        distanceBinding= Bindings.createDoubleBinding(
                ()->Math.hypot(dxBind.get(), dyBind.get()),
                dxBind, dyBind
        );
    }

    public void mouvementBFS(){
        if(cheminTermine())return;
        mettreAJourCible();
        if(estArriveSurCase()){
            passerCaseSuivante();
            return;
        }
       // attaque(); trouver ou le mettre pour qu'il attaque les defences
        deplacer();
    }


    private boolean cheminTermine(){
        return chemin==null || chemin.isEmpty() || positionActuelle <= 0;//return true ou false pour savoir si peuvent avancer
    }

    private void mettreAJourCible(){
        Case prochaine= chemin.get(positionActuelle-1);
        cibleXProp.set(prochaine.getColonne()*partie.getCarte().getTailleTuile());
        cibleYProp.set(prochaine.getLigne()*partie.getCarte().getTailleTuile());
    }

    private boolean estArriveSurCase(){
        return distanceBinding.get()<0.5;
    }

    private void passerCaseSuivante(){
        getXProp().set(cibleXProp.get());
        getYProp().set(cibleYProp.get());
        positionActuelle--;
    }

    private void deplacer(){
        double distance= distanceBinding.get();
        double deplacement= Math.min(getVitesse(), distance);
        double nextX= calculerNextX(distance, deplacement);
        double nextY= calculerNextY(distance, deplacement);
        deplacerX(nextX);
        deplacerY(nextY);
    }

    private double calculerNextX(double distance, double deplacement){
        return getX()+(cibleXProp.get()-getX())/distance*deplacement;
    }

    private double calculerNextY(double distance, double deplacement){
        return getY()+(cibleYProp.get()-getY())/distance*deplacement;
    }

    private void deplacerX(double nextX) {
        if (!partie.getCarte().estObstacle(nextX, getY(),32,32)){
            getXProp().set(nextX);
        }
    }

    private void deplacerY(double nextY){
        if(!partie.getCarte().estObstacle(getX(), nextY,32,32)){
            getYProp().set(nextY);
        }
    }



    public double getVitesse(){
        return vitesse;
    }

    public abstract void mouvementAutoVersObjctif();

}
/*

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

 */