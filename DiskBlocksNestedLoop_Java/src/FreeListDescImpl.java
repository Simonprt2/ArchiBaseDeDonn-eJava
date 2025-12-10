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
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FreeListDescImpl implements FreeList {
    private static final int BLOCK_SIZE = 10;
    private int freeListBlock;
    private String[] freeListData = new String[BLOCK_SIZE];
    
    public FreeListDescImpl(int freeListBlock) {
        this.freeListBlock = freeListBlock;
        loadFreeList();
    }
    
    /**
     * Détermine dynamiquement le chemin BDD en fonction du mode test
     */
    private String getBddPath() {
        // Vérifie si on est en mode test
        if ("true".equals(System.getProperty("test.mode")) || 
            System.getProperty("test.mode") != null) {
            return "TEST_BDD/";
        }
        return "BDD/";
    }
    
    private void loadFreeList() {
        try {
            String[] block = readBlock(freeListBlock);
            System.arraycopy(block, 0, freeListData, 0, BLOCK_SIZE);
        } catch (IOException e) {
            System.err.println("Erreur chargement FreeList: " + e.getMessage());
            // Initialiser avec un tableau vide en cas d'erreur
            freeListData = new String[BLOCK_SIZE];
        }
    }
    
    private void saveFreeList() {
        try {
            writeBlock(freeListBlock, freeListData);
        } catch (IOException e) {
            System.err.println("Erreur sauvegarde FreeList: " + e.getMessage());
        }
    }
    
    @Override
    public int getBlock() {
        for (int i = 0; i < BLOCK_SIZE; i++) {
            if (freeListData[i] != null && !freeListData[i].isEmpty() && !freeListData[i].equals("FF")) {
                try {
                    // Gérer le format "Bxx" ou "xx"
                    String blockStr = freeListData[i];
                    int block;
                    if (blockStr.startsWith("B")) {
                        block = Integer.parseInt(blockStr.substring(1));
                    } else {
                        block = Integer.parseInt(blockStr);
                    }
                    
                    freeListData[i] = null; // Marquer comme utilisé
                    saveFreeList();
                    return block;
                } catch (NumberFormatException e) {
                    continue;
                }
            }
        }
        throw new RuntimeException("Plus de blocs libres disponibles dans la FreeList");
    }
    
    @Override
    public void putBlock(int blockNumber) {
        if (blockNumber < 0) {
            return; // Ignorer les numéros invalides
        }
        
        for (int i = 0; i < BLOCK_SIZE; i++) {
            if (freeListData[i] == null || freeListData[i].isEmpty()) {
                freeListData[i] = "B" + blockNumber; // Format "Bxx"
                saveFreeList();
                System.out.println("DEBUG - Bloc B" + blockNumber + " remis dans FreeList");
                return;
            }
        }
        
        // Si la FreeList est pleine, c'est un problème !
        System.err.println("⚠️  FreeList pleine - impossible d'ajouter B" + blockNumber);
    }
    
    @Override
    public int getFreeBlockCount() {
        int count = 0;
        for (int i = 0; i < BLOCK_SIZE; i++) {
            if (freeListData[i] != null && !freeListData[i].isEmpty() && !freeListData[i].equals("FF")) {
                try {
                    // Gérer le format "Bxx" ou "xx"
                    String blockStr = freeListData[i];
                    if (blockStr.startsWith("B")) {
                        Integer.parseInt(blockStr.substring(1)); // Vérifie que c'est un nombre
                    } else {
                        Integer.parseInt(blockStr); // Vérifie que c'est un nombre
                    }
                    count++;
                } catch (NumberFormatException e) {
                    // Si ce n'est pas un nombre valide, ce n'est pas un bloc libre
                    continue;
                }
            }
        }
        return count;
    }
    
    private String[] readBlock(int blockNumber) throws IOException {
        String bddPath = getBddPath();
        String fileName = String.format(bddPath + "B%02d.txt", blockNumber);
        String[] block = new String[BLOCK_SIZE];
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            for (int i = 0; i < BLOCK_SIZE; i++) {
                String line = reader.readLine();
                block[i] = (line != null) ? line : "";
            }
        }
        return block;
    }
    
    private void writeBlock(int blockNumber, String[] data) throws IOException {
        String bddPath = getBddPath();
        String fileName = String.format(bddPath + "B%02d.txt", blockNumber);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (int i = 0; i < BLOCK_SIZE; i++) {
                writer.write(data[i] != null ? data[i] : "");
                writer.newLine();
            }
        }
    }
}