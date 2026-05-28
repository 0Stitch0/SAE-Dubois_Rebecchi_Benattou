package universite_paris8.iut.mdubois.killer_princess.modele;

public abstract class Piege {
    private int cout;
    private int degat;
    private double x, y;

    public Piege(double x, double y, int cout, int degat, String libelle) {
        this.y=y;
        this.x=x;
        this.cout = cout;
        this.degat = degat;
    }

    public int getCout() {
        return this.cout;
    }

    public int getDegat() {
        return degat;
    }

    public double getY(){
        return y;
    }

    public double getX(){
        return x;
    }

    public void setX(double x){
        this.x=x;
    }

    public void setY(double y) {
        this.y = y;
    }
}