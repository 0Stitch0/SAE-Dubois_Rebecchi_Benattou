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

    @Test
    void reconnecte() {
    }

    @Test
    void deconnecte() {
    }

    @Test
    void estDeconnecte() {
    }

    @Test
    void adjacents() {
    }

    @Test
    void poseObstacles() {
    }

    @Test
    void peutPoserPiege() {
    }
}