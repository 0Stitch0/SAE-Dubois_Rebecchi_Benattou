package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public class BarricadeBois extends Destructible {
    private static final int DEGATS_PAR_SECONDE = 2;
    private int vie;

    public BarricadeBois() {
        super(110, 210, 25, 20, DEGATS_PAR_SECONDE, "BARRICADE_BOIS");
        this.vie = 30;
    }

    public void attaquerEnnemis(ArrayList<Ennemi> ennemisSurLaCase) {
        if (!estDetruit()) {
            for (Ennemi e : ennemisSurLaCase) {
                //e.infligerDegats(this.getDegat());
            }
        }
    }
}