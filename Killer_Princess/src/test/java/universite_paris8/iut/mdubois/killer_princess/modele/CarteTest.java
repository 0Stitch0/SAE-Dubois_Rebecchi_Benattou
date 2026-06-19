package universite_paris8.iut.mdubois.killer_princess.modele;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CarteTest {

    private Carte carte1;
    private Carte carte2;

    // Pour ne pas la créer à chaque fois
    @BeforeEach
    void generationCarte(){
        carte1 = new Carte(1);
        carte2 = new Carte(2);
    }

    // Test la sélection des maps selon le booléan modeJeu
    @Test
    void testCarteMode(){
        // Mode 1
        int[][] tab1 = carte1.getCarte();
        int caseTest1 = tab1[0][0];
        assertEquals(10, caseTest1);

        // Mode 2
        int[][] tab2 = carte2.getCarte();
        int caseTest2 = tab2[0][0];
        assertEquals(21, caseTest2);
    }


    // test si les obstacles sont reconnus sur les 2 maps
    @Test
    void estObstacle() {
        assertTrue(carte1.estObstacle(7 * 32, 6 * 32, 32, 32));
        assertFalse(carte1.estObstacle(3 * 32, 0, 32, 32));
        assertTrue(carte2.estObstacle(0, 1 * 32, 32, 32));
        assertFalse(carte2.estObstacle(0, 2 * 32, 32, 32));
    }

    // Test si on peut trouver une tuile selon son indice et si ça renvoit nul si l'indice n'existe pas dans une map
    @Test
    void trouverTuile() {
        Case caseExistanteMap1 = carte1.trouverTuile(10);
        Case caseInexistanteMap1 = carte1.trouverTuile(99);
        Case caseExistanteMap2 = carte2.trouverTuile(21);
        Case caseInexistanteMap2 = carte2.trouverTuile(99);

        assertNotNull(caseExistanteMap1);
        assertNotNull(caseExistanteMap2);
        assertNull(caseInexistanteMap1);
        assertNull(caseInexistanteMap2);

    }

    // Pose sur un map que des obstacles et vérifie après chaque qu'il n'y a que des obstacles
    @Test
    void poseObstacles() {
        carte1.poseObstacles(100);
        carte2.poseObstacles(100);
        for (Case caseMap : carte1.getSommets()){
            assertTrue(carte1.estDeconnecte(caseMap));
        }
        for (Case caseMap : carte2.getSommets()){
            assertTrue(carte2.estDeconnecte(caseMap));
        }
    }

    // Test si on peut poser des pièges sur une map
    @Test
    void peutPoserPiege() {
        assertTrue(carte1.peutPoserPiege(3 * 32, 0, "BARRICADE"));
        assertFalse(carte1.peutPoserPiege(7 * 32, 6 * 32, "BARRICADE"));
        assertTrue(carte2.peutPoserPiege(2 * 32, 2 * 32, "BARRICADE"));
        assertFalse(carte2.peutPoserPiege(0, 1 * 32, "BARRICADE"));
    }
}