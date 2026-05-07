package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.view.*;
import org.jline.terminal.Terminal;

public class SearchController {
    private final AppContext context;
    private final Terminal terminal;
    private final SearchView view;

    public SearchController(AppContext context, Terminal terminal) {
        this.context = context;
        this.terminal = terminal;
        this.view = new SearchView(terminal);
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
                case "back" -> exit = true;
            }
        }
    }

    private void searchClimbers() {
        var query = view.getSearchQuery("Buscar escalador: ");
        if (query.isEmpty()) return;

        var results = context.climberDao.search(query.get());
        new ClimbersView(terminal).listClimbers(results);
    }

    private void searchSchools() {
        var query = view.getSearchQuery("Buscar escuela: ");
        if (query.isEmpty()) return;

        var results = context.schoolDao.search(query.get());
        new SchoolsView(terminal).listSchools(results);
    }

    private void searchSectors() {
        var query = view.getSearchQuery("Buscar sector: ");
        if (query.isEmpty()) return;

        var results = context.sectorDao.search(query.get());
        new SectorsView(terminal).listSectors(results);
    }

    private void searchRoutes() {
        var query = view.getSearchQuery("Buscar vía: ");
        if (query.isEmpty()) return;

        var results = context.routeDao.search(query.get());
        new RoutesView(terminal).listRoutes(results);
    }
}
