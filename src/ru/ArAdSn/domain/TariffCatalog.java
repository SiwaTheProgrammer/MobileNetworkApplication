package ru.ArAdSn.domain;

import java.util.List;

public final class TariffCatalog {
    private static final List<String> TARIFFS = List.of("Безлим", "Мини", "Макси", "Смарт", "Премиум");

    private TariffCatalog() {}

    public static boolean contains(String t) {
        return TARIFFS.stream().anyMatch(x -> x.equalsIgnoreCase(t));
    }
}