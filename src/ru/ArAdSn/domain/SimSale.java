package ru.ArAdSn.domain;

import java.time.LocalDate;

/** Агрегат. record SimSale — проекция агрегата (immutable). */
public record SimSale(
        LocalDate date,
        String fullName,
        String passportSeries,
        String passportNumber,
        String departmentCode,
        String phone,
        String tariff,
        int price
) {
    public static SimSale create(String fullName, String series, String number,
                                 String code, String phone, String dateText, String tariff,
                                 int price) {
        FullName fn = FullName.of(fullName);
        PassportSeries ps = PassportSeries.of(series);
        PassportNumber pn = PassportNumber.of(number);
        DepartmentCode dc = DepartmentCode.of(code);
        PhoneNumber ph = PhoneNumber.of(phone);
        SaleDate sd = SaleDate.of(dateText);
        Tariff t = Tariff.of(tariff);
        Price p = Price.of(price);
        return new SimSale(sd.value(), fn.value(), ps.value(), pn.value(),
                dc.value(), ph.value(), t.value(), p.value());
    }
}