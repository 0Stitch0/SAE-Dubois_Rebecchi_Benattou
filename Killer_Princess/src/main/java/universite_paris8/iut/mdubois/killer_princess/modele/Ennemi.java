package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;

import java.util.ArrayList;

import static java.lang.reflect.Array.set;

public class Ennemi extends Entite {

    private Jeu partie;
    private boolean esquive;
    private Piege piegeCible;
    private int directionEsquive, dureeEsquive;
    private Carte carte;
    private int deplX = -1; //va vers la droite sinon -1 pour aller vers la gauche
    private int deplY = 0; //pour aller en haut ou en bas
    private int temps;
    private IntegerProperty vie;

    // BFS
    private Bfs bfs;
    private Case source;
    private Case cible;
    private ArrayList<Case> chemin;
    private int positionActuelle;

    public Ennemi(double x, double y, double vitesse, Jeu partie, int vie, int degats, String nom, int prime) {
        super(x, y, vitesse, partie, 50, degats, nom, prime);
        this.partie = partie;
        esquive = false;
        this.carte = partie.getCarte();
        this.vie = new SimpleIntegerProperty(vie);
        //bfs
        // Case de départ = position pixel de l'ennemi convertie en case
        int colonne = (int)(x / carte.getTailleTuile());
        int ligne   = (int)(y / carte.getTailleTuile());
        source = carte.getCaseAlgo(colonne, ligne);

        // Case cible = la tuile spéciale id 100 dans ta carte
        cible = carte.trouverTuile(100);

        // Lance le BFS depuis la source
        bfs = new Bfs(carte, source);

        // Récupère le chemin de la cible jusqu'à la source
        chemin = bfs.cheminVersSource(cible);

        // On part de la fin de la liste (= source) vers le début (= cible)
       // positionActuelle = chemin.size() - 1;
        if (chemin == null || chemin.isEmpty()) {
            System.out.println("Chemin introuvable pour l'ennemi à " + x + ", " + y);
            positionActuelle = 0;
        } else {
            positionActuelle = chemin.size() - 1;
        }
    }

    public void mouvementAutoVersObjctif() {
//        deplX = -1;
//        deplY = 0;
//        super.deplacmentAutoEntit(deplX, deplY);
        mouvementBFS();
    }

    private void mouvementBFS() {
        if (chemin == null || chemin.isEmpty() || positionActuelle <= 0) return;

        Case prochaine = chemin.get(positionActuelle - 1);

        double cibleX = prochaine.getColonne() * carte.getTailleTuile();
        double cibleY = prochaine.getLigne()   * carte.getTailleTuile();

        double dx = cibleX - getX();
        double dy = cibleY - getY();

        // Si l'ennemi est arrivé sur la case, on snap et on passe à la suivante
        if (Math.abs(dx) < getVitesse() * 2 && Math.abs(dy) < getVitesse() * 2) {
            // On force la position exacte sur la case
            getXProp().set(cibleX);
            getYProp().set(cibleY);
            positionActuelle--;
            return;
        }

        // Normalise la direction
        double distance = Math.sqrt(dx * dx + dy * dy);
        double dirX = dx / distance;
        double dirY = dy / distance;

        // Déplace sans passer par colisionDetect
        getXProp().set(getX() + dirX * getVitesse());
        getYProp().set(getY() + dirY * getVitesse());
    }

    public void setPdv(int pdv) {
        this.vie.set(pdv);
    }

    public IntegerProperty pdvProperty() {
        return vie;
    }

    public int getVie() {
        return vie.get();
    }

//    public int getDegats(){
//        return degats;
//    }

//    public String getNom() {
//        return this.nom;
//    }

}