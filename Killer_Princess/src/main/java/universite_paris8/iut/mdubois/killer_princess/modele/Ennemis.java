package universite_paris8.iut.mdubois.killer_princess.modele;

public class Ennemis extends Entite {

    private boolean esquive;
    private int directionEsquive, dureeEsquive;
    private Carte carteEn;
    private int deplX =-1; //va vers la droite sinon -1 pour aller vers la gauche
    private int deplY =0; //pour aller en haut ou en bas

    public Ennemis(double x, double y, Carte carte, double vitesse) {
        super(x, y, carte, vitesse);
        this.carteEn=carte;
        esquive=false;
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
        super.deplacement(deplX, deplY);
    }

    private void gererCollision(){
        double nextX = getX() + (deplX * getVitesse()); // ← avec la vitesse
        double nextY = getY() + (deplY * getVitesse());

        if (carteEn.estObstacle(nextX, nextY, 30, 40)) {
            declencherEsquive();
        }
    }

    public void declencherEsquive(){
        if (!esquive) {
            esquive = true;
            dureeEsquive = 80;
            directionEsquive = (Math.random() < 0.5) ? 1 : -1;
        }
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