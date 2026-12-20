# TP Slack Jenkins

Mini-projet Maven Java qui teste une méthode d'addition avec JUnit 5.

## Prérequis

- Java 17
- Maven 3.x

## Compiler et lancer les tests

```bash
mvn clean test
```

## Exécuter l'application

```bash
mvn -q exec:java -Dexec.mainClass=com.tp.App
```

La commande affiche `Résultat : 5`.

## Pipeline Jenkins

Le `Jenkinsfile` exécute `mvn clean test`. Configurez dans Jenkins un outil Maven nommé `Maven` et le plugin Slack. Le canal Slack utilisé est `#jenkins-notifications`.
