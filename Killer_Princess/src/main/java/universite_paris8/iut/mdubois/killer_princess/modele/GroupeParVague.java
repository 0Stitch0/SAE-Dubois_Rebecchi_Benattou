package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public class GroupeParVague {
    private ArrayList<String> typesEnnemis;

    public GroupeParVague() {
        this.typesEnnemis = new ArrayList<>();
    }

    public void ajouterEnnemi(String type, int nb) {
        for (int i = 0; i < nb; i++) {
            this.typesEnnemis.add(type);
        }
    }

    public ArrayList<String> getTypesEnnemis() {
        return this.typesEnnemis;
    }
}