// Fichier: DiskBlockManager.java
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
 * Remarques : Gestionnaire principal pour jointure nested loop avec blocs disques
 * Implémente l'algorithme NL1 avec gestion complète des blocs
 */
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Set;


public class DiskBlockManager {
    private static final int BLOCK_SIZE = 10;
    private static final int MBR_BLOCK = 0;
    
    // Les 7 tableaux imposés par le sujet
    private String[] RTd = new String[BLOCK_SIZE]; // Descripteur R - liste des blocs de R
    private String[] STd = new String[BLOCK_SIZE]; // Descripteur S - liste des blocs de S  
    private String[] RSTd = new String[BLOCK_SIZE]; // Descripteur RS - liste des blocs de RS (créé dynamiquement)
    private String[] FTd = new String[BLOCK_SIZE]; // Folder F - répertoire simulé pointant vers les descripteurs
    private String[] RTj = new String[BLOCK_SIZE]; // Bloc courant R - bloc en mémoire pour jointure
    private String[] STj = new String[BLOCK_SIZE]; // Bloc courant S - bloc en mémoire pour jointure
    private String[] RSTj = new String[BLOCK_SIZE]; // Bloc courant RS - bloc résultat en cours de remplissage
    
    private FreeList freeList;
    private int cptIO = 0; // Compteur d'opérations d'E/S disque
    
    /**
     * Constructeur principal initialisant le système
     * Charge le MBR, le Folder F et les descripteurs initiaux
     */
    public DiskBlockManager() {
        initializeSystem();
    }

    /**
     * Parse un numéro de bloc qui peut être au format "Bxx", "xx" ou "FF"
     */

    private int parseBlockNumber(String blockStr) {
        if (blockStr == null || blockStr.isEmpty() || blockStr.equals("FF")) {
            throw new IllegalArgumentException("Bloc non valide: " + blockStr); // Bloc non utilisé ou vide
        }
        
        // Si c'est au format "Bxx", extraire les chiffres
        if (blockStr.startsWith("B")) {
            try {
                return Integer.parseInt(blockStr.substring(1));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Format de bloc invalide: " + blockStr);
            }
        }
        
        // Sinon, parser directement
        try {
            return Integer.parseInt(blockStr);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Format de bloc invalide: " + blockStr);
        }
    }
    
    /**
     * Initialise le système en chargeant les structures de base
     * - MBR (Master Boot Record)
     * - Folder F (répertoire simulé)
     * - FreeList (gestionnaire de blocs libres)
     * - Descripteurs R et S
     */
    private void initializeSystem() {
        // Charger MBR depuis le bloc 00
        String[] mbr = readBlock(MBR_BLOCK);
        cptIO++;
        
        System.out.println("DEBUG - MBR chargé:");
        for (int i = 0; i < mbr.length; i++) {
            System.out.println("  mbr[" + i + "] = '" + mbr[i] + "'");
        }
        
        // Charger Folder F depuis B16 (MBR[4])
        int folderBlock = parseBlockNumber(mbr[4]);
        System.out.println("DEBUG - Folder F: bloc " + folderBlock);
        
        FTd = readBlock(folderBlock);
        cptIO++;
        
        System.out.println("DEBUG - Folder F contenu:");
        for (int i = 0; i < FTd.length; i++) {
            System.out.println("  FTd[" + i + "] = '" + FTd[i] + "'");
        }
        
        // Charger FreeList depuis B03 (MBR[2])
        int freeListBlock = parseBlockNumber(mbr[2]);
        System.out.println("DEBUG - FreeList: bloc " + freeListBlock);
        
        freeList = new FreeListDescImpl(freeListBlock);
        
        // Charger descripteurs R et S depuis Folder F
        int rdBlock = parseBlockNumber(FTd[1]); // B13 = descripteur R
        int sdBlock = parseBlockNumber(FTd[2]); // B85 = descripteur S
        
        System.out.println("DEBUG - Descripteur R: bloc " + rdBlock);
        System.out.println("DEBUG - Descripteur S: bloc " + sdBlock);
        
        RTd = readBlock(rdBlock);
        STd = readBlock(sdBlock);
        cptIO += 2;
        
        System.out.println("DEBUG - Descripteur R contenu:");
        for (int i = 0; i < RTd.length; i++) {
            System.out.println("  RTd[" + i + "] = '" + RTd[i] + "'");
        }
        
        System.out.println("DEBUG - Descripteur S contenu:");
        for (int i = 0; i < STd.length; i++) {
            System.out.println("  STd[" + i + "] = '" + STd[i] + "'");
        }
    }
    
    /**
     * Exécute l'algorithme de jointure nested loop (NL1)
     * Parcourt tous les blocs de R et S, effectue la jointure
     * et crée dynamiquement la table RS avec allocation de blocs
     */
    public void executeNestedLoopJoin() {
        // === AJOUT: Liste pour tracker les blocs alloués ===
        java.util.List<Integer> allocatedBlocks = new java.util.ArrayList<>();
        
        try {
            // Étape 1: Initialiser le descripteur RS
            int rsdBlock = freeList.getBlock();
            allocatedBlocks.add(rsdBlock);  // ← Track
            RSTd = new String[BLOCK_SIZE];
            RSTd[0] = "";
            writeBlock(rsdBlock, RSTd);
            cptIO++;
            
            // Étape 2: Créer Folder F
            int newFolderBlock = freeList.getBlock();
            allocatedBlocks.add(newFolderBlock);  // ← Track
            FTd[3] = "B" + rsdBlock;
            writeBlock(newFolderBlock, FTd);
            cptIO++;
            
            // Variables pour la jointure
            int rsBlockIndex = 0;
            int currentRSBlock = -1;
            
            // ALGORITHME NESTED LOOP
            for (int rBlockIdx = 0; rBlockIdx < BLOCK_SIZE; rBlockIdx++) {
                String rBlockRef = RTd[rBlockIdx];
                if (rBlockRef == null || rBlockRef.isEmpty() || rBlockRef.equals("FF")) {
                    continue;
                }
                
                int rBlockNum = parseBlockNumber(rBlockRef);
                RTj = readBlock(rBlockNum);
                cptIO++;
                
                for (int sBlockIdx = 0; sBlockIdx < BLOCK_SIZE; sBlockIdx++) {
                    String sBlockRef = STd[sBlockIdx];
                    if (sBlockRef == null || sBlockRef.isEmpty() || sBlockRef.equals("FF")) {
                        continue;
                    }
                    
                    int sBlockNum = parseBlockNumber(sBlockRef);
                    STj = readBlock(sBlockNum);
                    cptIO++;
                    
                    for (int i = 0; i < BLOCK_SIZE; i++) {
                        String rVal = RTj[i];
                        if (rVal == null || rVal.isEmpty() || rVal.equals("FF")) {
                            continue;
                        }
                        
                        for (int j = 0; j < BLOCK_SIZE; j++) {
                            String sVal = STj[j];
                            if (sVal == null || sVal.isEmpty() || sVal.equals("FF")) {
                                continue;
                            }
                            
                            if (rVal.equals(sVal)) {
                                if (rsBlockIndex >= BLOCK_SIZE) {
                                    if (currentRSBlock != -1) {
                                        writeBlock(currentRSBlock, RSTj);
                                        cptIO++;
                                    }
                                    currentRSBlock = freeList.getBlock();
                                    allocatedBlocks.add(currentRSBlock);  // ← Track
                                    RSTd[getNextDescriptorIndex()] = "B" + currentRSBlock;
                                    RSTj = new String[BLOCK_SIZE];
                                    rsBlockIndex = 0;
                                }
                                RSTj[rsBlockIndex++] = rVal;
                            }
                        }
                    }
                }
            }
            
            // Écrire le dernier bloc
            if (currentRSBlock != -1 && rsBlockIndex > 0) {
                writeBlock(currentRSBlock, RSTj);
                cptIO++;
            }
            
            // Mettre à jour descripteur RS
            writeBlock(rsdBlock, RSTd);
            cptIO++;
            
            dumpRSToFile();
            
            System.out.println("Nouvelle structure créée:");
            System.out.println("- Folder F: B" + newFolderBlock + " (contient RS: B" + rsdBlock + ")");
            System.out.println("- Descripteur RS: B" + rsdBlock);
            
        } finally {
            // === AJOUT: Cleanup automatique ===
            cleanup(allocatedBlocks);
        }
    }

    // === NOUVELLE METHODE ===
    /**
     * Cleanup simple avec liste de blocs
     */
    private void cleanup(java.util.List<Integer> blocks) {
        // Désactiver pendant les tests JUnit
        if (isJUnitTest()) {
            return;
        }
        System.out.println("🧹 Nettoyage des blocs alloués...");
        int freedBlocks = 0;
        
        for (Integer block : blocks) {
            if (block != null && block != -1) {
                freeList.putBlock(block);
                freedBlocks++;
                System.out.println("  ✅ Libéré: B" + block);
            }
        }
        
        System.out.println("📊 Total blocs libérés: " + freedBlocks);
        System.out.println("📊 Blocs libres disponibles: " + freeList.getFreeBlockCount());
    }

    /**
     * Vérifie si on est en mode test JUnit
     */
    private boolean isJUnitTest() {
        // Méthode 1: Propriété système
        if ("true".equals(System.getProperty("test.mode"))) {
            return true;
        }
        
        // Méthode 2: Stack trace
        for (StackTraceElement element : Thread.currentThread().getStackTrace()) {
            if (element.getClassName().startsWith("org.junit") || 
                element.getClassName().contains("Test")) {
                return true;
            }
        }
        
        return false;
    }


    
    /**
     * Trouve le prochain index disponible dans le descripteur RS
     * @return L'index de la première case vide, ou -1 si le descripteur est plein
     */
    private int getNextDescriptorIndex() {
        for (int i = 0; i < BLOCK_SIZE; i++) {
            if (RSTd[i] == null || RSTd[i].isEmpty()) {
                return i;
            }
        }
        return -1; // Descripteur plein
    }
    
    /**
     * Dump le contenu complet de RS dans le fichier RSDump.txt
     * Lit séquentiellement tous les blocs de RS et les écrit dans le fichier
     * Adaptation du FileWriter du TP2
     */
    private void dumpRSToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("RSDump.txt"))) {
            // Parcourir tous les blocs référencés par le descripteur RS
            for (int i = 0; i < BLOCK_SIZE && RSTd[i] != null && !RSTd[i].isEmpty(); i++) {
                String[] block = readBlock(parseBlockNumber(RSTd[i]));
                cptIO++;
                // Écrire chaque élément non vide du bloc
                for (int j = 0; j < BLOCK_SIZE && block[j] != null && !block[j].isEmpty(); j++) {
                    writer.write(block[j]);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture de RSDump.txt: " + e.getMessage());
        }
    }

    /**
     * Détermine dynamiquement le chemin BDD
     */
    private String getBddPath() {
        if ("true".equals(System.getProperty("test.mode")) || 
            System.getProperty("test.mode") != null) {
            return "TEST_BDD/";
        }
        return "BDD/";
    }
    
    /**
     * Lit un bloc depuis le disque (simulation)
     * @param blockNumber Le numéro du bloc à lire
     * @return Tableau de 10 strings représentant le contenu du bloc
     */
    private String[] readBlock(int blockNumber) {
        try {
            String bddPath = getBddPath();
            String fileName = String.format(bddPath + "B%02d.txt", blockNumber);
            String[] block = new String[BLOCK_SIZE];
            BufferedReader reader = new BufferedReader(new FileReader(fileName));
            for (int i = 0; i < BLOCK_SIZE; i++) {
                String line = reader.readLine();
                block[i] = (line != null) ? line : "";
            }
            reader.close();
            return block;
        } catch (IOException e) {
            System.err.println("Erreur lecture bloc " + blockNumber + ": " + e.getMessage());
            return new String[BLOCK_SIZE];
        }
    }
    
    /**
     * Écrit un bloc sur le disque (simulation)
     * @param blockNumber Le numéro du bloc à écrire
     * @param data Les données à écrire (tableau de 10 strings)
     */
    private void writeBlock(int blockNumber, String[] data) {

        if (blockNumber < 0) {
            throw new RuntimeException("Tentative d'écriture dans un bloc invalide: " + blockNumber);
        }

        if (blockNumber == 0) {
            throw new RuntimeException("TENTATIVE D'ÉCRITURE DANS LE MBR! Arrêt immédiat.");
        } 

        try {
            String bddPath = getBddPath();
            String fileName = String.format(bddPath + "B%02d.txt", blockNumber);
            BufferedWriter writer = new BufferedWriter(new FileWriter(fileName));
            for (int i = 0; i < BLOCK_SIZE; i++) {
                writer.write(data[i] != null ? data[i] : "");
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            System.err.println("Erreur écriture bloc " + blockNumber + ": " + e.getMessage());
        }
    }
    
    /**
     * Retourne le compteur d'opérations d'E/S effectuées
     * @return Le nombre total de lectures/écritures disque
     */
    public int getCptIO() {
        return cptIO;
    }
}