package ru.ArAdSn.domain;

import java.util.regex.Pattern;

public final class PassportSeries {
    private static final Pattern P = Pattern.compile("\\d{4}");
    private final String value;

    private PassportSeries(String v) { this.value = v; }

    public static PassportSeries of(String raw) {
        String v = raw == null ? "" : raw.trim();
        if (!P.matcher(v).matches())
            throw new DomainException("Серия паспорта", "ровно 4 цифры");
        return new PassportSeries(v);
    }

    public String value() { return value; }
}