package ru.ArAdSn.domain;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public final class StatisticsService {

    public static int countPeriod(List<SimSale> list, String period) {
        if (list == null || period == null) return 0;
        LocalDate today = LocalDate.now();
        switch (period) {
            case "День":
                return (int) list.stream().filter(s -> s.date().equals(today)).count();
            case "Неделя": {
                LocalDate from = today.minusDays(6);
                return (int) list.stream()
                        .filter(s -> !s.date().isBefore(from) && !s.date().isAfter(today))
                        .count();
            }
            case "Месяц":
                return (int) list.stream()
                        .filter(s -> s.date().getYear() == today.getYear()
                                && s.date().getMonth() == today.getMonth())
                        .count();
            case "Год":
                return (int) list.stream()
                        .filter(s -> s.date().getYear() == today.getYear())
                        .count();
            default:
                return 0;
        }
    }

    public static int revenue(List<SimSale> list) {
        if (list == null) return 0;
        return list.stream().mapToInt(SimSale::price).sum();
    }

    public static String average(List<SimSale> list) {
        if (list == null || list.isEmpty()) return "—";
        double avg = list.stream().mapToInt(SimSale::price).average().orElse(0);
        return String.format(Locale.ROOT, "%.2f", avg);
    }

    public static int revenueByTariff(List<SimSale> list, String tariff) {
        if (list == null || tariff == null) return 0;
        return list.stream()
                .filter(s -> s.tariff().equalsIgnoreCase(tariff))
                .mapToInt(SimSale::price).sum();
    }

    public static List<String> top3(List<SimSale> list) {
        if (list == null) return List.of();
        Map<String, Long> counts = list.stream()
                .collect(Collectors.groupingBy(SimSale::tariff, Collectors.counting()));
        return counts.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(3)
                .map(e -> e.getKey() + " — " + e.getValue())
                .collect(Collectors.toList());
    }

    public static int uniqueClients(List<SimSale> list) {
        if (list == null) return 0;
        return (int) list.stream()
                .map(s -> s.passportSeries() + ":" + s.passportNumber())
                .distinct().count();
    }

    private StatisticsService() {}
}