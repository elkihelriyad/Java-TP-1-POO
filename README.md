# TP — Programmation Orientée Objet en Java

> Travaux Pratiques universitaires sur les fondamentaux de la **Programmation Orientée Objet (POO)** en Java.

---

## Description

Ce projet regroupe une série d'exercices pratiques (TP) réalisés dans le cadre d'un cours universitaire de Programmation Orientée Objet. Chaque exercice illustre un ou plusieurs concepts fondamentaux de la POO à travers des exemples concrets et progressifs en Java.

---

## Concepts POO abordés

| Concept | Description |
|---|---|
| **Classes & Objets** | Définition de classes et instanciation d'objets |
| **Attributs & Méthodes** | Déclaration et utilisation des membres d'une classe |
| **Constructeurs** | Initialisation des objets (avec et sans paramètres) |
| **Encapsulation** | Utilisation de `private`, `getters` et `setters` |
| **Composition** | Association d'objets (ex : `Etagere` contenant des `Livre`) |
| **Surcharge** | Définition de plusieurs constructeurs pour une même classe |

---

## Structure du projet

```
TP_OOP/
├── Exo1/
│   └── src/
│       ├── Personne.java       # Classe avec attributs et méthodes d'initialisation
│       └── Main.java           # Création et affichage d'objets Personne
├── Exo2/
│   └── src/
│       ├── Point.java          # Classe Point avec initialisation par valeur et par objet
│       └── Main.java
├── Exo3/
│   └── src/
│       ├── Point.java          # Classe Point avec constructeur paramétré
│       └── Main.java
├── Exo4/
│   └── src/
│       ├── Livre.java          # Classe Livre avec encapsulation et surcharge de constructeurs
│       ├── Etagere.java        # Classe Etagere gérant un tableau de Livre
│       └── Main.java
└── README.md
```

---

## Compilation et exécution

> **Prérequis :** JDK 8 ou supérieur installé sur votre machine.

### Avec la ligne de commande

```bash
# Exemple pour l'exercice 1
cd Exo1/src

# Compilation
javac *.java

# Exécution
java Main
```

Répétez les mêmes étapes pour chaque exercice (`Exo2`, `Exo3`, `Exo4`).

### Avec un IDE (IntelliJ IDEA)

Le projet est déjà configuré pour **IntelliJ IDEA** (fichiers `.iml` inclus).  
Il suffit d'ouvrir le dossier `TP_OOP/` en tant que projet et d'exécuter chaque `Main.java` directement depuis l'IDE.

---

## Technologies utilisées

- **Langage :** Java
- **JDK :** 8+
- **IDE :** IntelliJ IDEA
- **Build :** Aucun outil de build (compilation manuelle avec `javac`)

---

## Auteur

**Riyad EL KIHEL**  
Étudiant en Génie Informatique et Intelligence Artificielle — Travaux Pratiques POO  

---

*Projet académique — Tous droits réservés.*
