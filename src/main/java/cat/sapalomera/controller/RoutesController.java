package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.models.Sector;
import cat.sapalomera.view.FormUtils;
import cat.sapalomera.view.RoutesView;
import org.jline.reader.UserInterruptException;
import org.jline.terminal.Terminal;

import java.util.concurrent.atomic.AtomicBoolean;

public class RoutesController {
    private final AppContext context;
    private final Terminal terminal;
    private final RoutesView view;
    private final Sector sector;

    public RoutesController(AppContext context, Terminal terminal, Sector sector) {
        this.context = context;
        this.terminal = terminal;
        this.view = new RoutesView(terminal);
        this.sector = sector;
    }

    public void showSubMenu() {
        var exit = new AtomicBoolean(false);
        userInterruptWrapper(exit, () -> {
            var option = view.showSubMenu(sector.getName());

            switch (option) {
                case "create" -> {
                    try {
                        var climbers = context.climberDao.findAll();
                        var route = view.showCreateRouteForm(sector.getId(), climbers);
                        route.ifPresentOrElse(
                                context.routeDao::save,
                                () -> FormUtils.showMessage("Vía no creada.")
                        );
                    } catch (UserInterruptException e) {
                        FormUtils.showMessage("Formulario cancelado.");
                    }
                }
                case "modify", "delete", "search" -> System.out.println("No implementado aaaun!");
                case "list" -> {
                    var routes = context.routeDao.findAll();
                    view.listRoutes(routes);
                }
                case "back" -> exit.set(true);
            }
        });
    }

    private void userInterruptWrapper(AtomicBoolean exit, Runnable runnable) {
        while (!exit.get()) {
            try {
                runnable.run();
            } catch (UserInterruptException e) {
                System.out.println("Interrupte el programa.");
            }
        }
    }
}
