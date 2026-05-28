package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public abstract class Tour extends Destructible {
    int portee;

    public Tour(int portee, int pdv, int cout, int degat, String libelle){
        super(pdv, cout,degat,libelle);
        this.portee = portee;
    }

    public Ennemis EnnemisLePlusProche(ArrayList<Ennemi> ennemis) {
        Ennemis eProche = ennemis.get(0);

        for (int i=1; i<ennemis.size(); i++) {
            double distance = Math.abs(ennemis.get(i).getY()-this.getY());

            if(distance < this.portee && ennemis.get(i).getY()<eProche.getY()){
                eProche = ennemis.get(i);
            }
        }
        return eProche;
    }
}