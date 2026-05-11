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
                case "view_restrictions" -> {
                    var routeRestrictions = context.restrictionDao.findAllByRoute(route.getId());
                    var sectorRestrictions = context.restrictionDao.findAllBySector(route.getSectorId());

                    view.listRestrictions(routeRestrictions, sectorRestrictions);
                }
                case "add_restriction" -> {
                    try {
                        var restriction = view.showCreateRestrictionForm(route);
                        context.restrictionDao.save(restriction);

                    } catch (UserInterruptException e) {
                        view.showFormCancelledMessage();
                    }
                }
                case "delete_restriction" -> {
                    var restrictions = context.restrictionDao.findAllByRoute(route.getId());
                    var restriction = view.selectRestriction(restrictions);
                    if (restriction.isPresent() && view.askDeleteRestrictionConfirmation()) {
                        context.restrictionDao.delete(restriction.get());
                    }
                }
                case "modify" -> {
                    try {
                        var routeModified = view.showModifyRouteForm(sector, route);
                        context.routeDao.update(routeModified);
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
