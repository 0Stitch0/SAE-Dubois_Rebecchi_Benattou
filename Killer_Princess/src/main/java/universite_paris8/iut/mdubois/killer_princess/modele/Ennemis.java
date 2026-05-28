package universite_paris8.iut.mdubois.killer_princess.modele;

public class Ennemis extends Entite {

    private boolean esquive;
    private int directionEsquive, dureeEsquive;

    public Ennemis(double x, double y, Carte carte, double vitesse) {
        super(x, y, carte, vitesse);
        esquive=false;
    }

    public void mouvementAutoVersObjctif(){
        int deplX= -1; //va vers la droite sinon -1 pour aller vers la gauche
        int deplY=0; //pour aller en haut ou en bas
        //faudra un if Colision
        if (esquive) {
            deplX = 1;                   // continue d'avancer
            deplY = directionEsquive;    // monte ou descend
            dureeEsquive--;
            if (dureeEsquive <= 0) {
                esquive = false;
            }
        }
        super.deplacement(deplX, deplY);
    }

    public void declencherEsquive() {
        if (!esquive) {
            esquive = true;
            dureeEsquive = 40;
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