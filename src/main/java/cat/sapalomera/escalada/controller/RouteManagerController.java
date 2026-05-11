package cat.sapalomera.escalada.controller;

import cat.sapalomera.escalada.config.AppContext;
import cat.sapalomera.escalada.model.entity.Route;
import cat.sapalomera.escalada.view.RoutesView;
import org.jline.reader.UserInterruptException;

import java.util.List;

public class RouteManagerController {
    private final AppContext context;
    private final RoutesView view;
    private Route route;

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
                case "show_data" -> view.listRoutes(List.of(route));
                case "show_pitches" -> {
                    var pitches = context.routePitchDao.findAllByRoute(route.getId());
                    view.listPitches(pitches);
                }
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
                        route = view.showModifyRouteForm(route, route.getSectorId());
                        context.routeDao.update(route);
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
