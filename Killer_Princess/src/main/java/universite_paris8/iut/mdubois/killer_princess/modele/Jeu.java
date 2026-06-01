package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

import java.util.ArrayList;

public class Jeu {
    private IntegerProperty or;
    private ArrayList<Piege> listePieges;
    private static final int OR_INITIAL = 200;
    private Map map;
    private Piege piegeSelectionne;

    public Jeu() {
        this.or = new SimpleIntegerProperty(OR_INITIAL);
        this.listePieges = new ArrayList<>();
        this.map = new Map();
    }

    public IntegerProperty getOr() {
        return this.or;
    }

    public void setOr(int valeur) {
        this.or.set(valeur);
    }

    //à la mort d'un ennemi
    public void ajouterOr(int valeur) {
        if (valeur > 0) {
            this.or.set(this.or.get() + valeur);
        } else {
            System.out.println("valeur invalide");
        }
    }

    public void depenserOr(int valeur) {
        if (or.get() >= valeur) {
            or.set(or.get() - valeur);
        }
    }

    public boolean caseOccupee(int ligne, int colonne) {
        boolean caseOcc = false;

        int i = 0;
        while (i < listePieges.size() && !caseOcc) {
            if (listePieges.get(i).getX() == colonne && listePieges.get(i).getY() == ligne) {
                caseOcc = true;
            }
            i++;
        }
        return caseOcc;
    }

    public Piege getPiegeEn(int ligne, int colonne){
        int i=0;

        while(listePieges.size()>i && getXCase(listePieges.get(i))!=ligne && getYCase(listePieges.get(i))!=colonne) {
            i++;
        }
        if(i>=listePieges.size()){
            return null;
        }
        return listePieges.get(i);
    }

    public void ajouterPiege(Piege p) {
        listePieges.add(p);
    }

    public ArrayList<Piege> getListePieges() {
        return listePieges;
    }

    public int getXCase(Entite e) {
        int tailleTuile = map.getTailleTuile();

        int col = (int) (e.getX() / tailleTuile);

        return col;
    }

    public int getYCase(Entite e) {
        int tailleTuile = map.getTailleTuile();

        int lig = (int) (e.getY() / tailleTuile);

        return lig;
    }

    /*@FXML
    public void ameliorer(){
        setOnMouseClicked()
    }*/

    public void selectionnerPiege(Piege p) {
        this.piegeSelectionne = p;
        if (p != null) {
            System.out.println("Piège sélectionné" + " (Niveau " + p.getNiveau() + ")");
        }
    }

    public Piege getPiegeSelectionne() {
        return this.piegeSelectionne;
    }

    public void deselectionner() {
        this.piegeSelectionne = null;
    }

    public void affichage(){
        for(int i=0; i<listePieges.size(); i++){
            Piege p = listePieges.get(i);
            System.out.println("cout : " + p.getCout() + " " + "niveau : " + p.getNiveau() + " " + "degat " + p.getDegat());
        }
    }

    public void executerActionSurPiegeSelectionne() {
        Piege piege = getPiegeSelectionne();

        if (piege != null) {
            int cout = piege.getCoutAmelioration();
            if (this.or.get() >= cout && piege.getNiveau() < 5) {
                depenserOr(cout);
                piege.amelioration();
            } else {
                System.out.println("Pas assez d'or pour améliorer !");
            }

            deselectionner();
        }
    }

}
