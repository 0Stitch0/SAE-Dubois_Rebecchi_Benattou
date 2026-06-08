package universite_paris8.iut.mdubois.killer_princess.Controleur;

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

    public Ennemi spawnUnEnnemi() {
        String typeEnnemi = gestionnaireVagues.appelProEnnemi();
        System.out.println(gestionnaireVagues.getVagueActuelle().getEnnemis().size());

        if (typeEnnemi == null) {
            if (gestionnaireVagues.vagueTerminee()) {
                gestionnaireVagues.vagueSuivante();
            }
            return null;
        }

        int minLigne = 1;
        int maxLigne = 21;
        int caseDepartY = minLigne + (int)(Math.random() * ((maxLigne - minLigne) + 1));

        int caseDepartX = 800;
        int tailleTuile = 32;

        // Conversion en pixels
        int pixelX = caseDepartX * tailleTuile;
        int pixelY = caseDepartY * tailleTuile;

        Ennemi nouveauMonstre = fabriqueEnnemis.creerInstanceEnnemi(typeEnnemi, pixelX, pixelY);

        partie.ajouterEnnemi(nouveauMonstre);
        vuePiege.getImagePour(typeEnnemi);

        return nouveauMonstre;
    }
}