package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public abstract class Piege extends Entite {
    private int cout;
    private int degat;

    public Piege(int cout, int degat, String libelle){
        super(1,1, libelle);
        this.cout = cout;
        this.degat = degat;
    }

    public int getCout(){
        return this.cout;
    }

    public int getDegat() {
        return degat;
    }

    //public abstract boolean enPlace();
}