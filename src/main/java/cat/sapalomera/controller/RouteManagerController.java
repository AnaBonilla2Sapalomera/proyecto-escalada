package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.model.entity.Route;
import cat.sapalomera.util.FormUtils;
import cat.sapalomera.view.RoutesView;

public class RouteManagerController {
    private final AppContext context;
    private final RoutesView view;
    private final Route route;

    public RouteManagerController(AppContext context, Route route) {
        this.context = context;
        this.view = new RoutesView(context.getTerminal());
        this.route = route;
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showRouteSubMenu(route);

            switch (option) {
                case "modify" -> System.out.println("No implementado aaaun!");
                case "delete" -> {
                    var confirmation = FormUtils.askYesNo(context.getTerminal(),
                            "Estás seguro de querer eliminar esta vía?");
                    if (!confirmation) {
                        break;
                    }

                    context.routeDao.delete(route);
                    exit = true;
                }
                case "back" -> exit = true;
            }
        }
    }
}
