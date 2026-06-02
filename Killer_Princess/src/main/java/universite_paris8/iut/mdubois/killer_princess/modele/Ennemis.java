package universite_paris8.iut.mdubois.killer_princess.modele;

import org.controlsfx.control.tableview2.filter.filtereditor.SouthFilter;

public class Ennemis extends Entite {

    private Jeu partie;
    private boolean esquive;
    private boolean attaque;
    private Piege piegeCible;
    private int directionEsquive, dureeEsquive;
    private Carte carteEn;
    private int deplX =-1; //va vers la droite sinon -1 pour aller vers la gauche
    private int deplY =0; //pour aller en haut ou en bas
    private int temps = 0;
    private int vie;

    public Ennemis(double x, double y, Carte carte, double vitesse, Jeu partie) {
        super(x, y, carte, vitesse);
        this.partie = partie;
        this.carteEn=carte;
        esquive=false;
        this.vie = 50;
    }

    public void mouvementAutoVersObjctif() {
        deplX = -1;
        deplY = 0;

        if (esquive) {
            deplY = directionEsquive;

            // Chemin tout droit libre ? → stop esquive
            double cheminDroit = getX() + (deplX * getVitesse());
            if (!carteEn.estObstacle(cheminDroit, getY(), 30, 40)) {
                esquive = false;
                deplY = 0;
            }

            // Sécurité : timer au cas où il reste bloqué
            dureeEsquive--;
            if (dureeEsquive <= 0) {
                esquive = false;
                deplY = 0;
            }
        }
         else {
            gererCollision();
         }

         if (attaque){
            attaque();
         }

        super.deplacement(deplX, deplY);
    }

    private void gererCollision(){
        double nextX = getX() + (deplX * getVitesse()); // ← avec la vitesse
        double nextY = getY() + (deplY * getVitesse());


        int col = (int) (nextX/32);
        int lig = (int) (nextY/32);

        if (carteEn.estObstacle(nextX, nextY, 30, 40)) {
            declencherEsquive();
        }
        for (Piege piege: partie.getListePieges()) {
            if (piege.getX() == col && piege.getY() == lig) {
                piegeCible = piege;
                attaque = true;
            }
        }
    }

    public void declencherEsquive(){
        if (!esquive) {
            esquive = true;
            dureeEsquive = 80;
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
                enleviePointDeVie(barricade.getDegat());
                System.out.println("Barricade blesse ennemie");
                temps = 0;
            }
            else
                temps += 1;
            if (barricade.getPdv() <= 0) {
                partie.getListePieges().remove(barricade);
                System.out.println("Barricade détruite");
                attaque = false;
            }
        }

    }

    // l'ennemie perd des points de vie
    public void enleviePointDeVie(int degat){
        this.vie = vie - degat;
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