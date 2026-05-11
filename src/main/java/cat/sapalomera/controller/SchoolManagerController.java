package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.model.entity.School;
import cat.sapalomera.model.enums.RouteStatus;
import cat.sapalomera.view.RoutesView;
import cat.sapalomera.view.SchoolsView;

import java.time.LocalDate;

public class SchoolManagerController {
    private final AppContext context;
    private final SchoolsView view;
    private final School school;

    public SchoolManagerController(AppContext context, School school) {
        this.context = context;
        this.view = new SchoolsView(context.getTerminal());
        this.school = school;
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showSchoolSubMenu(school);

            switch (option) {
                case "manage_sectors" -> new SectorsController(context, school).showSubMenu();
                case "show_future_routes" -> {
                    var sectors = context.sectorDao.findAllBySchool(school.getId());

                    // todo: moverlo al dao XD
                    var now = LocalDate.now();
                    var routes = sectors.stream()
                            .flatMap(sector -> context.routeDao.findAllBySector(sector.getId()).stream())
                            .filter(r -> r.getStatus() != RouteStatus.SUITABLE)
                            .filter(r -> r.getReopeningDate() != null && r.getReopeningDate().isAfter(now))
                            .toList();

                    new RoutesView(context.getTerminal()).listRoutes(routes);
                }
                case "modify" -> System.out.println("No implementado aaaun!");
                case "delete" -> {
                    var sectors = context.sectorDao.findAllBySchool(school.getId());
                    var routes = sectors.stream()
                            .flatMap(s -> context.routeDao.findAllBySector(s.getId()).stream())
                            .toList();
                    var hasRoute = !routes.isEmpty();
                    var hasSectors = !sectors.isEmpty();

                    if (!sectors.isEmpty() || !routes.isEmpty()) {
                        if (!sectors.isEmpty() && !routes.isEmpty()) view.showSectorRouteWarning(sectors, routes);
                        else if (!sectors.isEmpty()) view.showSectorWarning(sectors);
                        else view.showRouteWarning(routes);
                    }

                    if (!view.askDeleteConfirmation(!sectors.isEmpty())) {
                        break;
                    }

                    if (hasRoute) routes.forEach(context.routeDao::delete);
                    if (hasSectors) sectors.forEach(context.sectorDao::delete);

                    context.schoolDao.delete(school);

                    exit = true;
                }
                case "back" -> exit = true;
            }
        }
    }
}
