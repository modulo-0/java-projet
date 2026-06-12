package models;

public class Pilote {
    private String nom;
    private int niveau;
    private Voiture voitureAssignee;

    public Pilote(String nom, int niveau) {
        this.nom = nom;
        this.niveau = niveau;
        this.voitureAssignee = null; // Pas de voiture au départ
    }

    public void monterDansVoiture(Voiture v) {
        this.voitureAssignee = v;
        System.out.println(nom + " monte dans la " + v.getMarque() + " " + v.getModele());
    }

    public void conduire() {
        if (voitureAssignee == null) {
            System.out.println(nom + " n'a pas de voiture pour conduire !");
            return;
        }

        System.out.println("\n--- " + nom + " commence à conduire ---");
        voitureAssignee.demarrer();
        
        // Accélération basée sur le niveau (plus le niveau est haut, plus il accélère)
        for (int i = 0; i < niveau; i++) {
            voitureAssignee.accelerer();
        }
    }

    public void afficherStatus() {
        if (voitureAssignee != null) {
            System.out.println("Pilote : " + nom + " (Niveau " + niveau + ") conduit une " + voitureAssignee.getMarque());
        } else {
            System.out.println("Pilote : " + nom + " est à pied.");
        }
    }

    // Getters
    public String getNom() { return nom; }
    public int getNiveau() { return niveau; }
}
