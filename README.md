# Application d'actualités

Cette application fournit les dernières nouvelles et mises à jour sur divers sujets.

## Fonctionnalités

- Affichage des articles d'actualité.
- Navigation vers le détail d’un article.

## Installation

1. Cloner le dépôt.
2. Ouvrir le projet dans **Android Studio**.
3. Compléter le fichier `local.properties` avec les variables suivantes :
   ```
   API_KEY=votre_clef_api_ici
   BASE_URL=https://newsapi.org/v2/
   ```

## Exécution

Le projet comprend 2 fichiers de test unitaire :

- `ArticleApiImplTest.kt` : teste les appels API pour récupérer les articles.
- `ArticleRepositoryImplTest.kt` : teste les opérations de collecte d’articles.

Et 1 fichier  de test fonctionnel :

- `AppNavigationTest.kt` : teste la navigation entre les écrans.

## Justification des choix architecturaux

L’application repose sur l’architecture **MVVM (Model-View-ViewModel)** afin de séparer les responsabilités et de faciliter la maintenance du code.  
J’ai choisi de créer un module `core` dans lequel je configure le client **Ktor** pour les appels réseau.  
Ce choix me laisse la liberté de changer facilement de bibliothèque réseau si besoin, tout en dissociant clairement les aspects backend et frontend de l’application.  
C’est également dans ce module que je pourrai ajouter ultérieurement des fonctionnalités transverses (gestion de base de données locale, authentification, etc.).

Concernant les autres bibliothèques utilisées, j’ai opté pour :
- `Coil` pour le chargement des images,
- `Koin` pour l’injection de dépendances,
- `Kotlin Test`, `Mockk`, `Ktor Client Mock`, `JUnit` et `Espresso` pour les tests unitaires et fonctionnels.

Ce sont des bibliothèques que j’ai l’habitude d’utiliser et elles constituent un environnement complet pour le développement Android de bout en bout.

## Difficultés rencontrées

La principale difficulté rencontrée a été un **crash récurrent** lors du changement de configuration (thème, rotation de l’écran, etc.) depuis la vue de détail.  
Après environ deux heures de recherche, j’ai découvert que l’article sélectionné pour la vue de détail n’était pas restauré correctement, faute de mécanisme explicite de sauvegarde.

C’est un problème que je n’avais encore jamais rencontré, car j’expérimentais pour la première fois l’interface adaptative avec **Jetpack Compose Adaptive UI**, qui gère normalement la restauration d’état automatiquement.  
Cependant, cela nécessite d’implémenter le plugin `Parcelize` ou de configurer un `Saver` personnalisé pour les objets complexes.  
J’ai donc opté pour la première solution.

Une autre « difficulté », plus mineure, concernait l’absence d’un endpoint dédié à la récupération d’un article unique (par titre ou ID, par exemple).  
Avec **Navigation Compose**, il est désormais possible de passer des objets complexes comme arguments entre écrans ; j’ai donc tout simplement transmis l’objet `Article` complet à la vue de détail.

## Axes d’amélioration

Ce projet étant de petite taille, je n’ai créé que deux modules.  
Si de nouvelles fonctionnalités devaient être ajoutées à la liste ou au détail des articles, j’envisagerais de structurer l’application en **modules de fonctionnalités distincts**, avec un module commun pour la configuration partagée (`Compose`, `Koin`, etc.).

## Conclusion

Merci d’avoir pris le temps d’examiner ma solution.  
J’espère qu’elle aura su démontrer ma capacité à occuper ce poste de **développeur Android**.  
Je serais ravi de recevoir vos retours sur mon implémentation et reste à votre disposition pour un éventuel entretien.

Cordialement,  
**Rosvalde Florient MANFO**

## Capture d’écran de l’application

![img.png](assets/img.png)

<div style="display:flex; gap:8px; flex-wrap:wrap;">
  <img src="assets/img_1.png" alt="img_1" style="width:49%; object-fit:cover;"/>
  <img src="assets/img_2.png" alt="img_2" style="width:49%; object-fit:cover;"/>
</div>


