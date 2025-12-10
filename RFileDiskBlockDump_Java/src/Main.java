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
 * Remarques : Implémentation du dump des blocs disques selon le modèle R
 */


public class Main {
    public static void main(String[] args) {
        DiskBlockManager manager = new DiskBlockManager();
        manager.dumpRToFile();
        System.out.println("Dump terminé avec succès");
    }
}
