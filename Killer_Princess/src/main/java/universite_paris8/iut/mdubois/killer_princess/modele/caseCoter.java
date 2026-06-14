//package universite_paris8.iut.mdubois.killer_princess.modele;
//
//import java.util.Objects;
//
//public class caseCoter {
//}
//package universite_paris8.iut.mdubois.killer_princess.modele;
//
//import java.util.Objects;
//
//public class Case {
//    private int col, lig;//lign =y, col=x
//    //
////    public Case(int ligne, int colonne) {
////        col= colonne;
////        lig=ligne;
////    }
////
////    public int getLigne() {
////        return lig;
////    }
////
////    public int getColonne() {
////        return col;
////    }
//    private final int ligne;
//    private final int colonne;
//    private final int idTuile;
//
//    public Case(int ligne, int colonne, int idTuile) {
//        this.ligne   = ligne;
//        this.colonne = colonne;
//        this.idTuile = idTuile;
//    }
//
//    public Case(int ligne, int colonne) {
//        this(ligne, colonne, -1);
//    }
//
//    public boolean estAccessible() {
//        return idTuile < 20 || idTuile >= 30;
//    }
//
//    public Case depuisPixel(double pixelX, double pixelY, int tailleTuile) {
//        return new Case(
//                (int)(pixelY / tailleTuile),
//                (int)(pixelX / tailleTuile)
//        );
//    }
//
//    public double[] versPixelCentre(int tailleTuile) {
//        return new double[]{
//                colonne * tailleTuile + tailleTuile / 2.0,
//                ligne   * tailleTuile + tailleTuile / 2.0
//        };
//    }
//
//    public int donnerLigne()   { return ligne; }
//    public int donnerColonne() { return colonne; }
//    public int donnerIdTuile() { return idTuile; }
//
//    @Override
//    public boolean equals(Object o) {
//        if (!(o instanceof Case)) return false;
//        Case c = (Case) o;
//        return ligne == c.ligne && colonne == c.colonne;
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(ligne, colonne);
//    }
//
//    @Override
//    public String toString() {
//        return "Case(" + ligne + ", " + colonne + ") id=" + idTuile;
//    }
//}
//}
