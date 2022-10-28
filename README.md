## Projet description

https://glo4003.notion.site/A22-GLO-4003-Projet-SULVLO-35af40a7827d4ea9beb3c20284fe20a1

## Documentation

La description des routes rest est fournis dans le ficher: `GLO-4003 Sulvlo.postman_collection.json` situé à la racine
du projet.

La documentation général sur le projet se trouve dans le dossier docs/

## Setup

## intellij

import style/intelijiCheckStyle.xml into your checkstyle settings![img.png](.github/assets/img.png)

### Maven

Installer Maven et ajouter Maven au path de votre OS.
SEE: https://maven.apache.org/install.html

### Compilation

Dans le root du projet, lancer la commande suivante:

```
mvn clean install
```

### Exécution

- MANUELLEMENT : un jar devrait être créer ici: sulvlo/app/target/application.jar
- INTELIJI: faire le "play" dans SulvloApp.java

### Comment utiliser

- Aller sur l'adresse "http://localhost:8080/api/{resourcePath + resourceMethodPath}"
- Voir les fichiers {x}Ressource.class (exemple: UserResource.class) pour savoir les handled requests

