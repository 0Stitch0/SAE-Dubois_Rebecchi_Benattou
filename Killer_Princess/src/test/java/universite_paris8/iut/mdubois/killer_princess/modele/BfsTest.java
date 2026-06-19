package universite_paris8.iut.mdubois.killer_princess.modele;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BfsTest {

    private Carte carte1;
    private Carte carte2;

    // Pour ne pas la créer à chaque fois
    @BeforeEach
    void generationCarte(){
        carte1 = new Carte(1);
        carte2 = new Carte(2);
    }

    @Test
    void cheminVersSource() {

        // Map 1
        Case source = carte1.getCaseAlgo(20, 0); // ← case (0,0)
        Case cible = carte1.getCaseAlgo(3, 0);

        Bfs bfs = new Bfs(carte1, source);
        ArrayList<Case> chemin = bfs.cheminVersSource(cible);

        assertEquals(cible, chemin.get(0));
        assertEquals(source, chemin.get(chemin.size() - 1));

        // Map 2

        Case source2 = carte2.getCaseAlgo(0, 2); // ← case (0,0)
        Case cible2 = carte2.getCaseAlgo(2, 2);

        Bfs bfs2 = new Bfs(carte2, source);
        ArrayList<Case> chemin2 = bfs.cheminVersSource(cible);

        assertEquals(cible, chemin2.get(0));
        assertEquals(source, chemin2.get(chemin2.size() - 1));

    }

    // test le fonctionnement et logique de getPredecesseur. "Tel qu'une source ne peut avoir de prédécesseur"
    @Test
    void getPredecesseurs() {

        Case source = carte1.getCaseAlgo(0, 0);
        Bfs bfs = new Bfs(carte1, source);

        Case caseMap= bfs.getParcours().get(1);

        assertNull(bfs.getPredecesseurs().get(source), "Impossibilté pour une source d'avoir un prédécesseur");
        assertNotNull(bfs.getPredecesseurs().get(caseMap), "test prédécesseur d'une case lambda");
    }

    // Test si on mettre un source. Test avec getPredecesseur car seule une source n'a pas de parent.
    @Test
    void setSource() {
        Case source1 = carte1.getCaseAlgo(0, 0);
        Bfs bfs = new Bfs(carte1, source1);
        Case source2 = carte1.getCaseAlgo(0, 1);
        bfs.setSource(source2);

        assertNull(bfs.getPredecesseurs().get(source2));
    }

    // Test la réinitialisation du BFS après setG() qui réinitialise une map
    @Test
    void testClear() {
        Case source = carte1.getCaseAlgo(0, 0);
        Bfs bfs = new Bfs(carte1, source);
        bfs.setG(carte1);

        assertFalse(bfs.getParcours().isEmpty());
    }
}