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

L'aperçu permet de choisir une disposition et son format ANSI ou ISO. Les dimensions des touches
sont stockées en unités de clavier : par exemple, une touche de 1,25 u est affichée 25 % plus large
qu'une touche standard de 1 u.

- `src/main/java/com/keypops/App.java` : point d'entrée standard de l'application.
- `src/main/java/com/keypops/AppView.java` : fenêtre et interface JavaFX.
- `src/main/java/com/keypops/model/KeyboardLayout.java` : rangées des dispositions prédéfinies.
- `src/main/java/com/keypops/model/KeyboardFormat.java` : formats ANSI et ISO.
- `src/main/java/com/keypops/model/KeyboardKey.java` : libellé, dimensions en unités et forme d'une touche.
- `.vscode/launch.json` : configuration de lancement pour VS Code.
- `pom.xml` : version de Java, dépendance JavaFX et configuration des plugins Maven.
