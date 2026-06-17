package universite_paris8.iut.mdubois.killer_princess.modele;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableMap;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.util.Duration;

import java.util.ArrayList;
import static java.lang.reflect.Array.set;

public abstract class Ennemi extends Entite {

    private Jeu partie;
    private boolean esquive;
    private BooleanProperty attaque;
    private Piege piegeCible;
    private int directionEsquive, dureeEsquive;
    private Carte carte;
    private int deplX = -1; //va vers la droite sinon -1 pour aller vers la gauche
    private int deplY = 0; //pour aller en haut ou en bas
    private int temps;
    private IntegerProperty vie;
    private final ObservableMap<Object, Object> properties = FXCollections.observableHashMap();
    public final ObservableMap<Object, Object> getProperties() {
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

    public Ennemi(double x, double y, double vitesse, Jeu partie, int vie, int degats, String nom, int prime) {
        super(x, y, vitesse, partie.getCarte(), partie, 50, degats, nom, prime);
        this.partie= partie;
        esquive= false;
        this.carte= partie.getCarte();
        this.vie= new SimpleIntegerProperty(vie);
        initBFS(x, y); //methode pour a leger le constructeur
        initBindings();
    }

    private void initBFS(double x, double y) {
        int colonne= (int)(x/carte.getTailleTuile());
        int ligne= (int)(y/carte.getTailleTuile());

        source= carte.getCaseAlgo(colonne, ligne);
        cible= carte.trouverTuile(100);
        bfs= new Bfs(carte, source);
        chemin= bfs.cheminVersSource(cible);
        if(chemin==null || chemin.isEmpty()){
            System.out.println("Chemin introuvable pour l'ennemi à " + x + ", " + y);
            positionActuelle= 0;
        }else{
            positionActuelle= chemin.size()-1;
        }
    }

    private void initBindings() {
        cibleXProp= new SimpleDoubleProperty();
        cibleYProp= new SimpleDoubleProperty();

        DoubleBinding dxBind= cibleXProp.subtract(getXProp());
        DoubleBinding dyBind= cibleYProp.subtract(getYProp());
        distanceBinding= Bindings.createDoubleBinding( ()->Math.hypot(dxBind.get(), dyBind.get()),
                dxBind, dyBind
        );
    }

    public void mouvementAutoVersObjctif() {
//      deplX= -1;
//      deplY= 0;
//      super.deplacmentAutoEntit(deplX, deplY);
        if(this instanceof Invincible){
            mouvementDijkstra();
        }
        else{
            mouvementBFS();
        }
    }

    private void mouvementBFS() {
        if(cheminTermine())return;
        mettreAJourCible();
        if(estArriveSurCase()){
            passerCaseSuivante();
            return;
        }
       // attaque(); trouver ou le mettre pour qu'il attaque les defences
        deplacer();
    }

    private void mouvementDijkstra(){

    }


    private boolean cheminTermine() {
        return chemin==null || chemin.isEmpty() || positionActuelle <= 0;//return true ou false pour savoir si peuvent avancer
    }

    private void mettreAJourCible() {
        Case prochaine= chemin.get(positionActuelle-1);
        cibleXProp.set(prochaine.getColonne()*carte.getTailleTuile());
        cibleYProp.set(prochaine.getLigne()*carte.getTailleTuile());
    }

    private boolean estArriveSurCase() {
        return distanceBinding.get()<0.5;
    }

    private void passerCaseSuivante() {
        getXProp().set(cibleXProp.get());
        getYProp().set(cibleYProp.get());
        positionActuelle--;
    }

    private void deplacer() {
        double distance= distanceBinding.get();
        double deplacement= Math.min(getVitesse(), distance);
        double nextX= calculerNextX(distance, deplacement);
        double nextY= calculerNextY(distance, deplacement);
        deplacerX(nextX);
        deplacerY(nextY);
    }

    private double calculerNextX(double distance, double deplacement) {
        return getX()+(cibleXProp.get()-getX())/distance*deplacement;
    }

    private double calculerNextY(double distance, double deplacement) {
        return getY()+(cibleYProp.get()-getY())/distance*deplacement;
    }

    private void deplacerX(double nextX) {
        if (!carte.estObstacle(nextX, getY(),32,32)) {
            getXProp().set(nextX);
        }
    }

    private void deplacerY(double nextY) {
        if (!carte.estObstacle(getX(), nextY,32,32)) {
            getYProp().set(nextY);
        }
    }

    public void setPdv(int pdv){
        this.vie.set(pdv);
    }

    public IntegerProperty pdvProperty(){
        return vie;
    }

    public int getVie(){
        return vie.get();
    }

    public boolean estMort(){
        return this.vie.get()<=0;
    }

    public void enleverPdv(int degats){
        if(degats>0){
            this.vie.set(this.vie.get()-degats);
        }else{
            System.out.println("valeur invalide");
        }
    }

  // abstract public attaqueSpeen();
}
