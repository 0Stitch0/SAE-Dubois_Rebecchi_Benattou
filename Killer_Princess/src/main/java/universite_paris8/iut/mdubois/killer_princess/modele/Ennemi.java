package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableMap;

public class Ennemi extends Entite {
    private Jeu partie;
    private boolean esquive;
    private BooleanProperty attaque;
    private Piege piegeCible;
    private int directionEsquive, dureeEsquive;
    private Carte carteEn;
    private double deplX = -0.1; //va vers la droite sinon -1 pour aller vers la gauche
    private double deplY = 0; //pour aller en haut ou en bas
    private int temps = 0;
    private IntegerProperty pdv;
    private int vie;
    private int degats;
    private String nom;
    private int prime;
    private final ObservableMap<Object, Object> properties = FXCollections.observableHashMap();
    public final ObservableMap<Object, Object> getProperties() {
        return this.properties;
    }

    public Ennemi(double x, double y, double vitesse, Jeu partie, int vie, int degats, String nom, int prime) {
        super(x, y, partie.getCarte(), vitesse);
        this.partie = partie;
        this.carteEn = partie.getCarte();
        esquive=false;
        this.pdv = new SimpleIntegerProperty(vie);
        this.degats = degats;
        this.nom = nom;
        this.prime = prime;
        this.vie = vie;
        this.attaque = new SimpleBooleanProperty(false);
    }

    public int getDegats(){
        return degats;
    }

    public String getNom() {
        return this.nom;
    }

    public IntegerProperty pdvProperty() {
        return this.pdv;
    }

    public int getVie(){
        return vie;
    }

    public void enleverPdv(int degats){
        if (degats>0) {
            this.pdv.set(this.pdv.get() - degats);
        } else {
            System.out.println("valeur invalide");
        }
    }

    public void mouvementAutoVersObjctif() {
        deplX = -0.05;
        deplY = 0;

        if (esquive) {
            deplY = directionEsquive;
            // si pa sd'obstacle devant avance tout droit
            double cheminDroit = getX() + (deplX * getVitesse());
            if (!carteEn.estObstacle(cheminDroit, getY(), 30, 40)) {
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

        super.deplacement(deplX, deplY);
    }

    private void gererCollision(){
        double nextX = getX() + (deplX * getVitesse());
        double nextY = getY() + (deplY * getVitesse());

        int col = (int) (nextX/32);
        int lig = (int) (nextY/32);

        if (carteEn.estObstacle(nextX, nextY, 30, 40)) {
            declencherEsquive();
        }
        for (Piege piege: partie.getListePieges()) {
            if (piege.getX() == col && piege.getY() == lig) {
                piegeCible = piege;
                attaque.set(true);
            }
        }
    }

    public void declencherEsquive(){
        if (!esquive) {
            esquive = true;
            dureeEsquive = 18;
            directionEsquive = (Math.random() < 0.5) ? 1 : -1;
        }
    }

    // Attaque de l'ennemie (spécifiquement à barricade)
    public void attaque() {
        deplX = 0;
        deplY = 0;

        if (piegeCible instanceof BarricadeBois) {
            BarricadeBois barricade = (BarricadeBois) piegeCible;
            if (temps == 60){
                System.out.println("Attaque du chevalier");
                barricade.pdvPerdus(5);
                enleverPointDeVie(barricade.getDegat());
                System.out.println("Barricade blesse ennemie");
                System.out.println(this.pdvProperty());
                System.out.println(((BarricadeBois) piegeCible).getPdvProperty());
                temps = 0;
            }
            else
                temps += 1;
            if (barricade.getPdvProperty().get() <= 0) {
                //partie.getListePieges().remove(barricade);
                System.out.println("Barricade détruite");
                attaque.set(false);
            }
        }

    }

    // l'ennemie perd des points de vie
    public void enleverPointDeVie(int degat){
        int nouvelleVie = this.pdv.get() - degat;

        this.pdv.set(nouvelleVie);
    }

    public boolean estMort(){
        return this.pdv.get()<=0;
    }

    public int getPrime(){
        return this.prime;
    }


    public BooleanProperty attaqueProperty() {
        return attaque;
    }
}
/*
public class Ennemi {
    int x;
    int y;
    int pdv;

    public Ennemi(int x, int y, int pdv){
        this.x = x;
        this.y = y;
        this.pdv = pdv;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getPdv() {
        return pdv;
    }

    public void setPdv(int pdv) {
        this.pdv = pdv;
    }
}
 */