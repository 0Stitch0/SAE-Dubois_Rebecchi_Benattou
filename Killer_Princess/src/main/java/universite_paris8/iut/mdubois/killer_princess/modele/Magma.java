package universite_paris8.iut.mdubois.killer_princess.modele;

public class Magma extends Piege{
    private double Pourcentagevitesse;

    public Magma(double x, double y,Jeu partie){
        super(x, y, partie, 20, 10, "MAGMA", 10, 20);
        this.Pourcentagevitesse = 20;
    }

    public boolean enPlace(){
        return true;
    }
}