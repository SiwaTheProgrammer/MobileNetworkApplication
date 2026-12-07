package ru.ArAdSn.ui;

import ru.ArAdSn.app.SimShopModel;
import ru.ArAdSn.domain.SimSale;
import java.util.List;

public class SimShopController implements SimShopListener {

    private final SimShopModel model;
    private final SimShopView view;

    public SimShopController(SimShopModel model, SimShopView view) {
        this.model = model;
        this.view = view;
    }

    @Override
    public void onAdd() {
        String[] f = view.formValues();       // ФИО, серия, номер, код, телефон, дата
        String tariff = view.filterTariff();  // тариф из отдельного контрола
        String result = model.tryAdd(f[0], f[1], f[2], f[3], f[4], f[5], tariff);
        if ("= запись добавлена".equals(result)) {
            view.clearError();
            refresh();
        } else {
            view.showError(result);
        }
    }

    @Override
    public void onFilterChanged() {
        refresh();
    }

    @Override
    public void onPeriodChanged() {
        refresh();
    }

    @Override
    public void onStatTariffChanged() {
        refresh();
    }

    private void refresh() {
        List<SimSale> list = model.filtered(view.filterTariff(), view.filterName());
        view.showTable(list);

        int total = model.filtered("", "").size();
        view.showStatus(list.size(), total, model.revenue(list), model.average(list));

        view.showPeriodCount(model.countPeriod(list, view.statPeriod()));
        view.showTariffRevenue(model.revenueByTariff(list, view.statTariff()));
        view.showTop3(model.top3(list));
        view.showUnique(model.uniqueClients(list));
    }
}