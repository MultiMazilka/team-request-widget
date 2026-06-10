package com.teamwidget.util;

import java.nio.charset.StandardCharsets;

public final class TextEncodingSupport {

    private TextEncodingSupport() {
    }

    public static String repairMojibake(String value) {
        if (value == null || !looksLikeMojibake(value)) {
            return value;
        }

        String repaired = new String(value.getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8);
        return cyrillicScore(repaired) > cyrillicScore(value) ? repaired : value;
    }

    private static boolean looksLikeMojibake(String value) {
        return value.indexOf('Ð') >= 0 || value.indexOf('Ñ') >= 0 || value.contains("Рџ") || value.contains("Рљ");
    }

    private static long cyrillicScore(String value) {
        return value.chars()
                .filter(character -> character >= 0x0400 && character <= 0x04FF)
                .count();
    }
}
