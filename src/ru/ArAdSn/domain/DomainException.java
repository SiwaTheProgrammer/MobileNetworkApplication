package ru.ArAdSn.domain;

public class DomainException extends RuntimeException {
    private final String field;
    public DomainException(String field, String msg) {
        super(field + ": " + msg);
        this.field = field;
    }
    public String field() { return field; }
}