// Fichier: FreeList.java
/**
 * TP n°3 V1 :
 *
 * Titre du TP : Disk Blocks Nested Loop
 *
 * Date : 28/11/2025
 *
 * Nom : Pariat
 * Prénom : Simon  
 * N° d'étudiant : 22106231
 *
 * email : simon.pariat@etu.u-paris.fr
 *
 * Remarques : Interface FreeList pour gestion blocs libres
 */
public interface FreeList {
    
    /**
     * Acquiert un bloc libre depuis la liste des blocs disponibles
     * @return Le numéro du bloc acquis, ou -1 si aucun bloc disponible
     */
    int getBlock();
    
    /**
     * Restitue un bloc utilisé dans la liste des blocs libres
     * @param blockNumber Le numéro du bloc à libérer
     */
    void putBlock(int blockNumber);
    
    /**
     * Retourne le nombre de blocs libres disponibles
     * @return Le compte des blocs libres
     */
    int getFreeBlockCount();
}