/**
 * TP n°2 V1 :
 *
 * Titre du TP : R File Disk Blocks Dump
 *
 * Date : 11/11/2025
 *
 * Nom : Pariat
 * Prénom : Simon
 * N° d'étudiant : 22106231
 *
 * email : simon.pariat@etu.u-paris.fr
 *
 * Remarques : Lecteur de blocs - Peut être étendu sans modification
 */

 
public class BlockReader {
    private static final String BLOCK_PATH = "R/";
    
    /**
     * Lit un bloc depuis le système de fichiers simulé
     */
    public String[] readBlock(String blockId) {
        String[] block = new String[10];
        
        // Simulation de lecture - dans la réalité, lire depuis Bxx.txt
        // Pour le TP, on simule avec des données factices
        for (int i = 0; i < 10; i++) {
            block[i] = generateBlockData(blockId, i);
        }
        
        return block;
    }
    
    /**
     * Génère des données simulées pour le bloc
     */
    private String generateBlockData(String blockId, int index) {
        // Simulation - à remplacer par la lecture réelle des fichiers Bxx.txt
        return String.format("%s%02d", blockId, index);
    }
}
