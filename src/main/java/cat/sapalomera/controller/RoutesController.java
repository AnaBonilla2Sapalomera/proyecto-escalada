package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.models.Sector;
import cat.sapalomera.view.FormUtils;
import cat.sapalomera.view.RoutesView;
import org.jline.reader.LineReaderBuilder;
import org.jline.reader.UserInterruptException;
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
                    try {
                        var climbers = context.climberDao.findAll();
                        var route = view.showCreateRouteForm(sector, climbers);
                        // todo: hay que guardar también las secciones de la vía
                        context.routeDao.save(route);
                    } catch (UserInterruptException e) {
                        FormUtils.showMessage(terminal, "Formulario cancelado.");
                    }
                }
                case "modify", "delete" -> System.out.println("No implementado aaaun!");
                case "search" -> {
                    var reader = LineReaderBuilder.builder().terminal(terminal).build();
                    var query = FormUtils.askStringRequired(reader, "Introduce el término de búsqueda: ");
                    var routes = context.routeDao.search(query);
                    view.listRoutes(routes);
                }
                case "list" -> {
                    var routes = context.routeDao.findAll();
                    view.listRoutes(routes);
                }
                case "back" -> exit = true;
            }
        }
    }
}
