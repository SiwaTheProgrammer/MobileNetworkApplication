package ru.ArAdSn.domain;

import java.util.regex.Pattern;

public final class PassportNumber {
    private static final Pattern P = Pattern.compile("\\d{6}");
    private final String value;

    private PassportNumber(String v) { this.value = v; }

    public static PassportNumber of(String raw) {
        String v = raw == null ? "" : raw.trim();
        if (!P.matcher(v).matches())
            throw new DomainException("Номер паспорта", "ровно 6 цифр");
        return new PassportNumber(v);
    }

    public String value() { return value; }
}