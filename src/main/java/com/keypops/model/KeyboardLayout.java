package com.keypops.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.keypops.model.KeyboardKey.key;
import static com.keypops.model.KeyboardKey.isoEnter;
import static com.keypops.model.KeyboardKey.spacer;
import static com.keypops.model.KeyboardKey.tallKey;

public enum KeyboardLayout {
    SIXTY_PERCENT("60 %"),
    SEVENTY_FIVE_PERCENT("75 %"),
    TENKEYLESS("TKL"),
    FULL_SIZE("Plein format");

    private static final String[] NUMBER_KEYS = {
            "1", "2", "3", "4", "5", "6", "7", "8", "9", "0", "-", "="
    };
    private static final String[] TOP_LETTER_KEYS = {
            "Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P", "[", "]"
    };
    private static final String[] HOME_LETTER_KEYS = {
            "A", "S", "D", "F", "G", "H", "J", "K", "L", ";", "'"
    };
    private static final String[] BOTTOM_LETTER_KEYS = {
            "Z", "X", "C", "V", "B", "N", "M", ",", ".", "/"
    };
    private static final String[] FUNCTION_KEYS = {
            "F1", "F2", "F3", "F4", "F5", "F6",
            "F7", "F8", "F9", "F10", "F11", "F12"
    };

    private final String label;

    KeyboardLayout(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public List<List<KeyboardKey>> getRows(KeyboardFormat format) {
        Objects.requireNonNull(format, "Le format du clavier est obligatoire.");

        List<List<KeyboardKey>> rows = new ArrayList<>();
        boolean hasFunctionRow = this != SIXTY_PERCENT;
        boolean hasNavigationCluster = this != SIXTY_PERCENT;
        boolean hasNumberPad = this == FULL_SIZE;

        if (hasFunctionRow) {
            rows.add(createFunctionRow());
        }

        rows.add(createNumberRow(hasFunctionRow, hasNavigationCluster, hasNumberPad));
        rows.add(createTopLetterRow(format, hasNavigationCluster, hasNumberPad));
        rows.add(createHomeLetterRow(format, hasNumberPad));
        rows.add(createBottomLetterRow(format, hasNavigationCluster, hasNumberPad));
        rows.add(createModifierRow(hasNumberPad));

        return rows.stream().map(List::copyOf).toList();
    }

    private List<KeyboardKey> createFunctionRow() {
        List<KeyboardKey> row = new ArrayList<>();
        row.add(key("Échap"));
        row.add(spacer(0.75));

        for (int index = 0; index < FUNCTION_KEYS.length; index++) {
            if (index > 0 && index % 4 == 0) {
                row.add(spacer(this == SEVENTY_FIVE_PERCENT ? 0.25 : 0.5));
            }
            row.add(key(FUNCTION_KEYS[index]));
        }

        if (this == FULL_SIZE) {
            row.add(spacer(0.5));
            row.add(key("Impr."));
            row.add(key("Arrêt"));
            row.add(key("Pause"));
        }
        return row;
    }

    private List<KeyboardKey> createNumberRow(
            boolean hasFunctionRow, boolean hasNavigationCluster, boolean hasNumberPad) {
        List<KeyboardKey> row = new ArrayList<>();
        if (!hasFunctionRow) {
            row.add(key("Échap"));
        }

        for (String number : NUMBER_KEYS) {
            row.add(key(number));
        }
        row.add(key("Retour", 2));

        if (hasNavigationCluster) {
            row.add(spacer(navigationGapUnits()));
            row.add(key("Inser"));
            row.add(key("Début"));
            row.add(key("Page+"));
        }

        if (hasNumberPad) {
            row.add(spacer(0.75));
            row.add(key("Verr. Num"));
            row.add(key("/"));
            row.add(key("*"));
            row.add(key("-"));
        }
        return row;
    }

    private List<KeyboardKey> createTopLetterRow(
            KeyboardFormat format, boolean hasNavigationCluster, boolean hasNumberPad) {
        List<KeyboardKey> row = new ArrayList<>();
        row.add(key("Tab", 1.5));
        addKeys(row, TOP_LETTER_KEYS);

        if (format == KeyboardFormat.ISO) {
            row.add(isoEnter());
        } else {
            row.add(key("\\", 1.5));
        }

        if (hasNavigationCluster) {
            row.add(spacer(navigationGapUnits()));
            row.add(key("Suppr"));
            row.add(key("Fin"));
            row.add(key("Page-"));
        }

        if (hasNumberPad) {
            row.add(spacer(0.75));
            row.add(key("7"));
            row.add(key("8"));
            row.add(key("9"));
            row.add(tallKey("+"));
        }
        return row;
    }

    private List<KeyboardKey> createHomeLetterRow(KeyboardFormat format, boolean hasNumberPad) {
        List<KeyboardKey> row = new ArrayList<>();
        row.add(spacer(0.5));
        row.add(key("Verr. Maj", 1.75));
        addKeys(row, HOME_LETTER_KEYS);

        if (format == KeyboardFormat.ANSI) {
            row.add(key("Entrée", 2.25));
        } else {
            row.add(spacer(1.5));
        }

        if (hasNumberPad) {
            row.add(spacer(0.75));
            row.add(key("4"));
            row.add(key("5"));
            row.add(key("6"));
            row.add(spacer(1));
        }
        return row;
    }

    private List<KeyboardKey> createBottomLetterRow(
            KeyboardFormat format, boolean hasNavigationCluster, boolean hasNumberPad) {
        List<KeyboardKey> row = new ArrayList<>();
        row.add(spacer(0.75));
        row.add(key("Maj", format == KeyboardFormat.ISO ? 1.25 : 2.25));

        if (format == KeyboardFormat.ISO) {
            row.add(key("< >"));
        }
        addKeys(row, BOTTOM_LETTER_KEYS);
        row.add(key("Maj", 2.75));

        if (hasNavigationCluster) {
            row.add(spacer(navigationGapUnits()));
            row.add(key("←"));
            row.add(key("↓"));
            row.add(key("→"));
        }

        if (hasNumberPad) {
            row.add(spacer(0.75));
            row.add(key("1"));
            row.add(key("2"));
            row.add(key("3"));
            row.add(tallKey("Entrée"));
        }
        return row;
    }

    private double navigationGapUnits() {
        return this == SEVENTY_FIVE_PERCENT ? 0.25 : 0.75;
    }

    private List<KeyboardKey> createModifierRow(boolean hasNumberPad) {
        List<KeyboardKey> row = new ArrayList<>();
        row.add(spacer(0.75));
        row.add(key("Ctrl", 1.25));
        row.add(key("Fn", 1.25));
        row.add(key("Alt", 1.25));
        row.add(key("Espace", 6.25));
        row.add(key("Alt", 1.25));
        row.add(key("Fn", 1.25));
        row.add(key("Menu", 1.25));
        row.add(key("Ctrl", 1.25));

        if (hasNumberPad) {
            row.add(spacer(0.75));
            row.add(key("0", 2));
            row.add(key("."));
        }
        return row;
    }

    private static void addKeys(List<KeyboardKey> row, String[] labels) {
        for (String label : labels) {
            row.add(key(label));
        }
    }

    @Override
    public String toString() {
        return label;
    }
}
