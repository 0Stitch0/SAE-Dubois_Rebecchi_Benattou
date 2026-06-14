//package universite_paris8.iut.mdubois.killer_princess.modele;
//
//import java.util.*;
//
////public class bfsCoter {
//}
//package universite_paris8.iut.mdubois.killer_princess.modele;
//
//import java.util.*;
//
//public class Bfs {
//
//    private Carte carte;
//    private Case source;
//    private List<Case> parcours;
//    private Map<Case, Case> predecesseurs;
//
//    public Bfs(Carte carte, Case source) {
//        this.carte        = carte;
//        this.source       = source;
//        this.parcours     = new ArrayList<>();
//        this.predecesseurs = new HashMap<>();
//        lancerBFS();
//    }
//
//    private void lancerBFS() {
//        parcours.clear();
//        predecesseurs.clear();
//
//        Queue<Case> fifo = new LinkedList<>();
//        fifo.add(source);
//        parcours.add(source);
//        predecesseurs.put(source, null);
//
//        while (!fifo.isEmpty()) {
//            Case courant = fifo.poll();
//
//            for (Case voisin : recupererVoisinsAccessibles(courant)) {
//                if (!parcours.contains(voisin)) {
//                    parcours.add(voisin);
//                    predecesseurs.put(voisin, courant);
//                    fifo.add(voisin);
//                }
//            }
//        }
//    }
//
//    private List<Case> recupererVoisinsAccessibles(Case c) {
//        List<Case> voisins = new ArrayList<>();
//        int[][] directions = { {-1, 0}, {1, 0}, {0, -1}, {0, 1} };
//
//        for (int[] d : directions) {
//            int nouvelleLigne   = c.donnerLigne()   + d[0];
//            int nouvelleColonne = c.donnerColonne() + d[1];
//
//            if (nouvelleLigne  >= 0 && nouvelleLigne  < carte.getLigne()
//                    && nouvelleColonne >= 0 && nouvelleColonne < carte.getColonne()) {
//
//                int idTuile = carte.getCase(nouvelleLigne, nouvelleColonne);
//                Case voisin = new Case(nouvelleLigne, nouvelleColonne, idTuile);
//
//                if (voisin.estAccessible()) {
//                    voisins.add(voisin);
//                }
//            }
//        }
//        return voisins;
//    }
//
//    public List<Case> calculerCheminVers(Case cible) {
//        List<Case> chemin = new ArrayList<>();
//
//        if (!predecesseurs.containsKey(cible)) {
//            return chemin;
//        }
//
//        Case courant = cible;
//        while (courant != null) {
//            chemin.add(courant);
//            courant = predecesseurs.get(courant);
//        }
//
//        Collections.reverse(chemin);
//        return chemin;
//    }
//
//    public Case trouverProchaineCaseVers(Case cible) {
//        List<Case> chemin = calculerCheminVers(cible);
//        if (chemin.size() < 2) return source;
//        return chemin.get(1);
//    }
//
//    public void deplacerSourceVers(Case nouvelleSource) {
//        this.source = nouvelleSource;
//        lancerBFS();
//    }
//
//    //utiliser par certain ennemi
//    //ducoup va faire un chemin de la où (point de spawn) et l'ennemi va passer
//    //sur des pieges et espace ou y a pas d'obstacle donc ennemi se "prend" tout sauf les obstacles
//    //du moment que chemin/tile dif de obstacle alors peut y aller ??
//
////sommet source = y et x = coordo de ennemie
////sommet cible = une tile en particulier pour le moment via un id special (a voir pour plusieur)
////grille = carte
////arraylist parcourt
//
////    private Case source, cible; //case cible c'est les tuiles avec id 100
////    private Carte carte;
////    private ArrayList<Case> parcours;
////    private Map<Case, Case> predecesseurs;
////
////    public Bfs(Carte carte, Case sourceCase){
////        source= sourceCase;//new Case(colDep,ligDep);
////        this.carte= carte;
////        parcours= new ArrayList<>();
////        predecesseurs= new HashMap<Case, Case>();
////        algoBFS();
////    }
////
////    private void algoBFS() {
////        LinkedList<Case> fifo = new LinkedList<>();
////        Case sCourant;
////        fifo.add(this.source);
////        parcours.add(this.source);
////        this.predecesseurs.put(this.source, null);
////        while(!fifo.isEmpty()){
////            sCourant=fifo.poll();
////            for(Case sVoisin : adjacents(sCourant)){
////                if(!parcours.contains(sVoisin)){
////                    this.parcours.add(sVoisin);
////                    this.predecesseurs.put(sVoisin, sCourant);
////                    fifo.add(sVoisin);
////                }
////            }
////        }
////    }
////
////    public ArrayList<Case> adjacents(Case c) {
////        ArrayList<Case>voisins = new ArrayList<>();
////        int[][] direction={{-1,0},{1,0},{0,-1},{0,1}}; // haut bas gauche droite
////        int id;
////
////        for (int[] dir : direction) {
////            int nouvLig= c.getLigne()+dir[0];
////            int nouvCol= c.getColonne()+dir[1];
////            if (nouvLig>=0 && nouvLig<this.carte.getLigne() && nouvCol>=0 && nouvCol<this.carte.getColonne()) {
////                id= carte.getCarte()[nouvLig][nouvCol];
////                if (id<20 || id>=30) { // dit que c'est pas un obstacle
////                    voisins.add(new Case(nouvLig, nouvCol));
////                }
////            }
////        }
////        return voisins;
////    }
////
////    public ArrayList<Case> chemVersCible(){
////        cible=caseCible();
////        ArrayList<Case> chemin = new ArrayList<>();
////        if(cible==null){
////            return null;
////        }
////        chemin.add(cible);
////        Case courant=cible;
////        while(predecesseurs.get(courant)!=null){
////            courant=predecesseurs.get(courant);
////            chemin.add(courant);
////        }
////        for(Case c : chemin){
////            System.out.println(c.getLigne() + "," + c.getColonne());
////        }
////        return chemin;
////    }
////
////    public Case caseCible(){
////        int[][] tab = carte.getCarte();
////        for(int i=0; i<tab.length; i++){
////            for(int j=0; j<tab[i].length; j++){
////                if(tab[i][j]==100){
////                    return new Case(i,j);
////                }
////            }
////        }
////        return null;
////    }
////
////    public ArrayList<Case> getParcours() {
////        return parcours;
////    }
////
////    public Map<Case, Case> getPredecesseurs() {
////        return predecesseurs;
////    }
////
////    private void clear() {
////        this.parcours.clear();
////        this.predecesseurs.clear();
////    }
//}