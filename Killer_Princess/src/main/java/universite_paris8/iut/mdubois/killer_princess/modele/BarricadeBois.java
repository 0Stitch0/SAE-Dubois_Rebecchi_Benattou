package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public class BarricadeBois extends Destructible {
    private static final int DEGATS_PAR_SECONDE = 2;
    private int vie;

    public BarricadeBois(double x, double y, Jeu partie) {
        super(x, y, partie, 20, 2, "BARRICADE_BOIS", 10, 20);
    }

    @Override
    public void attaqueE(ArrayList<Ennemi> ennemiSurCase) {
//        double caseFaceX = this.getX() + 32; // les ennemis viennent de la droite
//        double caseFaceY = this.getY();
//
//        for (Ennemi ennemi : ennemiSurCase) {
//            if (Math.abs(ennemi.getX()-caseFaceX)<16 && Math.abs(ennemi.getY()-caseFaceY)<16) {
//                ennemi.enleverPdv(DEGATS_PAR_SECONDE);
//            }
//        }
        double caseFaceX = this.getX() + 32;
        double caseFaceY = this.getY();

        for (Ennemi ennemi : ennemiSurCase) {
            if (Math.abs(ennemi.getX() - caseFaceX) < 16
                    && Math.abs(ennemi.getY() - caseFaceY) < 16) {
                ennemi.enleverPdv(DEGATS_PAR_SECONDE); // ← IntegerProperty, estMort() le voit
            }
        }
    }

//    public void attaquerEnnemis(ArrayList<Ennemi> ennemisSurLaCase) {
//        if (enPlace()) {
//            for (Ennemi e : ennemisSurLaCase) {
//                //e.infligerDegats(this.getDegat());
//            }
//        }
//    }
}