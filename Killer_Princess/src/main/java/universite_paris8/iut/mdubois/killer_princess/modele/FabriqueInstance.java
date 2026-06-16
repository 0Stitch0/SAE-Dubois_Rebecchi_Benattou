package universite_paris8.iut.mdubois.killer_princess.modele;

public class FabriqueInstance {
    private Jeu partie;

    public FabriqueInstance(Jeu partie) {
        this.partie = partie;
    }

    //Crée le piège
    public Piege creerInstancePiege(String type) {
        switch (type) {
            case "BARRICADE_BOIS":
                return new BarricadeBois();
            case "TOUR_ARCHERS":
                return new TourDarchers();
            case "CANON":
                return new Canon();
            case "DRAGON":
                return new Dragon();
            case "MAGMA":
                return new Magma();
            case "TRAPPE":
                return new Trappe();
            default:
                return null;
        }
    }

    // Pour le mode Survie, vérifie une valeur entre 2
    public boolean estEntre(int chiffre, int limiteBas, int limitHaut){
        return chiffre > limiteBas && chiffre <= limitHaut;
    }


    // Pour le mode Survie car choisit aléatoire appelé par le controleur
    public String retournerStringEnnemi (int chiffre){
        if (estEntre(chiffre, 1, 5))
            return "INVINCIBLE";
        if(estEntre(chiffre, 5, 15))
            return "PRINCE";
        if(estEntre(chiffre, 15, 35))
            return "SHREK";
        if(estEntre(chiffre, 35, 65))
            return "CHEVALIER";
        if (estEntre(chiffre, 65, 100))
            return "GOBELIN";
    return null;
    }

    public Ennemi creerInstanceEnnemi(String type, int x, int y) {
        switch (type) {
            case "GOBELIN":
                return new Gobelin(partie, x, y);
            case "CHEVALIER":
                return new Chevalier(partie, x, y);
            case "SHREK":
                return new Shrek(partie, x, y);
            case "PRINCE":
                return new Prince(partie, x, y);
            case "INVINCIBLE":
                return new Invincible(partie, x, y);
            default:
                return null;
        }
    }

    public int getCoutPour(String type) {
        Piege piegeTemporaire = this.creerInstancePiege(type);

        if (piegeTemporaire != null) {
            return piegeTemporaire.getCout();
        }
        return 0;
    }
}