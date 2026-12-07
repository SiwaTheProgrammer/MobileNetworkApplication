package ru.ArAdSn.domain;

public final class PhoneNumber {
    private final String value;

    private PhoneNumber(String v) { this.value = v; }

    public static PhoneNumber of(String raw) {
        String v = raw == null ? "" : raw.trim();
        if (v.isEmpty())
            throw new DomainException("Телефон", "не может быть пустым");
        String digits = v.replaceAll("\\D", "");
        if (digits.length() < 10)
            throw new DomainException("Телефон", "минимум 10 цифр");
        return new PhoneNumber(v);
    }

    public String value() { return value; }
}