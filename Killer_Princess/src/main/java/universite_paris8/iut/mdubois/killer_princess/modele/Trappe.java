package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public class Trappe extends Piege{

    public Trappe(double x, double y, Jeu partie){
        super(x, y, partie, 20, 1000, "TRAPPE", 10, 20);
    }

    @Override
    public void attaqueE(ArrayList<Ennemi> ennemiSurCase) {

    }

    public boolean enPlace(){
        return true;
    }

    public void attaqueE() {

    }
}