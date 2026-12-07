package ru.ArAdSn.domain;

public final class Price {
    private final int value;

    private Price(int v) { this.value = v; }

    public static Price of(int v) {
        if (v <= 0)
            throw new DomainException("Цена", "должна быть больше нуля");
        return new Price(v);
    }

    public int value() { return value; }
}
