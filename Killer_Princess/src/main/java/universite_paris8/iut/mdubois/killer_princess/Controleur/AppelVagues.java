package universite_paris8.iut.mdubois.killer_princess.Controleur;

import javafx.fxml.FXML;
import universite_paris8.iut.mdubois.killer_princess.modele.*;
import universite_paris8.iut.mdubois.killer_princess.vue.VuePiege;

public class AppelVagues {
    private Jeu partie;
    private GestionnaireVagues gestionnaireVagues;
    private FabriqueInstance fabriqueEnnemis;
    private VuePiege vuePiege;

    public AppelVagues(Jeu partie) {
        this.partie = partie;
        this.gestionnaireVagues = partie.getGestionnaireVagues();
        this.fabriqueEnnemis = new FabriqueInstance(partie);
        this.vuePiege = new VuePiege();
    }

    @FXML
    public Ennemi spawnUnEnnemi() {
        String typeEnnemi = gestionnaireVagues.appelProEnnemi();

        if (typeEnnemi == null) {
            if (gestionnaireVagues.vagueTerminee() && partie.getListeEnnemis().isEmpty()) {
                gestionnaireVagues.vagueSuivante();
            }
            return null;
        }

        int caseDepartX = 0;
        int caseDepartY = 3;
        int tailleTuile = 32;

        double pixelX = caseDepartX * tailleTuile;
        double pixelY = caseDepartY * tailleTuile;

        Ennemi nouveauMonstre = fabriqueEnnemis.creerInstanceEnnemi(typeEnnemi, caseDepartX, caseDepartY);

        partie.ajouterEnnemi(nouveauMonstre);
        vuePiege.getImagePour(typeEnnemi);

        return nouveauMonstre;
    }
}