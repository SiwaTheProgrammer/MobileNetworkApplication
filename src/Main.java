import ru.ArAdSn.app.SimShopModel;
import ru.ArAdSn.infrastructure.InMemorySimSaleRepository;
import ru.ArAdSn.ui.SimShopController;
import ru.ArAdSn.ui.SwingSimShopView;

import javax.swing.*;

void main() {
    SwingUtilities.invokeLater(() -> {
        SimShopModel model = new SimShopModel(new InMemorySimSaleRepository());
        SwingSimShopView view = new SwingSimShopView();
        SimShopController controller = new SimShopController(model, view);
        view.setListener(controller);
        view.setVisible(true);
        controller.onFilterChanged(); // первичная отрисовка
    });
}