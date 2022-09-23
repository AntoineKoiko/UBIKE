## Project

https://glo4003.notion.site/A22-GLO-4003-Projet-SULVLO-35af40a7827d4ea9beb3c20284fe20a1

## Setup

### Compilation

```
mvn clean install
```

### Exécution

Favorise les **Custom Args**.
Sinon, utilisation du **Default**.

#### Default

```
java -jar target/application.jar
```

- Will run on port 8080
- Use in memory persistence

#### Variables système

```
java -jar target/application.jar
```

- Changer le port via $PORT.
- Use in memory persistence

#### Comment utiliser

- Aller sur l'adresse "http://localhost:{port}/" 
