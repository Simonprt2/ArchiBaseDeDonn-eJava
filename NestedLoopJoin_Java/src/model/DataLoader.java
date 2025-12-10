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

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DataLoader {

    public static final int BLOCK_SIZE = 10; // taille max d’un bloc

    /**
     * Charge un fichier texte contenant une valeur (char) par ligne
     * et retourne un tableau de char de taille <= BLOCK_SIZE.
     */
    public static char[] loadFromFile(String filePath) throws IOException {
        char[] data = new char[BLOCK_SIZE];
        int index = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null && index < BLOCK_SIZE) {
                if (!line.isEmpty()) {
                    data[index++] = line.charAt(0);
                }
            }
        }

        // créer un tableau de la taille exacte lue
        char[] result = new char[index];
        int i = 0;
        while (i < index) {
            result[i] = data[i];
            i++;
        }

        return result;
    }
}