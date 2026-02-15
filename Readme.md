# 🐾 Refuge Animal - Projet Java POO

## Description

Un système de gestion d'animaux dans un refuge.
Ce projet est un exercice pour pratiquer les concepts fondamentaux de la Programmation Orientée Objet (POO) en Java.

## Concepts pratiqués

- **Encapsulation** : attributs privés + getters/setters
- **Héritage** : Animal → Chien, Chat, Oiseau
- **Classes abstraites** et méthodes abstraites
- **Polymorphisme** : `faireDuBruit()` différent pour chaque animal
- **Collections** : `List<Animal>`

## Structure du projet

```
src/
├── Animal.java        # Classe abstraite mère
├── Chien.java         # Hérite d'Animal
├── Chat.java          # Hérite d'Animal
├── Oiseau.java        # Hérite d'Animal
├── Refuge.java        # Gère la liste des animaux
└── Main.java          # Point d'entrée pour tester
```

## Comment lancer

1. Cloner le dépôt
```bash
git clone https://github.com/fadel233/refuge-animal.git
```

2. Ouvrir le projet dans IntelliJ IDEA

3. Lancer `Main.java` (Maj + F10)

## Exemple de sortie

```
Rex a été ajouté au refuge.
Bella a été ajouté au refuge.
Minou a été ajouté au refuge.

=== Les animaux parlent ===
Rex fait : Wouf Wouf
Bella fait : Wouf Wouf
Minou fait : Miaou
Piou fait : Cui Cui

Nombre d'animaux au refuge : 5
```

## Technologies

- Java 25
- IntelliJ IDEA Community Edition

