# Birthday Reminder

Application de bureau en Java Swing pour consulter les anniversaires à venir et gérer les noms associés aux dates.

## Fonctionnalités

- Affiche les anniversaires des sept prochains jours.
- Permet d'ajouter ou de modifier un nom pour un jour et un mois donnés.
- Enregistre les données localement dans des fichiers texte, sans base de données ni dépendance externe.

## Prérequis

- JDK 14 ou version ultérieure.
- Un environnement de bureau compatible avec Java Swing.

## Lancer l'application

Depuis la racine du projet, compilez les sources puis lancez la classe principale :

```bash
javac -d out src/*.java
java -cp out BirthdayReminder
```

Le programme utilise des chemins relatifs vers `FDB/` : il faut donc le lancer depuis la racine du projet.

### IntelliJ IDEA

Ouvrez le projet, sélectionnez `BirthdayReminder` comme classe principale et définissez la racine du projet comme répertoire de travail.

## Données

Le dossier `FDB/` contient un fichier par mois, de `fileDB1.txt` (janvier) à `fileDB12.txt` (décembre). Chaque fichier comporte une ligne par jour, avec le numéro du jour et le nom associé, par exemple :

```text
1- Alex Martin
2-
3- Sam
```

Dans l'application, choisissez **Add/Edit Birthdays**, saisissez le jour et le mois, cliquez sur **Get Names**, modifiez le nom, puis cliquez sur **Add/Edit Names**. Les modifications sont enregistrées dans le fichier du mois correspondant.
