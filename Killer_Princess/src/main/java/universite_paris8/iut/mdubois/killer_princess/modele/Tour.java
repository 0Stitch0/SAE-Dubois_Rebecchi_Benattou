package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public abstract class Tour extends Destructible {
    int portee;

    public Tour(double x, double y, int portee, int pdv, int cout, int degat, String libelle){
        super(x, y, pdv, cout,degat,libelle);
        this.portee = portee;
    }

    public boolean attaqueEnnemi(ArrayList<Ennemi> ennemis) {
        Ennemi e = EnnemisLePlusProche(ennemis);

        if(Math.abs(e.getY()-this.getY())<=this.portee){
            return true;
        }
        return false;
    }

    public void setPortee(int portee) {
        this.portee = portee;
    }

    public int getPortee() {
        return portee;
    }

    public void amelioration(){
        super.amelioration();
        this.setPortee(this.portee+2);
    }

    public boolean enPlace(){
        return true;
    }
}
