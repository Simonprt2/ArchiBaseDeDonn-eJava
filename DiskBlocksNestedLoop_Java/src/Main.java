// Fichier: MainV3.java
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
 * Remarques : Programme principal pour TP3 - Point d'entrée de l'application
 */
public class Main {
    
    /**
     * Point d'entrée principal de l'application
     * Initialise le gestionnaire de blocs et exécute la jointure
     * @param args Arguments de ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        System.out.println("Démarrage du TP3 - Disk Blocks Nested Loop");
        
        // Créer et exécuter le gestionnaire de jointure
        DiskBlockManager manager = new DiskBlockManager();
        manager.executeNestedLoopJoin();
            
        // Afficher les métriques de performance
        System.out.println("✅ Jointure terminée avec succès");
        System.out.println("📊 Compteur E/S (cptIO): " + manager.getCptIO());
        System.out.println("💾 Résultat dumpé dans RSDump.txt");
    }
}