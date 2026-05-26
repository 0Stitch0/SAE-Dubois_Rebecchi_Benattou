package universite_paris8.iut.mdubois.killer_princess.modele;

public class Ennemis extends Entite {

    public Ennemis(int x, int y, Carte carte, int vitesse) {
        super(x, y, carte, vitesse);
    }

    public void mouvementAutoVersObjctif(){
        int deplX= -1; //va vers la droite sinon -1 pour aller vers la gauche
        int deplY=0; //pour aller en haut ou en bas

        //faudra un if Colision
        super.deplacement(deplX, deplY);
    }

    /*
    public void declencherEsquive() {
        if (!esquive) {
            esquive = true;
            dureeEsquive = 40;
            directionEsquive = (Math.random() < 0.5) ? 1 : -1;
        }
    }

    //if colision
    if (esquive) {
            deplX = 1;                   // continue d'avancer
            deplY = directionEsquive;    // monte ou descend
            dureeEsquive--;
            if (dureeEsquive <= 0) {
                esquive = false;
            }
        }
     */
}
