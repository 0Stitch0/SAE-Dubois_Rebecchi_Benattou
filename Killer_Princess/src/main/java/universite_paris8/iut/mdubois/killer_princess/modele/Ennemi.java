package universite_paris8.iut.mdubois.killer_princess.modele;

public class Ennemi extends Entite {

    private Jeu partie;
    private boolean esquive;
    private boolean attaque;
    private Piege piegeCible;
    private int directionEsquive, dureeEsquive;
    private Carte carteEn;
    private int deplX = -1; //va vers la droite sinon -1 pour aller vers la gauche
    private int deplY = 0; //pour aller en haut ou en bas
    private int temps = 0;
    private int vie;

    public Ennemi(double x, double y, Carte carte, double vitesse, Jeu partie) {
        super(x, y, carte, vitesse, partie);
        // this.partie = partie;
        this.carteEn = carte;
        esquive = false;
        this.vie = 50;
    }

    public void mouvementAutoVersObjctif() {
        deplX = -1;
        deplY = 0;
        super.deplacmentAutoEntit(deplX, deplY);
    }
}
    // Attaque de l'ennemie (spécifiquement à barricade)
//    public void attaque() {
//        deplX = 0;
//        deplY = 0;
//
//        if (piegeCible instanceof BarricadeBois) {
//            BarricadeBois barricade = (BarricadeBois) piegeCible;
//            if (temps == 60){
//                System.out.println("Attaque du chevalier");
//                barricade.pdvPerdus(5);
//                enleviePointDeVie(barricade.getDegat());
//                System.out.println("Barricade blesse ennemie");
//                temps = 0;
//            }
//            else
//                temps += 1;
//            if (barricade.getPdv() <= 0) {
//                partie.getListePieges().remove(barricade);
//                System.out.println("Barricade détruite");
//                attaque = false;
//            }
//        }
//
//    }
//
//    // l'ennemie perd des points de vie
//    public void enleviePointDeVie(int degat){
//        this.vie = vie - degat;
//    }
//
///*
//public class Ennemi {
//    int x;
//    int y;
//    int pdv;
//
//    public Ennemi(int x, int y, int pdv){
//        this.x = x;
//        this.y = y;
//        this.pdv = pdv;
//    }
//
//    public int getX() {
//        return x;
//    }
//
//    public int getY() {
//        return y;
//    }
//
//    public int getPdv() {
//        return pdv;
//    }
//
//    public void setPdv(int pdv) {
//        this.pdv = pdv;
//    }
//}
