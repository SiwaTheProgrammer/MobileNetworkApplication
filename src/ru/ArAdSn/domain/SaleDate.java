package ru.ArAdSn.domain;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public final class SaleDate {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private final LocalDate value;

    private SaleDate(LocalDate v) { this.value = v; }

    public static SaleDate of(String raw) {
        if (raw == null || raw.trim().isEmpty())
            throw new DomainException("Дата", "не может быть пустой");
        LocalDate d;
        try {
            d = LocalDate.parse(raw.trim(), FMT);
        } catch (DateTimeParseException e) {
            throw new DomainException("Дата", "неверный формат (dd.MM.yyyy)");
        }
        if (d.isAfter(LocalDate.now()))
            throw new DomainException("Дата", "не может быть в будущем");
        return new SaleDate(d);
    }

    public LocalDate value() { return value; }
}