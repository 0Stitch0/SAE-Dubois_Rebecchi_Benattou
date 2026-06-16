package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;

public class GestionnaireVagues {
    private ArrayList<Vague> vagues;
    private int vagueActuelle=0;
    private Carte carte;

    public GestionnaireVagues() {
        this.vagues = new ArrayList<>();
        genererVagues();
    }

    public ArrayList<Vague> getVagues() {
        return this.vagues;
    }

    //Génère les ennemis qui vont spawn dans l'ordre qu'on veut
    public void genererVagues() {
        //Crée une vague
        Vague v1 = new Vague(1);

        //Crée le nombre de Groupe de vagues qu'on veut
        GroupeParVague g1 = new GroupeParVague(11);
        GroupeParVague g2 = new GroupeParVague(9);

        //Ajoute les ennemis et leur nombre à notre guise
        g1.ajouterEnnemi("GOBELIN",3);
        g2.ajouterEnnemi("GOBELIN",2);
        g2.ajouterEnnemi("CHEVALIER",2);

        //Ajoute chaque groupes à la vague créée
        v1.ajouterGroupe(g1);
        v1.ajouterGroupe(g2);
        this.vagues.add(v1);    //ajoute la vague créée à la liste des vagues du Gestionnaire de vagues


        //La même chose pour les autres vagues
        Vague v2 = new Vague(2);
        GroupeParVague g3 = new GroupeParVague(9);
        GroupeParVague g4 = new GroupeParVague(8);
        g3.ajouterEnnemi("GOBELIN", 3);
        g4.ajouterEnnemi("SHREK",2);
        v2.ajouterGroupe(g3);
        v2.ajouterGroupe(g4);
        this.vagues.add(v2);

        Vague v3 = new Vague(2);
        GroupeParVague g5 = new GroupeParVague(11);
        GroupeParVague g6 = new GroupeParVague(8);
        GroupeParVague g7 = new GroupeParVague(9);
        g5.ajouterEnnemi("GOBELIN",5);
        g6.ajouterEnnemi("CHEVALIER",2);
        g7.ajouterEnnemi("SHREK",1);
        v3.ajouterGroupe(g5);
        v3.ajouterGroupe(g6);
        v3.ajouterGroupe(g7);
        this.vagues.add(v3);

        Vague v4 = new Vague(3);
        GroupeParVague g8 = new GroupeParVague(8);
        GroupeParVague g9 = new GroupeParVague(11);
        GroupeParVague g10 = new GroupeParVague(7);
        g8.ajouterEnnemi("GOBELIN",10);
        g9.ajouterEnnemi("PRINCE",3);
        g10.ajouterEnnemi("INVINCIBLE", 1);
        v4.ajouterGroupe(g8);
        v4.ajouterGroupe(g9);
        v4.ajouterGroupe(g10);
        this.vagues.add(v4);

        //CHARMANT et INVINCIBLE
    }

    /*public Vague getVagueActuelle() {
        if (this.vagueActuelle >= this.vagues.size()) {
            return this.vagues.get(this.vagues.size());
        }
        return this.vagues.get(this.vagueActuelle);
    }*/

    public Vague getVagueActuelle() {
        if (this.vagueActuelle >= this.vagues.size()) {
            return this.vagues.get(this.vagues.size() - 1); // dernière vague
        }
        return this.vagues.get(this.vagueActuelle);
    }

    public boolean vagueTerminee() {
        Vague v = getVagueActuelle();
        return v.vagueTerminee();
    }

    /*public void vagueSuivante() {
        if (vagueTerminee()) {
            if (this.vagueActuelle < this.vagues.size()) {
                this.vagueActuelle++;
            }
        }
    }*/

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