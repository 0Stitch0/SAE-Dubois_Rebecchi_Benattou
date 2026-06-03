package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public class GestionnaireVagues {
    private ArrayList<Vague> vagues;
    private Ennemi e;


    public GestionnaireVagues(Ennemi e) {
        this.vagues = new ArrayList<>();
        this.e = e;
    }

    public ArrayList<Vague> getVagues() {
        return vagues;
    }

    public void setVagues(ArrayList<Vague> vagues) {
        this.vagues = vagues;
    }

    public void gererVagues() {
        Vague v1 = new Vague(1);
        v1.ajouterEnnemi(e);
        vagues.add(v1);

        Vague v2 = new Vague(2);
        v1.ajouterEnnemi(e);
        vagues.add(v2);

        Vague v3 = new Vague(3);
        v1.ajouterEnnemi(e);
        vagues.add(v3);
    }
}
