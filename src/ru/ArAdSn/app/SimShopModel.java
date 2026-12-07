package ru.ArAdSn.app;

import ru.ArAdSn.domain.*;
import java.util.List;
import java.util.Map;

public class SimShopModel {
    private static final Map<String, Integer> PRICE_BY_TARIFF = Map.of(
            "Мини", 300, "Смарт", 500, "Макси", 750, "Безлим", 900, "Премиум", 1500);

    private final SimSaleRepository repository;

    public SimShopModel(SimSaleRepository repository) {
        this.repository = repository;
    }

    public List<SimSale> filtered(String tariff, String nameQuery) {
        return repository.findBy(tariff, nameQuery);
    }

    /** "= запись добавлена" | текст ошибки (с названием поля). */
    public String tryAdd(String fullName, String series, String number,
                         String code, String phone, String dateText, String tariff) {
        try {
            int price = priceFor(tariff);
            SimSale sale = SimSale.create(fullName, series, number, code, phone, dateText, tariff, price);
            repository.save(sale);
            return "= запись добавлена";
        } catch (DomainException e) {
            return e.getMessage();
        }
    }

    private int priceFor(String tariff) {
        if (tariff == null) throw new DomainException("Тариф", "не может быть пустым");
        Integer p = PRICE_BY_TARIFF.entrySet().stream()
                .filter(e -> e.getKey().equalsIgnoreCase(tariff.trim()))
                .map(Map.Entry::getValue).findFirst().orElse(null);
        if (p == null) throw new DomainException("Тариф", "неизвестный тариф: " + tariff);
        return p;
    }

    public int countPeriod(List<SimSale> list, String period) { return StatisticsService.countPeriod(list, period); }
    public int revenue(List<SimSale> list) { return StatisticsService.revenue(list); }
    public String average(List<SimSale> list) { return StatisticsService.average(list); }
    public int revenueByTariff(List<SimSale> list, String tariff) { return StatisticsService.revenueByTariff(list, tariff); }
    public List<String> top3(List<SimSale> list) { return StatisticsService.top3(list); }
    public int uniqueClients(List<SimSale> list) { return StatisticsService.uniqueClients(list); }
}