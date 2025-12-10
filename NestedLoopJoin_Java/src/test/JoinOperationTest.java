/**
* TP n° 1 V n° 1 :
*
* Titre du TP : Nested Loop join
*
* Date : 2/11/2025
*
* Nom : Pariat
* Prénom : Simon
* N° d'étudiant : 22106231
*
* email : simon.pariat@etu.u-paris.fr
*
* Remarques :
*/

import model.JoinOperation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de tests unitaires pour JoinOperation.
 * Approche TDD : on teste des cas simples et progressifs.
 */
public class JoinOperationTest {

    @Test
    public void testEmptyJoin() {
        char[] R = {};
        char[] S = {};
        char[] expected = {};
        assertArrayEquals(expected, JoinOperation.join(R, S),
                "La jointure de deux tableaux vides doit être vide");
    }

    @Test
    public void testSimpleJoin() {
        char[] R = {'A', 'B', 'C'};
        char[] S = {'C', 'D', 'E'};
        char[] expected = {'C'};
        assertArrayEquals(expected, JoinOperation.join(R, S),
                "La jointure doit contenir l'élément commun 'C'");
    }

    @Test
    public void testMultipleMatches() {
        char[] R = {'A', 'B', 'C', 'D'};
        char[] S = {'C', 'A', 'E'};
        char[] expected = {'A', 'C'};
        assertArrayEquals(expected, JoinOperation.join(R, S),
                "La jointure doit contenir A et C");
    }

    @Test
    public void testNoMatch() {
        char[] R = {'A', 'B', 'C'};
        char[] S = {'X', 'Y', 'Z'};
        char[] expected = {};
        assertArrayEquals(expected, JoinOperation.join(R, S),
                "Aucun élément ne correspond, résultat vide attendu");
    }

    @Test
    public void testIdenticalArrays() {
        char[] R = {'A', 'B', 'C'};
        char[] S = {'A', 'B', 'C'};
        char[] expected = {'A', 'B', 'C'};
        assertArrayEquals(expected, JoinOperation.join(R, S),
                "Si R = S, le résultat doit contenir tous les éléments");
    }

    @Test
    public void testOrderDoesNotMatter() {
        char[] R = {'A', 'B', 'C'};
        char[] S = {'C', 'B', 'A'};
        char[] expected = {'A', 'B', 'C'};
        assertArrayEquals(expected, JoinOperation.join(R, S),
                "L'ordre n'a pas d'importance dans la jointure");
    }

    @Test
    public void testPartialOverlap() {
        char[] R = {'A', 'B', 'C', 'D', 'E'};
        char[] S = {'E', 'F', 'G', 'A'};
        char[] expected = {'A', 'E'};
        assertArrayEquals(expected, JoinOperation.join(R, S),
                "La jointure doit contenir les deux éléments communs");
    }
}

