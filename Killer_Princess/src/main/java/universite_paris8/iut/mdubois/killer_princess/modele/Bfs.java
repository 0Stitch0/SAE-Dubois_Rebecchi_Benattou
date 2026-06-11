package universite_paris8.iut.mdubois.killer_princess.modele;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

public class Bfs {
    //utiliser par certain ennemi
    //ducoup va faire un chemin de la où (point de spawn) et l'ennemi va passer
    //sur des pieges et espace ou y a pas d'obstacle donc ennemi se "prend" tout sauf les obstacles
    //du moment que chemin/tile dif de obstacle alors peut y aller ??

//sommet source = y et x = coordo de ennemie
//sommet cible = une tile en particulier pour le moment via un id special (a voir pour plusieur)
//grille = carte
//arraylist parcourt
//
    private Case source, cible; //case cible c'est les tuiles avec id 100
    private Carte carte;
    private ArrayList<Case> parcours;
    private Map<Case, Case> predecesseurs;
    private Entite entit;
    private double ligDep, colDep;

    public Bfs(Carte carte, Case sourceCase){
//        ligDep= entit.getY()/32;
//        colDep= entit.getX()/32;
        source= sourceCase;//new Case(colDep,ligDep);
        this.carte= carte;
        parcours= new ArrayList<>();
        predecesseurs= new HashMap<Case, Case>();
        algoBFS();
    }

    private void algoBFS() {
        LinkedList<Case> fifo = new LinkedList<>();
        Case sCourant;
        fifo.add(this.source);
        parcours.add(this.source);
        this.predecesseurs.put(this.source, null);
        while(!fifo.isEmpty()){
            sCourant=fifo.poll();
            for(Case sVoisin : adjacents(sCourant)){
                if(!parcours.contains(sVoisin)){
                    this.parcours.add(sVoisin);
                    this.predecesseurs.put(sVoisin, sCourant);
                    fifo.add(sVoisin);
                }
            }
        }
    }

    public ArrayList<Case> adjacents(Case c) {
        ArrayList<Case> voisins = new ArrayList<>();
        int[][] directions = {{-1,0},{1,0},{0,-1},{0,1}}; // haut bas gauche droite
        int id;

        for (int[] dir : directions) {
            int nouvLig= carte.getLigne()+dir[0];
            int nouvCol= carte.getColonne()+dir[1];
            if (nouvLig>=0 && nouvLig<this.carte.getLigne() && nouvCol>=0 && nouvCol<this.carte.getColonne()) {
                id= carte.getCarte()[nouvLig][nouvCol];
                if (id<20 || id>=30) { // dit que c'est pas un obstacle
                    voisins.add(new Case(nouvLig, nouvCol));
                }
            }
        }
        return voisins;
    }

    public ArrayList<Case> getParcours() {
        return parcours;
    }

    public Map<Case, Case> getPredecesseurs() {
        return predecesseurs;
    }

    public void setSource(Case source) {
        this.source = source;
        clear();
        algoBFS();
    }

    private void clear() {
        this.parcours.clear();
        this.predecesseurs.clear();
    }

}