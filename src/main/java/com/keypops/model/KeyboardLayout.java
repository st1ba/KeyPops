package com.keypops.model;

import java.util.List;

public enum KeyboardLayout {
    SIXTY_PERCENT("60 %", List.of(
            "Échap|1|2|3|4|5|6|7|8|9|0|-|=|Retour",
            "Tab|Q|W|E|R|T|Y|U|I|O|P|[|]|\\",
            "Verr. Maj|A|S|D|F|G|H|J|K|L|;|'|Entrée",
            "Maj|Z|X|C|V|B|N|M|,|.|/|Maj",
            "Ctrl|Fn|Alt|Espace|Alt|Fn|Menu|Ctrl"
    )),
    SEVENTY_FIVE_PERCENT("75 %", List.of(
            "Échap|F1|F2|F3|F4|F5|F6|F7|F8|F9|F10|F11|F12|Suppr",
            "1|2|3|4|5|6|7|8|9|0|-|=|Retour|Inser|Début|Page+",
            "Tab|Q|W|E|R|T|Y|U|I|O|P|[|]|\\|Suppr|Fin|Page-",
            "Verr. Maj|A|S|D|F|G|H|J|K|L|;|'|Entrée",
            "Maj|Z|X|C|V|B|N|M|,|.|/|Maj|↑",
            "Ctrl|Fn|Alt|Espace|Alt|Fn|Menu|Ctrl|←|↓|→"
    )),
    TENKEYLESS("TKL", List.of(
            "Échap|F1|F2|F3|F4|F5|F6|F7|F8|F9|F10|F11|F12",
            "1|2|3|4|5|6|7|8|9|0|-|=|Retour|Inser|Début|Page+",
            "Tab|Q|W|E|R|T|Y|U|I|O|P|[|]|\\|Suppr|Fin|Page-",
            "Verr. Maj|A|S|D|F|G|H|J|K|L|;|'|Entrée",
            "Maj|Z|X|C|V|B|N|M|,|.|/|Maj|↑",
            "Ctrl|Fn|Alt|Espace|Alt|Fn|Menu|Ctrl|←|↓|→"
    )),
    FULL_SIZE("Plein format", List.of(
            "Échap|F1|F2|F3|F4|F5|F6|F7|F8|F9|F10|F11|F12|Impr.|Arrêt|Pause",
            "1|2|3|4|5|6|7|8|9|0|-|=|Retour|Inser|Début|Page+|Verr.|/|*|-",
            "Tab|Q|W|E|R|T|Y|U|I|O|P|[|]|\\|Suppr|Fin|Page-|7|8|9|+",
            "Verr. Maj|A|S|D|F|G|H|J|K|L|;|'|Entrée||||4|5|6",
            "Maj|Z|X|C|V|B|N|M|,|.|/|Maj|↑|||1|2|3|Entrée",
            "Ctrl|Fn|Alt|Espace|Alt|Fn|Menu|Ctrl|←|↓|→|||0|."
    ));

    private final String label;
    private final List<String> rows;

    KeyboardLayout(String label, List<String> rows) {
        this.label = label;
        this.rows = rows;
    }

    public String getLabel() {
        return label;
    }

    public List<List<String>> getRows() {
        return rows.stream()
                .map(row -> List.of(row.split("\\|")))
                .toList();
    }

    @Override
    public String toString() {
        return label;
    }
}
