package ru.ArAdSn.domain;

public final class Tariff {
    private final String value;

    private Tariff(String v) { this.value = v; }

    public static Tariff of(String raw) {
        String v = raw == null ? "" : raw.trim();
        if (v.isEmpty())
            throw new DomainException("Тариф", "не может быть пустым");
        if (!TariffCatalog.contains(v))
            throw new DomainException("Тариф", "неизвестный тариф: " + v);
        return new Tariff(v);
    }

    public String value() { return value; }
}