import models.Voiture;
import models.Pilote;

public class Main {
    public static void main(String[] args) {
        System.out.println("🏎️ Mise à jour du Simulateur : Pilotes et Moteurs 🏎️\n");

        // 1. Création des objets
        Voiture maFerrari = new Voiture("Ferrari", "SF90", 340, 50);
        Pilote pilote1 = new Pilote("Lewis", 5); // Niveau 5 (accélèrera 5 fois)
        Pilote pilote2 = new Pilote("Max", 3);   // Niveau 3 (accélèrera 3 fois)

        // 2. Test de sécurité du moteur (doit échouer car moteur éteint)
        System.out.println("--- Test de sécurité (Moteur éteint) ---");
        maFerrari.accelerer(); 
        System.out.println();

        // 3. Premier pilote monte et conduit
        pilote1.monterDansVoiture(maFerrari);
        pilote1.conduire();
        maFerrari.afficherInfos();

        // 4. Test d'arrêt moteur (doit échouer car vitesse > 0)
        System.out.println("\n--- Tentative d'arrêt du moteur en roulant ---");
        maFerrari.arreter();

        // 5. Freinage et arrêt
        System.out.println("\n--- Arrêt complet du véhicule ---");
        maFerrari.freiner(250); // Devrait mettre la vitesse à 0
        maFerrari.arreter();    // Devrait fonctionner maintenant
        maFerrari.afficherInfos();

        // 6. Changement de pilote
        System.out.println("\n--- Changement de Pilote ---");
        pilote2.monterDansVoiture(maFerrari);
        pilote2.conduire();
        maFerrari.afficherInfos();
    }
}
