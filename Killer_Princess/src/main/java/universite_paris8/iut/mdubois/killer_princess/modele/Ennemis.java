package universite_paris8.iut.mdubois.killer_princess.modele;

public class Ennemis extends Entite {

    public Ennemis(int x, int y, Carte carte, int vitesse) {
        super(x, y, carte, vitesse);
    }

    public void mouvementAutoVersObjctif(){
        int deplX= 1; //va vers la droite sinon -1 pour aller vers la gauche
        int deplY=0; //pour aller en haut ou en bas

        //faudra un if Colision
        super.deplacement(deplX, deplY);
    }
}
