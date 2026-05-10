package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.model.entity.Route;
import cat.sapalomera.model.entity.Sector;
import cat.sapalomera.view.RoutesView;
import org.jline.reader.UserInterruptException;

public class RouteManagerController {
    private final AppContext context;
    private final RoutesView view;
    private final Route route;
    private final Sector sector;

    public RouteManagerController(AppContext context, Route route, Sector sector) {
        this.context = context;
        this.view = new RoutesView(context.getTerminal());
        this.route = route;
        this.sector = sector;
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showRouteSubMenu(route);

            switch (option) {
                case "modify" -> {
                    try {
                        var climbers = context.climberDao.findAll();
                        if (climbers.isEmpty()) {
                            view.noClimbersRegisteredToSetCreator();
                            break;
                        }

                        var routeModified = view.showModifyRouteForm(sector, route, climbers);
//                        context.routeDao.update(routeModified);

//                        context.getJdbi().useTransaction(handle -> {
//                            long routeId = context.routeDao.save(route);
//                            for (var pitch : route.getRoutePitches()) {
//                                pitch.setRouteId(routeId);
//                                context.routePitchDao.save(pitch);
//                            }
//                        });

                    } catch (UserInterruptException e) {
                        view.showFormCancelledMessage();
                    }
                }
                case "delete" -> {
                    var confirmation = view.askDeleteConfirmation();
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
