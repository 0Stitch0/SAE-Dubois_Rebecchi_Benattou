package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public class Vague {
    private int num;
    private ArrayList<String> ennemis;

    public Vague(int num) {
        this.num = num;
        ennemis = new ArrayList<>();
    }

    public ArrayList<String> getEnnemis() {
        return ennemis;
    }

    public int getNum() {
        return num;
    }

    public void ajouterEnnemi(String ennemi, int quantite) {
        for (int i = 0; i < quantite; i++) {
            ennemis.add(ennemi);
        }
    }
}
