package com.keypops;

import com.keypops.model.KeyboardLayout;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AppView extends Application {
    private final VBox keyboardPreview = new VBox(8);
    private final Label selectedLayout = new Label();

    @Override
    public void start(Stage stage) {
        Label title = new Label("KeyPops");
        title.setStyle("-fx-font-size: 30px; -fx-font-weight: bold; -fx-text-fill: #f4f4f5;");

        Label selectorLabel = new Label("Disposition du clavier :");
        selectorLabel.setStyle("-fx-text-fill: #e4e4e7; -fx-font-size: 14px;");
        ComboBox<KeyboardLayout> layoutSelector = new ComboBox<>();
        layoutSelector.getItems().setAll(KeyboardLayout.values());
        layoutSelector.setValue(KeyboardLayout.SIXTY_PERCENT);
        layoutSelector.setOnAction(event -> showLayout(layoutSelector.getValue()));

        HBox controls = new HBox(12, selectorLabel, layoutSelector);
        controls.setAlignment(Pos.CENTER);

        selectedLayout.setStyle("-fx-text-fill: #a1a1aa; -fx-font-size: 13px;");
        keyboardPreview.setAlignment(Pos.CENTER);
        keyboardPreview.setPadding(new Insets(24));

        ScrollPane previewScrollPane = new ScrollPane(keyboardPreview);
        previewScrollPane.setFitToWidth(true);
        previewScrollPane.setFitToHeight(true);
        previewScrollPane.setStyle("-fx-background: #18181b; -fx-background-color: #18181b;");
        VBox.setVgrow(previewScrollPane, Priority.ALWAYS);

        VBox root = new VBox(24, title, controls, selectedLayout, previewScrollPane);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(28));
        root.setStyle("-fx-background-color: #18181b;");

        showLayout(layoutSelector.getValue());
        stage.setTitle("KeyPops");
        stage.setMinWidth(840);
        stage.setMinHeight(600);
        stage.setScene(new Scene(root, 1120, 720));
        stage.show();
    }

    private void showLayout(KeyboardLayout layout) {
        selectedLayout.setText("Disposition sélectionnée : " + layout.getLabel());
        keyboardPreview.getChildren().clear();

        for (var row : layout.getRows()) {
            HBox keyRow = new HBox(5);
            keyRow.setAlignment(Pos.CENTER);

            for (String key : row) {
                if (key.isBlank()) {
                    Label gap = new Label();
                    gap.setMinSize(10, 44);
                    keyRow.getChildren().add(gap);
                    continue;
                }

                Label keyCap = new Label(key);
                keyCap.setAlignment(Pos.CENTER);
                keyCap.setMinSize(keyWidth(key), 44);
                keyCap.setStyle(
                        "-fx-background-color: #3f3f46; -fx-background-radius: 6px;"
                                + "-fx-text-fill: #fafafa; -fx-font-size: 11px;"
                                + "-fx-border-color: #52525b; -fx-border-radius: 6px;"
                );
                keyRow.getChildren().add(keyCap);
            }

            keyboardPreview.getChildren().add(keyRow);
        }
    }

    private double keyWidth(String key) {
        if ("Espace".equals(key)) {
            return 220;
        }
        if (key.length() >= 6) {
            return 76;
        }
        if (key.length() >= 4) {
            return 60;
        }
        if (key.length() == 3) {
            return 48;
        }
        return 40;
    }
}
