package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;

public class Jeu {
    private IntegerProperty or;
    private ObservableList<Piege> listePieges;
    private ObservableList<Ennemi> listeEnnemis;
    private static final int OR_INITIAL = 200;
    private Carte carte;
    private Piege piegeSelectionne;
    private GestionnaireVagues gestionnaireVagues;
    private IntegerProperty vague;
    private int ennemisTues;

    public Jeu () {
        this.or = new SimpleIntegerProperty(OR_INITIAL);
        this.vague = new SimpleIntegerProperty(1);
        this.listePieges = FXCollections.observableArrayList();
        this.listeEnnemis = FXCollections.observableArrayList();
        this.carte = new Carte();
        this.gestionnaireVagues = new GestionnaireVagues();
        this.ennemisTues = 0;
    }

        public ObservableList<Piege> getListePieges() {
            return this.listePieges;
        }

        public ObservableList<Ennemi> getListeEnnemis() {
            return this.listeEnnemis;
        }

    //à la mort d'un ennemi
    public void ajouterOr(int valeur){
        if (valeur>0) {
            this.or.set(this.or.get() + valeur);
        } else {
            System.out.println("valeur invalide");
        }
    }

    public void depenserOr(int valeur){
        if(or.get() >= valeur) {
            or.set(or.get()-valeur);
        }
    }

    public boolean caseOccupee(int ligne, int colonne){
        boolean caseOcc = false;
        int i=0;
        while (i < listePieges.size() && !caseOcc) {
            if (listePieges.get(i).getX() == colonne && listePieges.get(i).getY() == ligne) {
                caseOcc = true;
            }
            i++;
        }
        return caseOcc;
    }

    public boolean tenterPlacerPiege(String type, int col, int lig, FabriqueInstance fabriquePiege) {
        if (caseOccupee(lig, col) || !getCarte().peutPoserPiege(col * 32, lig * 32)) {
            return false;
        }
        int cout = fabriquePiege.getCoutPour(type);
        if (getOr().get() < cout) {
            return false;
        }

        Piege nouveauPiege = fabriquePiege.creerInstancePiege(type, col * 32.0, lig * 32.0);
        if (nouveauPiege != null) {
            // plus besoin de setX/setY, c'est déjà dans le constructeur !
            ajouterPiege(nouveauPiege);
            depenserOr(cout);
            return true;
        }
        return false;
    }

    public void ajouterPiege(Piege p){
        listePieges.add(p);
    }

    public void ajouterEnnemi(Ennemi e){
        listeEnnemis.add(e);
    }

    public void retirerPiege(Piege p){
        listePieges.remove(p);
    }

    /*public void retirerEnnemi(Ennemi e){
        listeEnnemis.remove(e);
    }*/

    public void mettreAJour() {
        // 1. Ennemis bougent
        for (int i = 0; i < listeEnnemis.size(); i++) {
            Ennemi e = listeEnnemis.get(i);
            if (e != null) {
                e.mouvementAutoVersObjctif();
            }
        }

        // 2. Pièges attaquent uniquement les ennemis vivants
        ArrayList<Ennemi> ennemisVivants = new ArrayList<>();
        for (Ennemi e : listeEnnemis) {
            if (!e.estMort()) ennemisVivants.add(e);
        }
        for (Piege p : listePieges) {
            p.attaqueE(ennemisVivants);
        }

        // 3. Suppression des ennemis morts
        for (int i = 0; i < listeEnnemis.size(); i++) {
            Ennemi e = listeEnnemis.get(i);
            if (e.estMort()) {
                supprimerEnnemi(e);
                ajouterOr(e.getPrime());
                i--;
            }
        }

        // 4. Suppression des pièges détruits
        for (int i = 0; i < listePieges.size(); i++) {
            if (!listePieges.get(i).enPlace()) {
                retirerPiege(listePieges.get(i));
                i--;
            }
        }
//        ArrayList<Ennemi> ennemisList = new ArrayList<>(listeEnnemis);
//
//        for (int i = 0; i < listeEnnemis.size(); i++) {
//            Ennemi e = listeEnnemis.get(i);
//            if(e != null) {
//                e.mouvementAutoVersObjctif();
//                if (e.estMort()){
//                    supprimerEnnemi(e);
//                    ajouterOr(e.getPrime());
//                    i--;
//                }
//            }
//        }
//
//        for (int i = 0; i < listePieges.size(); i++) {
//            Piege p = listePieges.get(i);
//            p.attaqueE(ennemisList); // ← ajout
//            if (!p.enPlace()) {
//                retirerPiege(p);
//                i--;
//            }
//        }
    }

    public void passerAVagueSuivante() {
        this.vague.set(this.vague.get() + 1);
        System.out.println("Passage à la vague numéro : " + this.vague);
        this.gestionnaireVagues.vagueSuivante();
    }

    public boolean estPartieGagnee() {
        return this.gestionnaireVagues.vagueTerminee() && this.vague.get() >= this.gestionnaireVagues.getNbTotalVagues() /*&& this.listeEnnemis.isEmpty()*/;
    }

    /*public boolean estPartiePerdue() {
        return this.listeEnnemis;
    }*/

    public void supprimerEnnemi(Ennemi e) {
        listeEnnemis.remove(e);
        //ennemisTues++;
    }

    public void selectionnerPiege(Piege p) {
        this.piegeSelectionne = p;
        if (p != null) {
            System.out.println("Piège sélectionné" + " (Niveau " + p.getNiveau() + ")");
        }
    }

    public void deselectionner() {
        this.piegeSelectionne = null;
    }

    public void affichage(){
        for(int i=0; i<listePieges.size(); i++){
            Piege p = listePieges.get(i);
            System.out.println("cout : " + p.getCout() + " " + "niveau : " + p.getNiveau() + " " + "degat " + p.getDegat());
        }
    }

    public void AmeliorerPiege() {
        Piege piege = getPiegeSelectionne();
        if (piege != null) {
            int cout = piege.getCoutAmelioration();
            if (this.or.get() >= cout && piege.getNiveau() < 5) {
                depenserOr(cout);
                piege.amelioration();
            } else {
                System.out.println("Pas assez d'or pour améliorer !");
            }
            deselectionner();
        }
    }

    public void VendrePiege() {
        Piege piege = getPiegeSelectionne();
        if (piege != null) {
            ajouterOr(piege.prixVente());
            deselectionner();
            retirerPiege(piege);
        }
    }

    public int getXCase(Piege p) {
        int tailleTuile = carte.getTailleTuile();
        int col = (int) (p.getX() / tailleTuile);
        return col;
    }

    public int getYCase(Piege p) {
        int tailleTuile = carte.getTailleTuile();
        int lig = (int) (p.getY() / tailleTuile);
        return lig;
    }

    public Piege getPiegeSelectionne() {
        return this.piegeSelectionne;
    }

    public Piege getPiegeEn(int ligne, int colonne){
        int i=0;
        while(listePieges.size()>i && getXCase(listePieges.get(i))!=ligne && getYCase(listePieges.get(i))!=colonne) {
            i++;
        }
        if(i>=listePieges.size()){
            return null;
        }
        return listePieges.get(i);
    }

    public Piege getDernierPiegeAjoute() {
        if (this.listePieges.isEmpty()) {
            return null;
        }
        return this.listePieges.get(this.listePieges.size() - 1);
    }

    public IntegerProperty getOr(){
        return this.or;
    }

    public IntegerProperty getVague(){
        return this.vague;
    }

    public GestionnaireVagues getGestionnaireVagues() {
        return this.gestionnaireVagues;
    }

    public Carte getCarte() {
        return this.carte;
    }

    public void setOr(int valeur){
        this.or.set(valeur);
    }

    //public ArrayList<Piege> getListePieges(){return listePieges;}

    //public ArrayList<Ennemi> getListeEnnemis(){return listeEnnemis;}
}