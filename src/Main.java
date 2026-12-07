import ru.ArAdSn.app.SimShopModel;
import ru.ArAdSn.domain.InMemorySimSaleRepository;
import ru.ArAdSn.ui.SimShopController;
import ru.ArAdSn.ui.SimShopView;
import ru.ArAdSn.ui.SwingSimShopView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SimShopModel model = new SimShopModel(new InMemorySimSaleRepository());
            SwingSimShopView view = new SwingSimShopView();
            SimShopController controller = new SimShopController(model, view);
            view.setListener(controller);
            view.setVisible(true);
            controller.onFilterChanged(); // первичная отрисовка
        });
    }
}