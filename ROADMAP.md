# Projet : Jeu de Course Automobile (Apprentissage POO Java)

Ce projet a pour but de mettre en pratique les concepts fondamentaux de la Programmation Orientée Objet (POO) en Java : Encapsulation, Héritage, Polymorphisme et Abstraction.

## 🏁 Étapes du Projet

1.  **Phase 1 : Fondations (La Voiture)**
    *   Définition des attributs de base.
    *   Mise en place des constructeurs.
    *   Implémentation des getters/setters (Encapsulation).
    *   Méthodes de comportement (accélérer, freiner).
2.  **Phase 2 : Le Pilote**
    *   Association entre un Pilote et une Voiture.
    *   Attributs de compétence (niveau de conduite).
3.  **Phase 3 : Le Circuit**
    *   Caractéristiques du terrain (longueur, difficulté).
4.  **Phase 4 : La Course (Logique métier)**
    *   Simulation de la course.
    *   Calcul des temps et classement.

---

## 🚗 Focus : Classe `Voiture`

La classe `Voiture` est située dans `models/Voiture.java`.

### Attributs (Privés)
*   `String marque` : Utilisé pour identifier la marque.
*   `String modele` : Utilisé pour identifier le modèle.
*   `double vitesseActuelle` : La vitesse instantanée.
*   `double vitesseMax` : La limite physique.
*   `double acceleration` : La valeur d'incrément de vitesse.
*   `boolean moteurAllume` : État du moteur (vrai si allumé, faux sinon).

### Méthodes à implémenter

#### 1. Constructeur
*   `Voiture(...)` : Initialise les attributs. `vitesseActuelle` est à 0 et `moteurAllume` est à `false` par défaut.

#### 2. Getters & Setters
*   Accès sécurisé. `setVitesseActuelle` vérifie les limites.

#### 3. Méthodes de comportement
*   `void demarrer()` : Passe `moteurAllume` à `true`.
*   `void arreter()` : Passe `moteurAllume` à `false` (seulement si `vitesseActuelle` est 0).
*   `void accelerer()` : Ajoute `acceleration` à `vitesseActuelle` **UNIQUEMENT** si `moteurAllume` est vrai.
*   `void freiner(double intensite)` : Réduit la vitesse.
*   `void afficherInfos()` : Affiche l'état complet y compris si le moteur tourne.

---

## 👤 Phase 2 : La Classe `Pilote`

La classe `Pilote` est située dans `models/Pilote.java`.

### Attributs (Privés)
*   `String nom` : Le nom du pilote.
*   `int niveau` : Niveau d'expérience (influence potentiellement les performances).
*   `Voiture voitureAssignee` : L'objet `Voiture` que le pilote conduit (Association entre classes).

### Méthodes à implémenter

#### 1. Constructeur
*   `Pilote(String nom, int niveau)` : Crée un pilote sans voiture au départ.

#### 2. Comportement
*   `void monterDansVoiture(Voiture v)` : Assigne une voiture au pilote.
*   `void conduire()` : Fait démarrer la voiture et accélérer plusieurs fois.
*   `void afficherStatus()` : Affiche qui conduit quelle voiture.

---

## 🚀 Prochaines Étapes
1. Créer le fichier `Voiture.java` dans le dossier `models`.
2. Créer le fichier `Main.java` pour tester l'instanciation et les méthodes.
