package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.model.entity.Route;
import cat.sapalomera.view.RoutesView;
import org.jline.reader.UserInterruptException;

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
                case "view_restrictions" -> {
                    var routeRestrictions = context.restrictionDao.findAllByRoute(route);
                    var sectorId = route.getSectorId();

                    var sector = context.sectorDao.findById(sectorId).orElseThrow();
                    var sectorRestrictions = context.restrictionDao.findAllBySector(sector);
                    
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
                    var restrictions = context.restrictionDao.findAllByRoute(route);
                    var restriction = view.selectRestriction(restrictions);
                    if (restriction.isPresent() && view.askDeleteRestrictionConfirmation()) {
                        context.restrictionDao.delete(restriction.get());
                    }
                }
                case "modify" -> System.out.println("No implementado aaaun!");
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
