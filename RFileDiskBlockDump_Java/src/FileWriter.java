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
 * Remarques : Gestionnaire d'écriture fichier - Respecte ISP (Interface Segregation)
 */

import java.io.*;

public class FileWriter {
    private static final String OUTPUT_FILE = "OUT.txt";
    private BufferedWriter writer;
    
    public FileWriter() {
        try {
            // Utiliser le nom complet pour éviter le conflit
            this.writer = new BufferedWriter(new java.io.FileWriter(OUTPUT_FILE));
        } catch (IOException e) {
            System.err.println("Erreur lors de l'ouverture du fichier " + OUTPUT_FILE);
            e.printStackTrace();
        }
    }
    
    /**
     * Écrit un bloc dans le fichier de sortie
     */
    public void writeBlockToFile(String[] blockData) {
        try {
            for (int i = 0; i < blockData.length && blockData[i] != null; i++) {
                writer.write(blockData[i]);
                writer.newLine(); // Ajouter un saut de ligne
            }
            writer.flush(); // Forcer l'écriture
        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture dans " + OUTPUT_FILE);
            e.printStackTrace();
        }
    }
    
    /**
     * Ferme le fichier proprement
     */
    public void close() {
        try {
            if (writer != null) {
                writer.close();
            }
        } catch (IOException e) {
            System.err.println("Erreur lors de la fermeture du fichier");
            e.printStackTrace();
        }
    }
}