<!-- README.md for Projet APP1 - Simulateur de Robot Sauveteur -->

# 🤖 Projet APP1 — Simulateur de Robot Sauveteur

![Bannière du projet](assets/banner.png)

> **Résumé** — Application Java simple qui simule un robot sauveteur parcourant un terrain en grille, détectant des victimes et estimant la gravité de chaque cas. Affichage en console + fenêtres graphiques (`JOptionPane`). Multilingue (FR / EN / ES / AR).

---

## 📌 Table des matières
1. [Objectif](#-objectif-du-projet)  
2. [Fonctionnalités réalisées](#-fonctionnalités-réalisées)  
3. [Architecture & conception](#-architecture--conception)  
4. [Installation (prérequis)](#-installation-prérequis)  
5. [Structure du projet](#-structure-du-projet)  
6. [Exécution & exemples](#-exécution--exemples)  
7. [PlantUML / Algorigramme (générer image)](#-plantuml--algorigramme-générer-image)  
8. [Améliorations proposées](#-améliorations-proposées)  
9. [Bonnes pratiques / Tests](#-bonnes-pratiques--tests)  
10. [Auteurs & contact](#-auteurs--contact)

---

## 🎯 Objectif du projet
Ce projet académique a pour but de :
- Implémenter un simulateur de robot capable de parcourir un terrain (grille) et détecter des victimes ;
- Estimer la **gravité** de chaque victime (Léger / Moyen / Grave) ;
- Fournir un affichage console et des alertes graphiques (JOptionPane) ;
- Gérer la localisation (FR / EN / ES / AR) pour l’interface textuelle.

---

## ⚙️ Fonctionnalités réalisées
- Déplacement d’un robot sur la grille (parcours de la 1ère ligne, version de base).  
- Détection d’une victime à l’emplacement du robot (`terrain.hasVictime`).  
- Attribution aléatoire d’un niveau de gravité (0=Léger, 1=Moyen, 2=Grave).  
- Affichage console (`System.out.println`) + boîte de dialogue (`JOptionPane`) lors d’une détection.  
- Multilingue via `Langues.java` (choix langue FR/EN/ES/AR).  
- Possibilité de placer victimes manuellement ou aléatoirement (Variante 1 / Variante 2).  
- Suppression de la victime détectée pour éviter doublons.

---

## 🏗 Architecture & conception

### Diagramme conceptuel (suggestion)
Ajoute ici une image `assets/diagramme-classes.png` (UML simple) montrant :
- `SimulateurAPP1` (main)
- `Terrain` (victimes[][])
- `Robot` (ligne, colonne, direction)
- `Langues` (traductions)

> Exemple de capture à ajouter dans `assets/` : `diagramme-classes.png`  
> (Plus bas tu trouveras le code PlantUML pour générer ce diagramme localement.)

---

## 🛠 Installation (prérequis)
- **Java JDK 17** (OpenJDK / Temurin recommandé).  
- **Visual Studio Code** (optionnel mais recommandé) + Extension Pack for Java.  
- (Optionnel) Git pour versionner.

### Vérifier l’installation
Ouvre un terminal et tape :
```bash
java -version
javac -version
