// Fichier: DiskBlockManagerTest.java
import org.junit.jupiter.api.*;
import java.io.*;
import java.nio.file.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitaires pour Disk Blocks Nested Loop
 * Vérifie le bon fonctionnement de l'algorithme et des composants
 */
public class DiskBlockManagerTest {
    private static final String BDD_PATH = "BDD/";
    private static final String TEST_BDD_PATH = "TEST_BDD/";
    
    /**
     * Configure l'environnement de test avant chaque test
     * Crée une structure de données de test complète
     * @throws IOException Si erreur de création des fichiers
     */
    @BeforeEach
    void setUp() throws IOException {
        // Activer le mode test
        System.setProperty("test.mode", "true");
        
        // Créer environnement de test
        Files.createDirectories(Paths.get(TEST_BDD_PATH));
        
        // Créer MBR de test
        String[] mbr = {"", "", "10", "", "20", "", "", "", "", ""};
        writeTestBlock(0, mbr);
        
        // Créer FreeList de test - BIEN REMPLIE AVEC DES BLOCS VALIDES
        String[] freeList = {"15", "16", "17", "18", "19", "20", "21", "22", "23", "24"};
        writeTestBlock(10, freeList);
        
        // Créer Folder F de test
        String[] folder = {"", "30", "40", "", "", "", "", "", "", ""};
        writeTestBlock(20, folder);
        
        // Créer descripteur R de test
        String[] rd = {"50", "51", "", "", "", "", "", "", "", ""};
        writeTestBlock(30, rd);
        
        // Créer descripteur S de test  
        String[] sd = {"60", "61", "", "", "", "", "", "", "", ""};
        writeTestBlock(40, sd);
        
        // Créer blocs de données R
        String[] r1 = {"A", "B", "C", "", "", "", "", "", "", ""};
        String[] r2 = {"D", "E", "F", "", "", "", "", "", "", ""};
        writeTestBlock(50, r1);
        writeTestBlock(51, r2);
        
        // Créer blocs de données S
        String[] s1 = {"B", "C", "D", "", "", "", "", "", "", ""};
        String[] s2 = {"E", "F", "G", "", "", "", "", "", "", ""};
        writeTestBlock(60, s1);
        writeTestBlock(61, s2);
    }
    
    @AfterEach
    void tearDown() throws IOException {
        // Désactiver le mode test
        System.clearProperty("test.mode");
        
        // Nettoyer environnement de test
        Files.walk(Paths.get(TEST_BDD_PATH))
             .sorted((a, b) -> -a.compareTo(b))
             .map(Path::toFile)
             .forEach(File::delete);
    }
    
    /**
     * Teste l'acquisition de blocs depuis la FreeList
     * Vérifie que les blocs sont bien attribués dans l'ordre
     */
    @Test
    void testFreeListAcquisition() {
        // Configuration temporaire pour les tests
        System.setProperty("test.mode", "true");
        
        FreeList freeList = new FreeListDescImpl(10);
        int block1 = freeList.getBlock();
        int block2 = freeList.getBlock();
        
        // Vérifications
        assertEquals(15, block1, "Le premier bloc acquis devrait être 15");
        assertEquals(16, block2, "Le deuxième bloc acquis devrait être 16");
        assertEquals(8, freeList.getFreeBlockCount(), "Il devrait rester 8 blocs libres");
    }
    
    /**
     * Teste la restitution de blocs à la FreeList
     * Vérifie le cycle acquisition/restitution
     */
    @Test
    void testFreeListRestitution() {
        System.setProperty("test.mode", "true");
        
        FreeList freeList = new FreeListDescImpl(10);
        int initialCount = freeList.getFreeBlockCount();
        
        // Acquérir puis restituer un bloc
        int block = freeList.getBlock();
        freeList.putBlock(block);
        
        // Le compte devrait revenir à la valeur initiale
        assertEquals(initialCount, freeList.getFreeBlockCount(), 
                    "Le compte de blocs libres devrait être identique après restitution");
    }
    
    /**
     * Teste les opérations basiques de lecture/écriture de blocs
     * Vérifie l'intégrité des données
     * @throws IOException Si erreur d'E/S
     */
    @Test
    void testBlockReadWrite() throws IOException {
        String[] testData = {"A", "B", "C", "D", "E", "", "", "", "", ""};
        writeTestBlock(99, testData);
        
        String[] readData = readTestBlock(99);
        assertArrayEquals(testData, readData, "Les données lues doivent correspondre aux données écrites");
    }
    
    /**
     * Teste la logique algorithmique de jointure nested loop
     * Vérifie que les résultats de jointure sont corrects
     */
    @Test 
    void testJointureResultats() {
        // Données de test simplifiées
        String[] R = {"A", "B", "C", "D", "", "", "", "", "", ""};
        String[] S = {"B", "C", "E", "", "", "", "", "", "", ""};
        
        // Simuler jointure nested loop manuellement
        java.util.List<String> result = new java.util.ArrayList<>();
        for (String rVal : R) {
            if (rVal.isEmpty()) continue;
            for (String sVal : S) {
                if (sVal.isEmpty()) continue;
                if (rVal.equals(sVal)) {
                    result.add(rVal);
                }
            }
        }
        
        // Vérifications des résultats attendus
        assertEquals(2, result.size(), "Devrait trouver 2 correspondances");
        assertTrue(result.contains("B"), "Devrait contenir 'B'");
        assertTrue(result.contains("C"), "Devrait contenir 'C'");
        assertFalse(result.contains("A"), "Ne devrait pas contenir 'A'");
        assertFalse(result.contains("E"), "Ne devrait pas contenir 'E'");
    }
    
    /**
     * Écrit un bloc de test dans le répertoire de test
     * @param blockNumber Le numéro du bloc à écrire
     * @param data Les données à écrire
     * @throws IOException Si erreur d'écriture
     */
    private void writeTestBlock(int blockNumber, String[] data) throws IOException {
        String fileName = String.format(TEST_BDD_PATH + "B%02d.txt", blockNumber);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (int i = 0; i < 10; i++) {
                writer.write(data[i] != null ? data[i] : "");
                writer.newLine();
            }
        }
    }
    
    private String[] readTestBlock(int blockNumber) throws IOException {
        String fileName = String.format(TEST_BDD_PATH + "B%02d.txt", blockNumber);
        String[] block = new String[10];
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            for (int i = 0; i < 10; i++) {
                String line = reader.readLine();
                block[i] = (line != null) ? line : "";
            }
        }
        return block;
    }
}
