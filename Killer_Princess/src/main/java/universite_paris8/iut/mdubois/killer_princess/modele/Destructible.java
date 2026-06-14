package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public abstract class Destructible extends Piege {
    private int vie;
    private IntegerProperty pdv;

    public Destructible(double x, double y, int vie, int cout, int degat, String libelle) {
        super(x, y, cout, degat, libelle);
        this.vie = vie;
        this.pdv = new SimpleIntegerProperty(vie);
    }

    public int getVie() {
        return vie;
    }

    public boolean estDetruit() {
        return this.pdv.get() <= 0;
    }

    public void pdvPerdus(int degats){
        if (degats>0) {
            this.pdv.set(this.pdv.get() - degats);
        } else {
            System.out.println("valeur invalide");
        }
    }

    public IntegerProperty getPdvProperty() {
        return this.pdv;
    }
}