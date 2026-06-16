package universite_paris8.iut.mdubois.killer_princess.modele;

public class Trappe extends Piege{

    public Trappe(double x, double y, Jeu partie){
        super(x, y, partie, 20, 1000, "TRAPPE", 10, 20);
    }

    public boolean enPlace(){
        return true;
    }

}