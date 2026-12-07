package com.keypops;

import com.keypops.model.KeyboardLayout;
import com.keypops.model.KeyboardFormat;
import com.keypops.model.KeyboardKey;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Polygon;
import javafx.stage.Stage;

public class AppView extends Application {
    private static final double UNIT_WIDTH = 38;
    private static final double UNIT_HEIGHT = 42;
    private static final double ROW_SPACING = 8;

    private final VBox keyboardPreview = new VBox(8);
    private final Label selectedLayout = new Label();
    private KeyboardFormat selectedFormat = KeyboardFormat.ANSI;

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

        Label formatLabel = new Label("Format :");
        formatLabel.setStyle("-fx-text-fill: #e4e4e7; -fx-font-size: 14px;");
        ComboBox<KeyboardFormat> formatSelector = new ComboBox<>();
        formatSelector.getItems().setAll(KeyboardFormat.values());
        formatSelector.setValue(selectedFormat);
        formatSelector.setOnAction(event -> {
            selectedFormat = formatSelector.getValue();
            showLayout(layoutSelector.getValue());
        });

        HBox controls = new HBox(12, selectorLabel, layoutSelector, formatLabel, formatSelector);
        controls.setAlignment(Pos.CENTER);

        selectedLayout.setStyle("-fx-text-fill: #a1a1aa; -fx-font-size: 13px;");
        keyboardPreview.setAlignment(Pos.CENTER);
        keyboardPreview.setSpacing(ROW_SPACING);
        keyboardPreview.setPadding(new Insets(24));
        keyboardPreview.setStyle("-fx-background-color: #18181b;");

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
        selectedLayout.setText(
                "Disposition sélectionnée : " + layout.getLabel() + " — format " + selectedFormat
        );
        keyboardPreview.getChildren().clear();

        for (var row : layout.getRows(selectedFormat)) {
            HBox keyRow = new HBox(5);
            keyRow.setAlignment(Pos.TOP_CENTER);
            keyRow.setMinHeight(UNIT_HEIGHT);
            keyRow.setPrefHeight(UNIT_HEIGHT);
            keyRow.setMaxHeight(UNIT_HEIGHT);

            for (KeyboardKey key : row) {
                double width = key.widthUnits() * UNIT_WIDTH;
                double height = key.heightUnits() * UNIT_HEIGHT;

                if (key.spacer()) {
                    Region gap = new Region();
                    gap.setMinSize(width, UNIT_HEIGHT);
                    gap.setPrefSize(width, UNIT_HEIGHT);
                    gap.setMaxSize(width, UNIT_HEIGHT);
                    keyRow.getChildren().add(gap);
                    continue;
                }

                StackPane keyCap = createKeyCap(key, width, height);
                keyRow.getChildren().add(keyCap);
            }

            keyboardPreview.getChildren().add(keyRow);
        }
    }

    private StackPane createKeyCap(KeyboardKey key, double width, double height) {
        StackPane keyCap = new StackPane();
        keyCap.setMinSize(width, height);
        keyCap.setPrefSize(width, height);
        keyCap.setMaxSize(width, height);

        if (key.shape() == KeyboardKey.Shape.ISO_ENTER) {
            Polygon enterShape = new Polygon(
                    width / 3, 0,
                    width, 0,
                    width, height,
                    0, height,
                    0, height * 0.5,
                    width / 3, height * 0.5
            );
            enterShape.setStyle(
                    "-fx-fill: #3f3f46; -fx-stroke: #52525b; -fx-stroke-width: 1;"
            );

            Label label = createKeyLabel(key.label());
            label.setTranslateX(width / 6);
            label.setTranslateY(-height * 0.25);
            keyCap.getChildren().addAll(enterShape, label);
        } else {
            Label label = createKeyLabel(key.label());
            label.setStyle(
                    "-fx-background-color: #3f3f46; -fx-background-radius: 6px;"
                            + "-fx-border-color: #52525b; -fx-border-radius: 6px;"
            );
            keyCap.getChildren().add(label);
        }
        return keyCap;
    }

    private Label createKeyLabel(String text) {
        Label label = new Label(text);
        label.setAlignment(Pos.CENTER);
        label.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        label.setStyle("-fx-text-fill: #fafafa; -fx-font-size: 11px;");
        return label;
    }
}
