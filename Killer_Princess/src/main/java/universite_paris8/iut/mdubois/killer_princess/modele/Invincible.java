package universite_paris8.iut.mdubois.killer_princess.modele;

public class Invincible extends Ennemi {

    public Invincible(Jeu partie, int x, int y) {
        super(x,  y, partie,15, 4, "INVINCIBLE", 15, 1);
    }
}
