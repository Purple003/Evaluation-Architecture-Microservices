# TP Hibernate : Gestion de Stock, Projets et État Civil

Bienvenue dans ce projet de Travaux Pratiques (TP) mettant en œuvre **Hibernate et JPA** pour résoudre trois problématiques de gestion distinctes. Ce dépôt contient le code source complet, configuré et prêt à l'emploi.

## Démarrage Rapide

### Prérequis
*   **Java JDK 8** ou supérieur
*   **Maven** (inclus dans la plupart des IDE)
*   **MySQL** Server

### Configuration
Avant de lancer le projet, assurez-vous que votre base de données MySQL est accessible.

1.  Ouvrez le fichier de configuration :
    `src/main/resources/application.properties`
2.  Modifiez les paramètres si nécessaire (notamment le mot de passe) :
    ```properties
    hibernate.connection.url=jdbc:mysql://localhost:3306/gestion_stock?createDatabaseIfNotExist=true
    hibernate.connection.username=root
    hibernate.connection.password=   <-- Votre mot de passe ici
    ```
    *Note : Le projet est configuré pour créer automatiquement la base de données (`createDatabaseIfNotExist=true`) et les tables (`hbm2ddl.auto=update`).*

---

## Structure du Projet

Le code est organisé par exercice dans des packages distincts sous `ma.projet` :

| Exercice | Package | Classe de Test | Description |
| :--- | :--- | :--- | :--- |
| **1. Stock** | `ma.projet.exo1` | `ma.projet.test.TestExo1` | Gestion de produits, catégories et commandes. |
| **2. Projets** | `ma.projet.exo2` | `ma.projet.test.TestExo2` | Suivi de projets, tâches et employés. |
| **3. État Civil** | `ma.projet.exo3` | `ma.projet.test.TestExo3` | Gestion des citoyens, mariages et requêtes complexes. |

---

## Détail des Exercices

### Exercice 1 : Gestion de Stock
Implémentation d'un système de gestion de magasin informatique.
*   **Entités** : `Produit`, `Categorie`, `Commande`, `LigneCommandeProduit`.
*   **Fonctionnalités testées** :
    *   Affichage des produits par catégorie.
    *   Filtrage des produits commandés entre deux dates.
    *   Détail d'une commande (Liste des produits, prix, quantité).
    *   Requête nommée pour les produits chers (> 100 DH).

### Exercice 2 : Gestion de Projets
Application pour un bureau d'études.
*   **Entités** : `Projet`, `Tache`, `Employe`, `EmployeTache`.
*   **Fonctionnalités testées** :
    *   Liste des projets gérés par un chef de projet.
    *   Liste des tâches planifiées vs réalisées.
    *   Recherche de tâches par prix ou date de réalisation.

### Exercice 3 : Gestion de l'État Civil
Système démographique complexe.
*   **Entités** : `Personne` (Héritage), `Homme`, `Femme`, `Mariage`.
*   **Fonctionnalités testées** :
    *   Affichage de l'historique des mariages (en cours et échoués).
    *   Calcul du nombre d'enfants (Requête Native).
    *   Femmes mariées plusieurs fois (Requête Nommée).
    *   Hommes polygames (Logique de type Criteria/HQL).

---

## Comment Exécuter

Chaque exercice dispose de sa propre classe `main` pour exécuter les scénarios de test.

1.  **Ouvrez le fichier de test** souhaité (ex: `src/main/java/ma/projet/test/TestExo1.java`).
2.  **Exécutez la classe** (Clic droit > Run 'TestExo1.main()' dans VS Code ou IntelliJ).
3.  **Consultez la console** pour voir les résultats formatés comme demandé.

### Exemple de Sortie (Exercice 3)
```text
--- Détails des mariages de HOMME1 Prenom1 ---
Nom : HOMME1 Prenom1
Mariages En Cours :
1. Femme : Femme1 Prenom1   Date Début : 01/01/2010    Nbr Enfants : 2

Mariages échoués :
1. Femme : Femme2 Prenom2   Date Début : 01/01/2000    Date Fin : 01/01/2005    Nbr Enfants : 1
```

---
*Généré par Antigravity Agent pour le TP Hibernate.*
