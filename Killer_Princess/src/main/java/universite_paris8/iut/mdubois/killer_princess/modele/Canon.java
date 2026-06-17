package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public class Canon extends Tour {
    private static final int DEGAT = 2;
    private static final int INTERVALLE = 60;
    private int cooldown = 0;
    private Ennemi cibleActuelle = null; // ennemi visé pour l'animation

    public Canon(double x, double y, Jeu partie) {
        super(x, y, partie, 10, 20, "CANON", 75, 2, 3);
    }

    public Ennemi getCibleActuelle() {
        return cibleActuelle;
    }

    @Override
    public void attaqueE(ArrayList<Ennemi> ennemiSurCase) {
        cibleActuelle = null;

        if (cooldown > 0) {
            cooldown--;
            return;
        }

        double rayonPixels = 3 * 32; // 3 cases en pixels

        for (Ennemi ennemi : ennemiSurCase) {
            double dx = ennemi.getX() - this.getX();
            double dy = ennemi.getY() - this.getY();
            double distance = Math.sqrt(dx * dx + dy * dy);

            if (distance <= rayonPixels) {
                ennemi.enleverPdv(DEGAT);
                cibleActuelle = ennemi; // mémorise la cible pour l'animation
                cooldown = INTERVALLE;
                return; // 1 seul ennemi à la fois
            }
        }
    }

//    private static final int degatInflig = 2;
//    private static final int intervalAttaque = 60; // 1 attaque par seconde
//    private int cooldown = 0;
//
//    public Canon(double x, double y, Jeu partie){
//        super(x, y, partie, 10, 20, "CANON", 75, 2, 3);
//    }
//
//    @Override
//    public void attaqueE(ArrayList<Ennemi> ennemiSurCase) {
//        double caseFaceX= this.getX()+32;
//        double caseFaceY= this.getY();
//
//        if(cooldown>0){
//            cooldown--;
//            return;
//        }
//        for(Ennemi ennemi : ennemiSurCase){
//            if(Math.abs(ennemi.getX()-caseFaceX)<1 && Math.abs(ennemi.getY()-caseFaceY)<=0){
//                ennemi.enleverPdv(degatInflig);
//                cooldown= intervalAttaque;
//            }
//        }
//    }
}