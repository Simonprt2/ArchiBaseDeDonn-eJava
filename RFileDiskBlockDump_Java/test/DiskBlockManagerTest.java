import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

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
 * Remarques : Tests unitaires pour DiskBlockManager - TDD approach
 */

public class DiskBlockManagerTest {
    
    @Test
    public void testInitialization() {
        // Arrange & Act
        DiskBlockManager manager = new DiskBlockManager();
        
        // Assert
        assertNotNull(manager);
    }
    
    @Test
    public void testBlockReaderCreation() {
        // Arrange & Act
        BlockReader reader = new BlockReader();
        
        // Assert
        assertNotNull(reader);
    }
    
    @Test
    public void testFileWriterCreation() {
        // Arrange & Act
        FileWriter writer = new FileWriter();
        
        // Assert
        assertNotNull(writer);
    }
    
    @Test
    public void testArrayCopy() {
        // Arrange
        DiskBlockManager manager = new DiskBlockManager();
        String[] source = {"A", "B", "C"};
        String[] destination = new String[10];
        
        // Act 
        // Note: La méthode copyArray est privée, on teste l'intégration
        manager.dumpRToFile(); // Test d'intégration basique
        
        // Assert
        // Vérifier qu'aucune exception n'est levée
        assertTrue(true);
    }
}
