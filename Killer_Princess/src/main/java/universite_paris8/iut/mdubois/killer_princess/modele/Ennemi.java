package universite_paris8.iut.mdubois.killer_princess.modele;

public class Ennemi {
    int x;
    int y;
    int pdv;

    public Ennemi(int x, int y, int pdv){
        this.x = x;
        this.y = y;
        this.pdv = pdv;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getPdv() {
        return pdv;
    }

    public void setPdv(int pdv) {
        this.pdv = pdv;
    }
}
