package models;

public class Voiture {
    private String marque;
    private String modele;
    private double vitesseActuelle;
    private double vitesseMax;
    private double acceleration;
    private boolean moteurAllume; // Nouvel attribut : État du moteur

    public Voiture(String marque, String modele, double vitesseMax, double acceleration) {
        this.marque = marque;
        this.modele = modele;
        this.vitesseMax = vitesseMax;
        this.acceleration = acceleration;
        this.vitesseActuelle = 0.0;
        this.moteurAllume = false; // Moteur éteint par défaut
    }

    // Getters & Setters
    public String getMarque() { return marque; }
    public String getModele() { return modele; }
    public double getVitesseActuelle() { return vitesseActuelle; }
    public boolean isMoteurAllume() { return moteurAllume; }

    // Méthodes de gestion du moteur
    public void demarrer() {
        this.moteurAllume = true;
        System.out.println("Vroum ! Le moteur de la " + marque + " " + modele + " est allumé.");
    }

    public void arreter() {
        if (vitesseActuelle == 0) {
            this.moteurAllume = false;
            System.out.println("Le moteur de la " + marque + " " + modele + " est éteint.");
        } else {
            System.out.println("Impossible d'arrêter le moteur en roulant !");
        }
    }

    public void accelerer() {
        if (!moteurAllume) {
            System.out.println("Échec : Le moteur est éteint. Impossible d'accélérer.");
            return;
        }
        
        this.vitesseActuelle += this.acceleration;
        if (this.vitesseActuelle > this.vitesseMax) {
            this.vitesseActuelle = this.vitesseMax;
        }
        System.out.println(marque + " " + modele + " accélère... Vitesse : " + vitesseActuelle + " km/h");
    }

    public void freiner(double intensite) {
        this.vitesseActuelle -= intensite;
        if (this.vitesseActuelle < 0) {
            this.vitesseActuelle = 0;
        }
        System.out.println(marque + " " + modele + " freine... Vitesse : " + vitesseActuelle + " km/h");
    }

    public void afficherInfos() {
        String etatMoteur = moteurAllume ? "Allumé" : "Éteint";
        System.out.println("=== " + marque + " " + modele + " ===");
        System.out.println("Vitesse : " + vitesseActuelle + "/" + vitesseMax + " km/h");
        System.out.println("Moteur : " + etatMoteur);
        System.out.println("================================");
    }
}
