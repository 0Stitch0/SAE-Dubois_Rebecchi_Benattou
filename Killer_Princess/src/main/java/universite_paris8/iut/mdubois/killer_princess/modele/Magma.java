package universite_paris8.iut.mdubois.killer_princess.modele;

public class Magma extends Piege{
    private double Pourcentagevitesse;

    public Magma(){
        super(130, 230, 30,2,"MAGMA");
        this.Pourcentagevitesse = 20;
    }

    public boolean enPlace(){
        return true;
    }
}