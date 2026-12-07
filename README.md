# KeyPops

KeyPops est une application JavaFX pour la conception de claviers mécaniques.

## Prérequis

- JDK 21
- Maven 3.9 ou une version ultérieure

## Lancer l'application

À la racine du projet, exécuter :

```bash
mvn clean javafx:run
```

La commande compile le projet puis ouvre la fenêtre JavaFX « KeyPops ».

Dans VS Code, ouvrez la vue **Exécuter et déboguer**, puis sélectionnez **Lancer KeyPops**.
Le projet doit être importé comme projet Maven et le Java Language Server doit avoir terminé
la résolution des dépendances JavaFX.

Pour compiler uniquement :

```bash
mvn clean package
```

## Structure actuelle

- `src/main/java/com/keypops/App.java` : point d'entrée JavaFX et première fenêtre.
- `src/main/java/com/keypops/AppView.java` : fenêtre et interface JavaFX.
- `src/main/java/com/keypops/model/KeyboardLayout.java` : dispositions prédéfinies et rangées de touches.
- `.vscode/launch.json` : configuration de lancement pour VS Code.
- `pom.xml` : version de Java, dépendance JavaFX et configuration des plugins Maven.
