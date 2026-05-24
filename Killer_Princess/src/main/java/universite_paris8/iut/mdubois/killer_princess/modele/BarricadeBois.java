package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public class BarricadeBois extends Destructible {
    private static final int DEGATS_PAR_SECONDE = 2;

    public BarricadeBois() {
        super(25, 20, DEGATS_PAR_SECONDE, "BARRICADE_BOIS");
    }

    public void attaquerEnnemis(ArrayList<Ennemi> ennemisSurLaCase) {
        if (!estDetruit()) {
            for (Ennemi e : ennemisSurLaCase) {
                //e.infligerDegats(this.getDegat());
            }
        }
    }
}