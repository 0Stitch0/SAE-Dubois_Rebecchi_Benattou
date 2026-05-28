package universite_paris8.iut.mdubois.killer_princess.modele;

public abstract class Destructible extends Piege {
    private int pdv;

    public Destructible(double x, double y, int pdv, int cout, int degat, String libelle) {
        super(x, y, cout, degat, libelle);
        this.pdv = pdv;
    }

    public int getPdv() {
        return pdv;
    }

    public void setPdv(int pdv) {
        this.pdv = pdv;
    }

    public boolean estDetruit() {
        return this.getPdv() <= 0;
    }

    public void pdvPerdus(int degat){
        setPdv(this.pdv-degat);
    }
}