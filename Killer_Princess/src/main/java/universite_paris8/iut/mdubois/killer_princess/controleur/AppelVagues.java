package universite_paris8.iut.mdubois.killer_princess.controleur;

import javafx.scene.layout.Pane;
import universite_paris8.iut.mdubois.killer_princess.modele.*;

import java.util.ArrayList;

public class AppelVagues {
    private Jeu partie;
    private GestionnaireVagues gestionnaireVagues;
    private FabriqueInstance fabriqueEnnemis;
    private Pane pan;

    public AppelVagues(Jeu partie, Pane pan) {
        this.partie = partie;
        this.pan = pan;
        this.gestionnaireVagues = partie.getGestionnaireVagues();
        this.fabriqueEnnemis = new FabriqueInstance(partie);
    }

    public ArrayList<Ennemi> spawnUnGroupe() {
        GroupeParVague groupeMetier = partie.getGestionnaireVagues().getVagueActuelle().appelrochainGroupe();

        if (groupeMetier == null) {
            if (gestionnaireVagues.vagueTerminee()) {
                gestionnaireVagues.vagueSuivante();
            }
            return null;
        }

        ArrayList<Ennemi> ennemisCrees = new ArrayList<>();

        for (String type : groupeMetier.getTypesEnnemis()) {
            int minLigne = 1;
            int maxLigne = 21;
            int caseDepartY = minLigne + (int) (Math.random() * ((maxLigne - minLigne) + 1));

            int caseDepartX = 800;
            int tailleTuile = 32;

            // Conversion en pixels
            int pixelX = caseDepartX * tailleTuile;
            int pixelY = caseDepartY * tailleTuile;

            Ennemi nouveau = fabriqueEnnemis.creerInstanceEnnemi(type, pixelX, pixelY);
            partie.ajouterEnnemi(nouveau);

            ennemisCrees.add(nouveau);
        }
        return ennemisCrees;
    }
}