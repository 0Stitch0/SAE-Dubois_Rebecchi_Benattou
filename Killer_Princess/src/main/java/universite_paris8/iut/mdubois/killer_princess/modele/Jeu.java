package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

import java.util.ArrayList;

public class Jeu {
    private IntegerProperty or;
    private ArrayList<Piege> listePieges;
    private static final int OR_INITIAL = 200;

    public Jeu () {
        this.or = new SimpleIntegerProperty(OR_INITIAL);
        this.listePieges = new ArrayList<>();
    }

    public IntegerProperty getOr(){
        return this.or;
    }

    public void setOr(int valeur){
        this.or.set(valeur);
    }

    //à la mort d'un ennemi
    public void ajouterOr(int valeur){
        if (valeur>0) {
            this.or.set(this.or.get() + valeur);
        } else {
            System.out.println("valeur invalide");
        }
    }

    public void depenserOr(int valeur){
        if(or.get() >= valeur) {
            or.set(or.get()-valeur);
        }
    }

    public boolean caseOccupee(int ligne, int colonne){
        boolean caseOcc = false;

        int i=0;
        while (i < listePieges.size() && !caseOcc) {
            if (listePieges.get(i).getX() == colonne && listePieges.get(i).getY() == ligne) {
                caseOcc = true;
            }
            i++;
        }
        return caseOcc;
    }

    public void ajouterPiege(Piege p){
        listePieges.add(p);
    }

    public ArrayList<Piege> getListePieges(){
        return listePieges;
    }
}
