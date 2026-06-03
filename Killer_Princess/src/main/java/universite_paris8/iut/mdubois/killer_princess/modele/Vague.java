package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public class Vague {
    private int num;
    private ArrayList<Ennemi> ennemis;

    public Vague(int num) {
        this.num = num;
        ennemis = new ArrayList<>();
    }

    public ArrayList<Ennemi> getEnnemis() {
        return ennemis;
    }

    public int getNum() {
        return num;
    }

    public void ajouterEnnemi(Ennemi ennemi) {
        ennemis.add(ennemi);
    }
}
