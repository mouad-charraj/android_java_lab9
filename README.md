# Android Java Lab 9

## Description
Ce projet est le neuvième laboratoire pratique du module de développement mobile Android. Il s'agit d'une application de gestion d’étudiants connectée à un service web PHP. L’application Android permet d’ajouter un étudiant et d’afficher la liste des étudiants enregistrés, tandis que le backend assure les opérations de création, de chargement, de modification et de suppression des données. Ce laboratoire permet de comprendre la communication entre une application Android et un serveur distant à l’aide de requêtes HTTP, ainsi que l’intégration d’une base de données MySQL.

## Screenshot
<img width="406" height="882" alt="lab9" src="https://github.com/user-attachments/assets/39b58612-7ef8-49c3-8fcd-ca3ef97fdc50" />


## Fonctionnalités
L'application propose une interface interactive avec les éléments suivants :

* Menu Principal : Un écran principal permet d’accéder à l’ajout d’un étudiant ou à la liste complète des étudiants.
* Ajout d’un Étudiant : Un formulaire permet de saisir le nom, le prénom, la ville et le sexe d’un étudiant avant l’enregistrement.
* Validation des Données : L’application vérifie que les champs obligatoires sont remplis avant l’envoi au serveur.
* Communication avec le Backend : Les données sont envoyées depuis Android vers un service web PHP à l’aide de la bibliothèque Volley. 
* Affichage de la Liste : Une activité dédiée permet d’afficher les étudiants enregistrés dans une liste dynamique avec RecyclerView.
* Modification d’un Étudiant : Une fenêtre permet de mettre à jour les informations d’un étudiant existant.
* Suppression d’un Étudiant : Une option permet de supprimer un étudiant après confirmation. 
* Backend PHP et MySQL : Le serveur utilise plusieurs scripts PHP pour gérer les opérations CRUD et une connexion PDO vers une base de données MySQL nommée `school1`.

## Technologies Utilisées
- Java
- Android Studio
- XML
- RecyclerView
- Volley
- PHP
- MySQL
- Gradle

## Installation et Test
```bash
git clone https://github.com/mouad-charraj/android_java_lab9.git
