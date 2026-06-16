package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public class BarricadeBois extends Destructible {
    private static final int DEGATS_PAR_SECONDE = 2;
    private int vie;

    public BarricadeBois(double x , double y, Jeu  partie) {
        super(x, y, partie, 20, DEGATS_PAR_SECONDE, "BARRICADE_BOIS", 10, 20);
    }

    public void attaquerEnnemis(ArrayList<Ennemi> ennemisSurLaCase) {
        if (enPlace()) {
            for (Ennemi e : ennemisSurLaCase) {
                //e.infligerDegats(this.getDegat());
            }
        }
    }
}