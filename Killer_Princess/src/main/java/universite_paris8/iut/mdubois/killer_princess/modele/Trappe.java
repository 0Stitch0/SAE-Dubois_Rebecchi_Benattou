package universite_paris8.iut.mdubois.killer_princess.modele;

public class Trappe extends Piege{

    public Trappe(){
        super(125, 225, 20, 11, "TRAPPE");
    }

    public boolean enPlace(){
        return true;
    }

}