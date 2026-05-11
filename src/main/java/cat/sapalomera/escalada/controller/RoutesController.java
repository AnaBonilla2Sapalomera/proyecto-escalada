package cat.sapalomera.escalada.controller;

import cat.sapalomera.escalada.config.AppContext;
import cat.sapalomera.escalada.model.entity.Sector;
import cat.sapalomera.escalada.view.RoutesView;
import org.jline.reader.UserInterruptException;

public class RoutesController {
    private final AppContext context;
    private final RoutesView view;
    private final Sector sector;

    public RoutesController(AppContext context, Sector sector) {
        this.context = context;
        this.view = new RoutesView(context.getTerminal());
        this.sector = sector;
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showSubMenu(sector);

            switch (option) {
                case "create" -> {
                    try {
                        var climbers = context.climberDao.findAll();
                        if (climbers.isEmpty()) {
                            view.noClimbersRegisteredToSetCreator();
                            break;
                        }
                        var route = view.showCreateRouteForm(sector, climbers);

                        context.getJdbi().useTransaction(handle -> {
                            long routeId = context.routeDao.save(route);
                            for (var pitch : route.getRoutePitches()) {
                                pitch.setRouteId(routeId);
                                context.routePitchDao.save(pitch);
                            }
                        });

                    } catch (UserInterruptException e) {
                        view.showFormCancelledMessage();
                    }
                }
                case "select" -> {
                    var routes = context.routeDao.findAllBySector(sector.getId());
                    view.selectRoute(routes)
                            .ifPresent(route -> new RouteManagerController(context, route).showSubMenu());

                }
                case "list" -> {
                    var routes = context.routeDao.findAllBySector(sector.getId());
                    view.listRoutes(routes);
                }
                case "back" -> exit = true;
            }
        }
    }
}
