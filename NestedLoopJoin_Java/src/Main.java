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

import model.DataLoader;
import model.JoinOperation;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Programme principal :
 *  - Charge les données depuis R.txt et S.txt
 *  - Effectue la jointure via JoinOperation
 *  - Écrit le résultat dans RS.txt
 */

public class Main {

    private static final String FILE_R = "resources/R.txt";
    private static final String FILE_S = "resources/S.txt";
    private static final String OUTPUT_FILE = "RS.txt";

    public static void main(String[] args) {
        try {
            char[] R = DataLoader.loadFromFile(FILE_R);
            char[] S = DataLoader.loadFromFile(FILE_S);

            char[] RS = JoinOperation.join(R, S);

            writeResultToFile(RS, OUTPUT_FILE);
            System.out.println("✅ Résultat écrit dans " + OUTPUT_FILE);

        } catch (IOException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
    }

    /**
     * Écrit un tableau de caractères dans un fichier texte,
     * chaque caractère sur une ligne.
     **/
    private static void writeResultToFile(char[] data, String filePath) throws IOException {
        try (FileWriter writer = new FileWriter(filePath)) {
            for (int i = 0; i < data.length; i++) {
                writer.write(data[i] + "\n");
            }
        }
    }
}

