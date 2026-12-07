package ru.ArAdSn.domain;

import java.util.regex.Pattern;

public final class DepartmentCode {
    private static final Pattern P = Pattern.compile("\\d{3}-\\d{3}");
    private final String value;

    private DepartmentCode(String v) { this.value = v; }

    public static DepartmentCode of(String raw) {
        String v = raw == null ? "" : raw.trim();
        if (!P.matcher(v).matches())
            throw new DomainException("Код подразделения", "формат 000-000");
        return new DepartmentCode(v);
    }

    public String value() { return value; }
}