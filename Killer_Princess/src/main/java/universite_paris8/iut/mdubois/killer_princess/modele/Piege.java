package universite_paris8.iut.mdubois.killer_princess.modele;

public abstract class Piege {
    private int cout;
    private int degat;

    public Piege(int cout, int degat, String libelle) {
        this.cout = cout;
        this.degat = degat;
    }

    public int getCout() {
        return this.cout;
    }

    public int getDegat() {
        return degat;
    }
}