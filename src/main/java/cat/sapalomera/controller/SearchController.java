package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.view.*;

import java.time.LocalDate;

import java.util.List;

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

        // todo: solo mostrar resultados porque aun no hay menú específico para un
        // escalador
        var view = new ClimbersView(context.getTerminal());
        view.selectClimber(results).ifPresent(climber -> view.listClimbers(List.of(climber)));
    }

    private void searchSchools() {
        var query = view.getSearchQuery("Buscar escuela: ");
        if (query.isEmpty())
            return;

        var results = context.schoolDao.search(query.get());

        new SchoolsView(context.getTerminal()).selectSchool(results)
                .ifPresent(school -> new SectorsController(context, school).showSubMenu());
    }

    private void searchSectors() {
        var query = view.getSearchQuery("Buscar sector: ");
        if (query.isEmpty())
            return;

        var results = context.sectorDao.search(query.get());

        new SectorsView(context.getTerminal()).selectSector(results)
                .ifPresent(sector -> new RoutesController(context, sector).showSubMenu());
    }

    private void searchRoutes() {
        var query = view.getSearchQuery("Buscar vía: ");
        if (query.isEmpty())
            return;

        var results = context.routeDao.search(query.get());

        // todo: solo mostrar resultados porque aun no hay menú específico para una vía
        var view = new RoutesView(context.getTerminal());
        view.selectRoute(results).ifPresent(route -> view.listRoutes(List.of(route)));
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
        view.listRouteSearchResults(results);
    }

    // Caso extra 3
    private void searchRoutesByStatus() {
        var status = view.askRouteStatus();

        var results = context.routeDao.findAllByStatus(status);
        new RoutesView(context.getTerminal()).listRoutes(results);
    }

    // Caso extra 4
    private void searchSchoolsWithRestrictions() {
        var results = context.schoolDao.findAllWithActiveRestrictions();
        new SchoolsView(context.getTerminal()).listSchools(results);
    }

    // Caso extra 5
    private void searchSectorsByMinRoutes() {
        var minRoutes = view.askMinRoutes();
        var results = context.sectorDao.findWithMinAvailableRoutes(minRoutes);
        new SectorsView(context.getTerminal()).listSectors(results);
    }

    // Caso extra 7
    private void searchRecentlySuitable() {
        var since = LocalDate.now().minusDays(7);
        var results = context.routeDao.findRecentlySuitable(since);
        new RoutesView(context.getTerminal()).listRoutes(results);
    }
}
