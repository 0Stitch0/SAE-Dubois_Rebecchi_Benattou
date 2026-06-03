package universite_paris8.iut.mdubois.killer_princess.controleur;

import universite_paris8.iut.mdubois.killer_princess.modele.Ennemi;
import universite_paris8.iut.mdubois.killer_princess.modele.GestionnaireVagues;
import universite_paris8.iut.mdubois.killer_princess.modele.Vague;

import java.util.ArrayList;

public class appelVagues {
    GestionnaireVagues gestionnaireVagues;
    ArrayList<Vague> vagues;
    int vagueActuelle;

    public appelVagues(ArrayList<Vague> vagues, int vagueActuelle, Ennemi e) {
        gestionnaireVagues = new GestionnaireVagues(e);
        this.vagues = gestionnaireVagues.getVagues();
        vagueActuelle = vagueActuelle;
    }

    public Vague vagueActuelle() {
        int i=0;
        while(vagues.size()>i && vagues.get(i).getNum()!=vagueActuelle){
            i++;
        }
        return vagues.get(i);
    }

    public void appelVagueActuelle() {
        Vague v = vagueActuelle();

        for(int i=0; v.getEnnemis().size()>i; i++){
            v.getEnnemis().get(i).mouvementAutoVersObjctif();
        }
    }
}
