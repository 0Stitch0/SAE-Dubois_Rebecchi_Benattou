package universite_paris8.iut.mdubois.killer_princess.modele;

import org.controlsfx.control.tableview2.filter.filtereditor.SouthFilter;

import javax.xml.transform.Source;
import java.util.ArrayList;

public class GestionnaireVagues {
    private ArrayList<Vague> vagues;
    private int vagueActuelle=0;
    private int ennemiActuelle=0;

    public GestionnaireVagues() {
        this.vagues = new ArrayList<>();
        genererVagues();
    }

    public ArrayList<Vague> getVagues() {
        return this.vagues;
    }

    public void genererVagues() {
        Vague v1 = new Vague(1);
        v1.ajouterEnnemi("RAT",5);
        v1.ajouterEnnemi("CHEVALIER",2);
        this.vagues.add(v1);

        Vague v2 = new Vague(2);
        v2.ajouterEnnemi("RAT", 3);
        v2.ajouterEnnemi("SHREK",2);
        this.vagues.add(v2);

        Vague v3 = new Vague(2);
        v3.ajouterEnnemi("RAT",5);
        v3.ajouterEnnemi("CHEVALIER",2);
        v3.ajouterEnnemi("SHREK",1);
        this.vagues.add(v3);

        Vague v4 = new Vague(3);
        v4.ajouterEnnemi("RAT",10);
        v4.ajouterEnnemi("PRINCE",3);
        this.vagues.add(v4);

        //CHARMANT et INVINCIBLE
    }

    public Vague getVagueActuelle() {
        return this.vagues.get(vagueActuelle);
    }

    public String appelProEnnemi(){
        Vague v = this.vagues.get(vagueActuelle);
        String eActuel = v.getEnnemis().get(ennemiActuelle);

        this.ennemiActuelle++;
        return eActuel;
    }

    public boolean vagueTerminee(){
        Vague v = this.vagues.get(vagueActuelle);
        System.out.println("terminéer vague");
        return v.getEnnemis().size()<ennemiActuelle;
    }

    public void vagueSuivante(){
        if(vagueTerminee()){
            this.vagueActuelle++;
            this.ennemiActuelle=0;
        }
    }
}