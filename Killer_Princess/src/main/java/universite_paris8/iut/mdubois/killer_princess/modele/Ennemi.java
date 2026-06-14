package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public class Ennemi extends Entite {

    private Jeu partie;
    private boolean esquive;
    private boolean attaque;
    private Piege piegeCible;
    private int directionEsquive, dureeEsquive;
    private Carte carte;
    private int deplX = -1; //va vers la droite sinon -1 pour aller vers la gauche
    private int deplY = 0; //pour aller en haut ou en bas
    private int vie;

    // BFS
    private Bfs bfs;
    private Case source;
    private Case cible;
    private ArrayList<Case> chemin;
    private int positionActuelle;

    public Ennemi(double x, double y, Carte carte, double vitesse, Jeu partie) {
        super(x, y, carte, vitesse, partie);
        // this.partie = partie;
        this.carte = carte;
        esquive = false;
        this.vie = 50;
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
        positionActuelle = chemin.size() - 1;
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

}
    // Attaque de l'ennemie (spécifiquement à barricade)
//    public void attaque() {
//        deplX = 0;
//        deplY = 0;
//
//        if (piegeCible instanceof BarricadeBois) {
//            BarricadeBois barricade = (BarricadeBois) piegeCible;
//            if (temps == 60){
//                System.out.println("Attaque du chevalier");
//                barricade.pdvPerdus(5);
//                enleviePointDeVie(barricade.getDegat());
//                System.out.println("Barricade blesse ennemie");
//                temps = 0;
//            }
//            else
//                temps += 1;
//            if (barricade.getPdv() <= 0) {
//                partie.getListePieges().remove(barricade);
//                System.out.println("Barricade détruite");
//                attaque = false;
//            }
//        }
//
//    }
//
//    // l'ennemie perd des points de vie
//    public void enleviePointDeVie(int degat){
//        this.vie = vie - degat;
//    }
//
///*
//public class Ennemi {
//    int x;
//    int y;
//    int pdv;
//
//    public Ennemi(int x, int y, int pdv){
//        this.x = x;
//        this.y = y;
//        this.pdv = pdv;
//    }
//
//    public int getX() {
//        return x;
//    }
//
//    public int getY() {
//        return y;
//    }
//
//    public int getPdv() {
//        return pdv;
//    }
//
//    public void setPdv(int pdv) {
//        this.pdv = pdv;
//    }
//}
