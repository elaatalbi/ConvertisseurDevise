# Convertisseur de Devises - Application Android

## Description du Projet

Application mobile Android de conversion de devises avec gestion des taux de change par rapport au Dinar Tunisien (TND).

## Fonctionnalités Implémentées

### 1. Créer une Devise
- Activité permettant d'ajouter une nouvelle devise
- Champs: Code (3 lettres), Désignation, Nombre d'unités, Drapeau (emoji)
- Validation des données
- Stockage dans la base de données SQLite

### 2. Mettre à jour le Cours
- Activité de mise à jour du cours de change
- Sélection de la devise via un Spinner
- Saisie du cours par rapport au TND
- Calcul automatique de la variation par rapport au cours précédent
- Stockage avec timestamp

### 3. Afficher les Cours
- Activité affichant les cours des devises du jour
- Affichage de la date actuelle
- Liste avec RecyclerView
- Pour chaque devise: code, cours, heure, variation (↑/↓)
- Couleurs: vert pour hausse, rouge pour baisse
- Par défaut, affiche les cours d'aujourd'hui

### 4. Conversion de Devises
- Activité de conversion entre deux devises
- Deux Spinners pour sélectionner les devises source et destination
- Calcul en temps réel de la conversion
- Bouton d'inversion des devises
- Affichage du taux de change
- Conversion via le TND comme devise pivot

## Architecture

### Technologies Utilisées
- **Langage**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **Base de données**: Room (SQLite)
- **UI**: Material Design 3, View Binding
- **Async**: Kotlin Coroutines
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

### Structure du Projet

```
ConvertisseurDevise/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/convertisseurdevise/
│   │       │   ├── data/
│   │       │   │   ├── model/
│   │       │   │   │   ├── Devise.kt
│   │       │   │   │   └── CoursDevise.kt
│   │       │   │   ├── dao/
│   │       │   │   │   ├── DeviseDao.kt
│   │       │   │   │   └── CoursDeviseDao.kt
│   │       │   │   ├── repository/
│   │       │   │   │   └── DeviseRepository.kt
│   │       │   │   ├── Converters.kt
│   │       │   │   └── DeviseDatabase.kt
│   │       │   ├── ui/
│   │       │   │   ├── adapter/
│   │       │   │   │   └── CoursAdapter.kt
│   │       │   │   └── viewmodel/
│   │       │   │       └── DeviseViewModel.kt
│   │       │   ├── MainActivity.kt
│   │       │   ├── CreerDeviseActivity.kt
│   │       │   ├── MajCoursActivity.kt
│   │       │   ├── AfficherCoursActivity.kt
│   │       │   └── ConversionActivity.kt
│   │       └── res/
│   │           └── layout/
│   │               ├── activity_main.xml
│   │               ├── activity_creer_devise.xml
│   │               ├── activity_maj_cours.xml
│   │               ├── activity_afficher_cours.xml
│   │               ├── activity_conversion.xml
│   │               └── item_cours.xml
│   └── build.gradle
└── build.gradle
```

## Base de Données

### Table: devises
- `code` (TEXT, PRIMARY KEY): Code ISO de la devise (USD, EUR, etc.)
- `designation` (TEXT): Nom complet de la devise
- `nombre` (INTEGER): Nombre d'unités pour la conversion
- `drapeau` (TEXT): Emoji ou chemin du drapeau

### Table: cours_devises
- `id` (INTEGER, PRIMARY KEY): ID auto-généré
- `codeDevise` (TEXT): Code de la devise (clé étrangère)
- `coursParRapportTND` (REAL): Taux de change par rapport au TND
- `date` (INTEGER): Timestamp de la date/heure
- `variation` (REAL): Pourcentage de variation par rapport au cours précédent

## Données par Défaut

L'application est pré-remplie avec 8 devises principales:
- 🇹🇳 TND - Dinar Tunisien (1.0)
- 🇺🇸 USD - Dollar Américain (3.15)
- 🇪🇺 EUR - Euro (3.45)
- 🇬🇧 GBP - Livre Sterling (4.05)
- 🇯🇵 JPY - Yen Japonais (2.10 pour 100 yens)
- 🇨🇭 CHF - Franc Suisse (3.75)
- 🇨🇦 CAD - Dollar Canadien (2.35)
- 🇦🇺 AUD - Dollar Australien (2.05)

## Installation et Compilation

### Prérequis
- Android Studio (version récente)
- JDK 17 ou supérieur
- SDK Android 34
- Gradle 8.1+

### Étapes d'Installation
1. Ouvrir Android Studio
2. Sélectionner "Open an Existing Project"
3. Naviguer vers le dossier `ConvertisseurDevise`
4. Attendre la synchronisation Gradle
5. Connecter un appareil Android ou lancer un émulateur
6. Cliquer sur "Run" (▶️)

### Build via Ligne de Commande
```bash
cd ConvertisseurDevise
./gradlew assembleDebug
```

## Utilisation

### 1. Écran Principal
Quatre boutons principaux pour accéder aux différentes fonctionnalités.

### 2. Créer une Devise
- Appuyer sur "Créer une Devise"
- Remplir tous les champs obligatoires
- Cliquer sur "Sauvegarder"

### 3. Mettre à jour le Cours
- Appuyer sur "Mettre à jour le Cours"
- Sélectionner une devise
- Entrer le nouveau cours par rapport au TND
- Cliquer sur "Sauvegarder"
- La variation sera calculée automatiquement

### 4. Afficher les Cours
- Appuyer sur "Afficher les Cours"
- Voir la liste des cours du jour avec variations

### 5. Conversion
- Appuyer sur "Convertir des Devises"
- Sélectionner la devise source et destination
- Entrer le montant
- Le résultat s'affiche automatiquement
- Utiliser le bouton ⇅ pour inverser les devises

## Fonctionnalités Avancées

### Calcul de Variation
La variation est calculée automatiquement lors de l'ajout d'un nouveau cours:
```kotlin
variation = ((nouveauCours - ancienCours) / ancienCours) *100 
```

### Conversion de Devises
La conversion utilise le TND comme devise pivot:
```kotlin
montantConverti = (montantSource *coursSource) / coursDest
```

### Observateurs LiveData
Utilisation de LiveData pour la mise à jour automatique de l'interface utilisateur.

### Coroutines
Toutes les opérations de base de données sont effectuées de manière asynchrone.

## Améliorations Possibles

- Intégration d'une API de taux de change en temps réel
- Graphiques d'évolution des cours
- Notifications de variation importante
- Mode sombre
- Support de plus de devises
- Historique complet des cours
- Export des données en CSV
- Widget pour l'écran d'accueil
- Support multi-langues

## Auteur

Projet développé pour le cours de Développement Mobile

## Date Limite

07/02/2026

## Notes Techniques

- L'application utilise Room pour la persistance des données
- Architecture MVVM pour séparer la logique métier de l'interface
- Material Design 3 pour une interface moderne
- View Binding pour un accès type-safe aux vues
- Kotlin Coroutines pour les opérations asynchrones
- LiveData pour l'observation réactive des données

## Support

Pour toute question ou problème, consultez la documentation officielle:
- [Android Developers](https://developer.android.com)
- [Room Database](https://developer.android.com/training/data-storage/room)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)
