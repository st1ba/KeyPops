package com.keypops.model;

import java.util.Objects;

public record KeyboardKey(
        String label,
        double widthUnits,
        double heightUnits,
        boolean spacer,
        Shape shape) {

    public enum Shape {
        STANDARD,
        ISO_ENTER
    }

    public KeyboardKey {
        if (label == null) {
            throw new IllegalArgumentException("Le libellé d'une touche ne peut pas être nul.");
        }
        Objects.requireNonNull(shape, "La forme d'une touche ne peut pas être nulle.");
        if (!Double.isFinite(widthUnits) || !Double.isFinite(heightUnits)
                || widthUnits <= 0 || heightUnits <= 0) {
            throw new IllegalArgumentException("Les dimensions d'une touche doivent être positives.");
        }
        if (!spacer && label.isBlank()) {
            throw new IllegalArgumentException("Une touche doit avoir un libellé.");
        }
        if (shape == Shape.ISO_ENTER && heightUnits != 2) {
            throw new IllegalArgumentException("La touche Entrée ISO doit mesurer deux rangées.");
        }
    }

    public static KeyboardKey key(String label) {
        return key(label, 1);
    }

    public static KeyboardKey key(String label, double widthUnits) {
        return new KeyboardKey(label, widthUnits, 1, false, Shape.STANDARD);
    }

    public static KeyboardKey tallKey(String label) {
        return tallKey(label, 1);
    }

    public static KeyboardKey tallKey(String label, double widthUnits) {
        return new KeyboardKey(label, widthUnits, 2, false, Shape.STANDARD);
    }

    public static KeyboardKey isoEnter() {
        return new KeyboardKey("Entrée", 1.5, 2, false, Shape.ISO_ENTER);
    }

    public static KeyboardKey spacer(double widthUnits) {
        return new KeyboardKey("", widthUnits, 1, true, Shape.STANDARD);
    }
}
