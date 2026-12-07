package ru.ArAdSn.domain;

import java.util.List;

public interface SimSaleRepository {
    void save(SimSale sale);
    List<SimSale> findAll();
    List<SimSale> findBy(String tariff, String nameQuery);
}