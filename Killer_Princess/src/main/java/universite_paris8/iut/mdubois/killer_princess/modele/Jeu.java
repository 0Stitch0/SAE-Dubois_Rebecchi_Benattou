package universite_paris8.iut.mdubois.killer_princess.modele;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;

import static universite_paris8.iut.mdubois.killer_princess.modele.Carte.tailleTuile;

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
    private Case porte;
    private final int x_Porte;
    private final int y_Porte;
    private int modeJeu;

    public Jeu (int modeJeu, Carte carte) {
        this.or = new SimpleIntegerProperty(OR_INITIAL);
        this.vague = new SimpleIntegerProperty(1);
        this.listePieges = FXCollections.observableArrayList();
        this.listeEnnemis = FXCollections.observableArrayList();
        this.gestionnaireVagues = new GestionnaireVagues();
        this.carte = carte;
        this.ennemisTues = 0;
        this.modeJeu = modeJeu;
        porte = carte.trouverTuile(100);
        this.x_Porte = porte.getColonne()*tailleTuile;
        this.y_Porte = porte.getLigne()*tailleTuile;
    }

    //Vérifie si la case actuelle est déjà occupée par un autre piège
    public boolean caseOccupee(int ligne, int colonne) {
        boolean caseOcc = false;

        int i = 0;

        //Boucle qui parcourt les pièges un par un.
        //Elle s'arrête si on a fait le tour de la liste OU si on a trouvé un piège sur la case
        while (i < listePieges.size() && !caseOcc) {

            //On vérifie si le piège actuel (à l'index i) a les mêmes coordonnées que celles passées en paramètre.
            if (listePieges.get(i).getX() == colonne && listePieges.get(i).getY() == ligne) {
                caseOcc = true;         //Si on trouve un piège, on retourne vrai (la case est bien occupée)
            }

            i++;
        }
        //On renvoie le résultat final (true si occupée, false si libre)
        return caseOcc;
    }

    //fonction booléenne qui crée un piège à une certaine coordonnée si c'est possible
    public boolean tenterPlacerPiege(String type, int col, int lig, FabriqueInstance fabriquePiege) {
        //Retourne faux si la case est occupée ou si la case n'est ni de l'herbe ni à l'intérieur du plateau
        if (caseOccupee(lig, col) || !getCarte().peutPoserPiege(col *tailleTuile, lig * tailleTuile, type)) {
            return false;
        }

        //Retourne faux si le coût est supérieur au crédit du joueur
        int cout = fabriquePiege.getCoutPour(type);
        if (getOr().get() < cout) {
            return false;
        }

        //retourne vrai si le piège n'est pas null
        Piege nouveauPiege = fabriquePiege.creerInstancePiege(type);
        if (nouveauPiege != null) {
            nouveauPiege.setX(col);         //lui attribue ses coordonnées
            nouveauPiege.setY(lig);
            ajouterPiege(nouveauPiege);     //l'ajoute à la liste de pièges
            depenserOr(cout);           //dépense son coût
            return true;
        }

        return false;
    }

    //méthode qui met à jour le jeu et les listes de pièges et ennemis
    public void mettreAJour() {
        //pour les ennemis
        for (int i = 0; i < listeEnnemis.size(); i++) {
            Ennemi e = listeEnnemis.get(i);

            if(e != null) {
                //fait avancer l'ennemi si il n'est pas null
                e.mouvementAutoVersObjctif();

                //si l'ennemi est mort on le retire de la liste et ajout sa prime au crédit du joueur
                if (e.estMort()) {
                    retirerEnnemi(e);
                    ajouterOr(e.getPrime());
                    ennemisTues++;
                    i--;
                }
            }
        }

        //System.out.println(carte.trouverTuile(100));
        //pour les pièges
        for (int i = 0; i < listePieges.size(); i++) {
            Piege p = listePieges.get(i);

            //si le piège est "detruit" on le retire de la liste
            if (p!=null && !p.enPlace()) {
                retirerPiege(p);
                i--;
            }
        }
    }

    public void passerAVagueSuivante() {
        this.vague.set(this.vague.get() + 1);       //passe l'attribut vague à la vague au dessus (change le numéro)
        System.out.println("Passage à la vague numéro : " + this.vague);
        this.gestionnaireVagues.vagueSuivante();        //appel la fonction du gestionnaire de Vague pour passer à la vague suivante (change la vague)
    }

    public void AmeliorerPiege() {
        Piege piege = getPiegeSelectionne();

        if (piege != null) {
            int cout = piege.getCoutAmelioration();
            if (this.or.get() >= cout && piege.getNiveau() < piege.getNivMax()) {   //si l'or possédé est suffisant et que les piège n'a pas atteint son niveau max
                depenserOr(cout);       //crédite le prix de l'amélioration
                piege.amelioration();       //améliore le piège
            } else {
                System.out.println("Pas assez d'or pour améliorer !");
            }
            deselectionner();
        }
    }

    public void VendrePiege() {
        Piege piege = getPiegeSelectionne();

        if (piege != null) {        //si le piège n'est pas null
            ajouterOr(piege.prixVente());       //ajoute au crédit du joueur le prix de la vente
            deselectionner();
            retirerPiege(piege);            //retire le piège de la liste
        }
    }

    public Ennemi trouverEnnemiLePlusProche(){
        Ennemi plusProche = null;
        //S'il y a un ennemi en jeu
        if (!this.listeEnnemis.isEmpty()) {
            double distanceMin = Double.MAX_VALUE;      //initialisation de la distance min à beaucoup

            //parcours la liste d'ennemis et trouve leur case
            for (Ennemi e : this.listeEnnemis) {
                int col = (int) (e.getX() / tailleTuile);
                int lig = (int) (e.getY() / tailleTuile);
                Case caseEnnemi = this.carte.getCaseAlgo(col, lig);

                if (caseEnnemi != null) {
                    //BFS depuis la porte vers l'ennemi
                    Bfs bfs = new Bfs(this.carte, porte);
                    ArrayList<Case> chemin = bfs.cheminVersSource(caseEnnemi);      //calcule du nombre de cases minimal pour le chemin

                    if (chemin != null && chemin.size() < distanceMin) {
                        distanceMin = chemin.size();
                        plusProche = e;
                    }
                }
            }
        }
        return plusProche;
    }

    public void declencherBouleDeFeu() {
        Ennemi plusProche = trouverEnnemiLePlusProche();

        //Si on a trouvé l'ennemi le plus proche
        if (plusProche != null /*&& ennemisTues>=5*/) {
            //On le "tue" en le retirant directement de la liste d'ennemis
            this.listeEnnemis.remove(plusProche);
            ajouterOr(plusProche.getPrime());       //on gagne l'argent de sa prime
            this.ennemisTues = 0;       //on remet le compteur d'ennemis tués à 0
        }
    }





    //CONDITION DE PARTIE GAGNÉE/PERDUE
    public boolean estPartieGagnee() {
        return this.gestionnaireVagues.vagueTerminee() && this.vague.get() >= this.gestionnaireVagues.getNbTotalVagues() && this.listeEnnemis.isEmpty();
    }

    public boolean estPartiePerdue() {
        if(listeEnnemis!=null){
            for(Ennemi e : listeEnnemis){
                if(e.getX() == x_Porte && e.getY()==y_Porte){
                    return true;
                }
            }
        }
        return false;
    }





    //GESTION DES LISTES
    public void ajouterPiege(Piege p){
        listePieges.add(p);
    }

    public void ajouterEnnemi(Ennemi e){
        listeEnnemis.add(e);
    }

    public void retirerPiege(Piege p){
        listePieges.remove(p);
    }

    public void retirerEnnemi(Ennemi e) {
        listeEnnemis.remove(e);
    }





    //Modifient les attributs de la classe Jeu
    public void selectionnerPiege(Piege p) {
        this.piegeSelectionne = p;
        if (p != null) {
            System.out.println("Piège sélectionné" + " (Niveau " + p.getNiveau() + ")");
        }
    }

    public void deselectionner() {
        this.piegeSelectionne = null;
    }

    //à la mort d'un ennemi
    public void ajouterOr(int valeur){
        if (valeur>0) {
            this.or.set(this.or.get() + valeur);
        } else {
            System.out.println("valeur invalide");
        }
    }

    //à l'achat d'un piège si le crédit est suffisant
    public void depenserOr(int valeur){
        if(or.get() >= valeur) {
            or.set(or.get()-valeur);
        }
    }





    //GETTERS ET SETTERS
    public ObservableList<Piege> getListePieges() {
        return this.listePieges;
    }

    public ObservableList<Ennemi> getListeEnnemis() {
        return this.listeEnnemis;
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

    public Piege getPiegeSelectionne() {
        return this.piegeSelectionne;
    }

    public void setOr(int valeur){
        this.or.set(valeur);
    }

    public int getModeJeu(){
        return this.modeJeu;
    }
}