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
    private int directionEsquive, dureeEsquive, temps=0;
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
    private DoubleBinding distanceBind;

    public EnMouvement(double x, double y, Jeu partie, int vie, int degats, String nom, double vitesse, int prime){
        super(x, y, partie, vie, degats, nom, prime);
        this.vitesse= vitesse;
        initBFS(x, y); //methode pour a leger le constructeur
        initBindings();
    }

    //initialise les variables utile a BFS
    private void initBFS(double x, double y){
        int colonne= (int)(x/partie.getCarte().getTailleTuile());
        int ligne= (int)(y/partie.getCarte().getTailleTuile());

        source= partie.getCarte().getCaseAlgo(colonne, ligne);//source = point d'apparition
        //faire un if avec squelette idRecherche different
        cible = partie.getCarte().trouverTuile(100);//cible = case id 100

        bfs= new Bfs(partie.getCarte(), source);
        chemin= bfs.cheminVersSource(cible);
        if(chemin==null || chemin.isEmpty()){
            System.out.println("Chemin introuvable pour l'ennemi à " + x + ", " + y);
            positionActuelle= 0;
        }else{
            positionActuelle= chemin.size()-1;
        }
    }

    //initialisation des bind pour le deplacment
    private void initBindings(){
        cibleXProp= new SimpleDoubleProperty();
        cibleYProp= new SimpleDoubleProperty();

        DoubleBinding dxBind= cibleXProp.subtract(getXProp());
        DoubleBinding dyBind= cibleYProp.subtract(getYProp());
        distanceBind = Bindings.createDoubleBinding(
                ()->Math.hypot(dxBind.get(), dyBind.get()),
                dxBind, dyBind
        );
    }

    //appel toute les methodes utile au depalcement avec le BFS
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

    //chemin trouver depuis la case d'apparaition jusqu'a la case cible
    private boolean cheminTermine(){
        return chemin==null || chemin.isEmpty() || positionActuelle <= 0;//return true ou false pour savoir si peuvent avancer
    }

    //donne les coordonées de la prochaine position pour le deplacement de l'ennemi
    private void mettreAJourCible(){
        Case prochaine= chemin.get(positionActuelle-1);
        cibleXProp.set(prochaine.getColonne()*partie.getCarte().getTailleTuile());
        cibleYProp.set(prochaine.getLigne()*partie.getCarte().getTailleTuile());
    }

    //
    private boolean estArriveSurCase(){
        return distanceBind.get()<0.5;
    }

    private void passerCaseSuivante(){
        getXProp().set(cibleXProp.get());
        getYProp().set(cibleYProp.get());
        positionActuelle--;
    }

    private void deplacer(){
        double distance= distanceBind.get();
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

    // Attaque de l'ennemie (spécifiquement à barricade)
    public void attaque(){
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

    public double getVitesse(){
        return vitesse;
    }

    public abstract void mouvementAutoVersObjctif();
}