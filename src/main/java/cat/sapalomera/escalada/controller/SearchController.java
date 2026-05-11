package cat.sapalomera.escalada.controller;

import cat.sapalomera.escalada.config.AppContext;
import cat.sapalomera.escalada.model.entity.Route;
import cat.sapalomera.escalada.view.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class SearchController {
    private final AppContext context;
    private final SearchView view;

    public SearchController(AppContext context) {
        this.context = context;
        this.view = new SearchView(context.getTerminal());
    }

    public void showSearchMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showSearchMenu();

            switch (option) {
                case "search_climbers" -> searchClimbers();
                case "search_schools" -> searchSchools();
                case "search_sectors" -> searchSectors();
                case "search_routes" -> searchRoutes();
                case "search_routes_by_difficulty" -> searchRoutesByDifficulty();
                case "search_routes_by_status" -> searchRoutesByStatus();
                case "search_schools_with_restrictions" -> searchSchoolsWithRestrictions();
                case "search_sectors_by_min_routes" -> searchSectorsByMinRoutes();
                case "search_recently_suitable" -> searchRecentlySuitable();
                case "back" -> exit = true;
            }
        }
    }

    private void searchClimbers() {
        var query = view.getSearchQuery("Buscar escalador: ");
        if (query.isEmpty())
            return;

        var results = context.climberDao.search(query.get());

        new ClimbersView(context.getTerminal())
                .selectClimber(results)
                .ifPresent(climber -> new ClimberManagerController(context, climber).showSubMenu());
    }

    private void searchSchools() {
        var query = view.getSearchQuery("Buscar escuela: ");
        if (query.isEmpty())
            return;

        var results = context.schoolDao.search(query.get());

        new SchoolsView(context.getTerminal())
                .selectSchool(results)
                .ifPresent(school -> new SchoolManagerController(context, school).showSubMenu());
    }

    private void searchSectors() {
        var query = view.getSearchQuery("Buscar sector: ");
        if (query.isEmpty())
            return;

        var results = context.sectorDao.search(query.get());

        new SectorsView(context.getTerminal())
                .selectSector(results)
                .ifPresent(sector -> new SectorManagerController(context, sector).showSubMenu());
    }

    private void searchRoutes() {
        var query = view.getSearchQuery("Buscar vía: ");
        if (query.isEmpty())
            return;

        var results = context.routeDao.search(query.get());

        new RoutesView(context.getTerminal())
                .selectRoute(results)
                .ifPresent(route -> new RouteManagerController(context, route).showSubMenu());
    }

    // Caso extra 2
    private void searchRoutesByDifficulty() {
        var min = view.askMinDifficulty();
        var max = view.askMaxDifficulty();

        while (min > max) {
            view.showInvalidMinMaxDifficulty();
            min = view.askMinDifficulty();
            max = view.askMaxDifficulty();
        }

        var results = context.routeDao.findByDifficultyRange(min, max);

        view.selectRoute(results, r -> "%s (%s)".formatted(r.getName(), r.getDifficulty()))
                .ifPresent(route -> new RouteManagerController(context, route).showSubMenu());
    }

    // Caso extra 3
    private void searchRoutesByStatus() {
        var status = view.askRouteStatus();

        var results = context.routeDao.findAllByStatus(status);

        view.selectRoute(results, Route::getName)
                .ifPresent(route -> new RouteManagerController(context, route).showSubMenu());
    }

    // Caso extra 4
    private void searchSchoolsWithRestrictions() {
        var results = context.schoolDao.findAllWithActiveRestrictions();
        view.listSchoolRestrictions(results);
    }

    // Caso extra 5
    private void searchSectorsByMinRoutes() {
        var minRoutes = view.askMinRoutes();
        var results = context.sectorDao.findWithMinAvailableRoutes(minRoutes);
        new SectorsView(context.getTerminal()).listSectors(results);
    }

    // Caso extra 7
    private void searchRecentlySuitable() {
        var today = LocalDate.now();

        var since = today.minusDays(7);
        var results = context.routeDao.findRecentlySuitable(since);

        view.selectRoute(results, r -> {
                    assert r.getReopeningDate() != null;
                    return "%s (hace %d días)".formatted(
                            r.getName(),
                            ChronoUnit.DAYS.between(r.getReopeningDate(), today)
                    );
                })
                .ifPresent(route -> new RouteManagerController(context, route).showSubMenu());
    }
}
