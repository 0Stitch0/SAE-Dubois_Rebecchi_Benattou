package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public class GestionnaireVagues {
    private ArrayList<Vague> vagues;
    private int vagueActuelle=0;

    public GestionnaireVagues() {
        this.vagues = new ArrayList<>();
        genererVagues();
    }

    public ArrayList<Vague> getVagues() {
        return this.vagues;
    }

    public void genererVagues() {
        Vague v1 = new Vague(1);
        GroupeParVague g1 = new GroupeParVague();
        GroupeParVague g2 = new GroupeParVague();
        g1.ajouterEnnemi("GOBELIN",3);
        g2.ajouterEnnemi("GOBELIN",2);
        g2.ajouterEnnemi("CHEVALIER",2);
        v1.ajouterGroupe(g1);
        v1.ajouterGroupe(g2);
        this.vagues.add(v1);

        Vague v2 = new Vague(2);
        GroupeParVague g3 = new GroupeParVague();
        GroupeParVague g4 = new GroupeParVague();
        g3.ajouterEnnemi("GOBELIN", 3);
        g4.ajouterEnnemi("SHREK",2);
        v2.ajouterGroupe(g3);
        v2.ajouterGroupe(g4);
        this.vagues.add(v2);

        Vague v3 = new Vague(2);
        GroupeParVague g5 = new GroupeParVague();
        GroupeParVague g6 = new GroupeParVague();
        GroupeParVague g7 = new GroupeParVague();
        g5.ajouterEnnemi("GOBELIN",5);
        g6.ajouterEnnemi("CHEVALIER",2);
        g7.ajouterEnnemi("SHREK",1);
        v3.ajouterGroupe(g5);
        v3.ajouterGroupe(g6);
        v3.ajouterGroupe(g7);
        this.vagues.add(v3);

        Vague v4 = new Vague(3);
        GroupeParVague g8 = new GroupeParVague();
        GroupeParVague g9 = new GroupeParVague();
        GroupeParVague g10 = new GroupeParVague();
        g8.ajouterEnnemi("GOBELIN",10);
        g9.ajouterEnnemi("PRINCE",3);
        g1.ajouterEnnemi("INVINCIBLE", 1);
        v4.ajouterGroupe(g8);
        v4.ajouterGroupe(g9);
        this.vagues.add(v4);

        //CHARMANT et INVINCIBLE
    }

    /*public boolean vagueTerminee(){
        Vague v = this.vagues.get(vagueActuelle);
        return v.getEnnemis().size()==ennemiActuelle;
    }

    public void vagueSuivante(){
        if(vagueTerminee()){
            this.vagueActuelle++;
            this.ennemiActuelle=0;
        }
    }*/

    public Vague getVagueActuelle() {
        if (this.vagueActuelle >= this.vagues.size()) {
            return this.vagues.get(this.vagues.size() - 1);
        }
        return this.vagues.get(this.vagueActuelle);
    }

    public boolean vagueTerminee() {
        Vague v = getVagueActuelle();
        return v.vagueTerminee();
    }

    public void vagueSuivante() {
        if (vagueTerminee()) {
            if (this.vagueActuelle < this.vagues.size() - 1) {
                this.vagueActuelle++;
            }
        }
    }

    public int getNbTotalVagues() {
        return this.vagues.size();
    }
}