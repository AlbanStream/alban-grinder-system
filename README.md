# Alban Grinder System

Module Minecraft Forge 1.12.2 ajoutant un système de grinder standalone.

Ce module a été conçu pour être utilisé de manière indépendante, puis intégré dans un core plus large côté serveur.

---

## Fonctionnalités

- Grinder en item utilisable
- GUI personnalisée
- 3 slots d’entrée + 1 slot de sortie
- Inventaire interne sauvegardé en NBT
- Système de transformation d’items
- Délai de traitement configurable
- États visuels dynamiques :
   - `grinder_vide`
   - `grinder_charge`
   - `grinder_plein`
- Blocage de l’ouverture pendant le traitement
- Configuration client / serveur
- Priorité serveur avec synchronisation à la connexion

---

## Version

- **Minecraft** : 1.12.2
- **Forge** : 14.23.5.2859
- **Module** : AlbanGrinder
- **Version** : 1.0

---

## Configuration

Le module génère automatiquement :

- `config/alban/core.cfg`
- `config/alban/grinder.cfg`

### Core
Contient les paramètres globaux :
- nom du creative tab
- message de blocage pendant le grind

### Grinder
Contient les paramètres du système :
- positions du GUI
- positions des slots
- item(s) autorisé(s) en entrée
- item de sortie
- temps de traitement
- quantité maximale produite
- chance de production

---

## Comportement du grinder

- Le joueur place les items dans les slots d’entrée
- Le joueur clique sur le bouton de grind
- Le GUI se ferme automatiquement
- Pendant le traitement, le grinder ne peut pas être rouvert
- À la fin :
   - les entrées sont consommées
   - la sortie est générée
   - le grinder peut être rouvert normalement

---

## États visuels

Le grinder change automatiquement de modèle selon son état :

- **Vide** → aucun contenu
- **Chargé** → présence d’input ou d’output
- **Plein** → grind en cours

---

## Build

### Gradle
```bash
gradlew build