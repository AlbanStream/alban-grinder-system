```md
# Alban Grinder System — Changelog V1

## Base du système
- Création du grinder en item utilisable
- Interface GUI personnalisée
- Système d’inventaire interne sauvegardé en NBT
- 3 slots d’entrée + 1 slot de sortie
- Hotbar intégrée au GUI

## Système de grind
- Transformation de la weed en poudre
- Rendement aléatoire configurable
- Limite maximale de production configurable
- Nettoyage automatique des inputs après traitement

## Système de délai
- Ajout d’un délai de traitement
- Temps configurable selon le nombre de slots remplis :
  - 1 slot
  - 2 slots
  - 3 slots
- Conversion interne secondes → ticks
- Tick handler serveur

## États visuels
- `grinder_vide`
- `grinder_charge`
- `grinder_plein`
- Changement dynamique via property override

## Verrouillage pendant le grind
- Fermeture automatique du GUI au lancement
- Blocage de l’ouverture pendant le traitement
- Message rouge configurable au-dessus de la hotbar
- Blocage des interactions avec les slots pendant le délai

## Config
### Core
- Nom du creative tab configurable
- Message de blocage configurable

### Grinder
- Positions des slots
- Position du bouton
- Offset GUI
- Position hotbar
- Items autorisés en entrée
- Mode whitelist strict ou non
- Item de sortie configurable
- Nombre max de poudre
- Chance d’obtenir 3 poudres
- Temps de grind configurable

## Priorité serveur
- Config serveur prioritaire
- Synchronisation automatique à la connexion
- Packet réseau dédié

## Réseau
- Packet grind
- Packet sync config

## Correctifs
- Correction du shift-click
- Correction du dépôt manuel
- Correction de la sauvegarde NBT
- Correction de la synchro client/serveur
- Correction des états visuels incohérents

## Build
- Nom du jar personnalisé : `AlbanGrinder-1.0.jar`

## Statut
- Version stable
- Prêt pour intégration
- Prêt pour production serveur