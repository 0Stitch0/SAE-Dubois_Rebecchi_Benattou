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
        assertTrue(carte1.estObstacle(0, 0, 32, 32));
        assertTrue(carte2.estObstacle(0, 0, 32, 32));
        assertFalse(carte1.estObstacle(0, 0, 32, 32));
        assertFalse(carte2.estObstacle(0, 0, 32, 32));
    }

    @Test
    void trouverTuile() {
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
    void getSommets() {
    }

    @Test
    void getCaseAlgo() {
    }

    @Test
    void getCaseBrute() {
    }

    @Test
    void testToString() {
    }

    @Test
    void getCarte() {
    }

    @Test
    void getTailleTuile() {
    }

    @Test
    void getColonne() {
    }

    @Test
    void getLigne() {
    }

    @Test
    void getListHitBox() {
    }

    @Test
    void getListPiegeHitBox() {
    }

    @Test
    void getCase() {
    }

    @Test
    void peutPoserPiege() {
    }
}