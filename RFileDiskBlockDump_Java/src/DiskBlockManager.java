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
 * Remarques : Gestionnaire de blocs disques - Respecte le principe SRP (Single Responsibility)
 */

public class DiskBlockManager {
    private static final int BLOCK_SIZE = 10;
    private static final int MBR_BLOCK_NUMBER = 0;
    private static final int DESCRIPTOR_INDEX = 2;
    
    private String[] Td = new String[BLOCK_SIZE]; // Tableau descripteur
    private String[] Tt = new String[BLOCK_SIZE]; // Tableau transfert
    
    private BlockReader blockReader;
    private FileWriter fileWriter;
    
    public DiskBlockManager() {
        this.blockReader = new BlockReader();
        this.fileWriter = new FileWriter();
    }
    
    /**
     * Méthode principale pour décharger le contenu de R dans OUT.txt
     */
    public void dumpRToFile() {
    try {
        loadMBR();
        loadDescriptor();
        processAllBlocks();
    } finally {
        // S'assurer que le fichier est fermé même en cas d'erreur
        fileWriter.close();
    }
}
    
    /**
     * Charge le MBR depuis le bloc 00
     */
    private void loadMBR() {
        String[] mbr = blockReader.readBlock("00");
        // Le MBR est chargé mais seul l'index 2 nous intéresse
        System.out.println("MBR chargé");
    }
    
    /**
     * Charge le descripteur Rd dans Td
     */
    private void loadDescriptor() {
        // Selon la documentation, le numéro du bloc descripteur est en MBR[2]
        // Pour la simulation, on suppose que c'est le bloc "Rd"
        String[] descriptorBlock = blockReader.readBlock("Rd");
        copyArray(descriptorBlock, Td);
    }
    
    /**
     * Traite tous les blocs listés dans le descripteur
     */
    private void processAllBlocks() {
        int blockIndex = 0;
        while (blockIndex < BLOCK_SIZE && Td[blockIndex] != null) {
            processBlock(Td[blockIndex]);
            blockIndex++;
        }
    }
    
    /**
     * Traite un bloc individuel
     */
    private void processBlock(String blockNumber) {
        if (blockNumber != null && !blockNumber.trim().isEmpty()) {
            String[] blockData = blockReader.readBlock(blockNumber);
            copyArray(blockData, Tt);
            fileWriter.writeBlockToFile(Tt);
        }
    }
    
    /**
     * Copie un tableau dans un autre - utilitaire de bas niveau
     */
    private void copyArray(String[] source, String[] destination) {
        for (int i = 0; i < BLOCK_SIZE && i < source.length; i++) {
            destination[i] = source[i];
        }
    }
}