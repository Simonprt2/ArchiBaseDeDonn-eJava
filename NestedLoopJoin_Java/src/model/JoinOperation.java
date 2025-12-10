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

package model;

public class JoinOperation {

    /**
     * Effectue une jointure simple entre deux tableaux R et S :
     * retourne les valeurs présentes dans les deux.
     * Hypothèse : pas de doublons dans R ni S.
     */
    public static char[] join(char[] R, char[] S) {
        char[] RS = new char[DataLoader.BLOCK_SIZE];
        int index = 0;
        int i = 0;

        while (i < R.length) {
            int j = 0;
            while (j < S.length) {
                if (R[i] == S[j]) {
                    RS[index] = R[i];
                    index++;
                }
                j++;
            }
            i++;
        }

        // Copie du résultat exact
        char[] result = new char[index];
        int k = 0;
        while (k < index) {
            result[k] = RS[k];
            k++;
        }

        return result;
    }
}

