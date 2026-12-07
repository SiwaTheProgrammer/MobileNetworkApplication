package ru.ArAdSn.domain;

public final class FullName {
    private final String value;

    private FullName(String v) { this.value = v; }

    public static FullName of(String raw) {
        String v = raw == null ? "" : raw.trim().replaceAll("\\s+", " ");
        if (v.isEmpty())
            throw new DomainException("ФИО", "не может быть пустым");
        if (!v.matches("[\\p{L} \\-]+"))
            throw new DomainException("ФИО", "только буквы, пробелы и дефис");
        String[] parts = v.split(" ");
        if (parts.length < 2)
            throw new DomainException("ФИО", "минимум фамилия и имя");
        return new FullName(v);
    }

    public String value() { return value; }
}