package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.models.Sector;
import cat.sapalomera.view.RoutesView;
import org.jline.terminal.Terminal;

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
        var exit = false;
        while (!exit) {
            var option = view.showSubMenu(sector.getName());

            switch (option) {
                case "create" -> {
                    context.routeDao.save(
                            view.showCreateRouteForm(sector.getId())
                    );
                }
                case "modify", "delete", "search", "list" -> System.out.println("No implementado aaaun!");
                case "back" -> exit = true;
            }
        }
    }
}
