package universite_paris8.iut.mdubois.killer_princess.modele;

public class Rat extends Ennemi {
    int prime;

    public Rat(Jeu partie) {
        super(1,2,12, partie,15, 4, "RAT");
        this.prime = 15;
    }

    public int getPrime() {
        return prime;
    }
}
