package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.view.*;
import org.jline.terminal.Terminal;

import java.util.List;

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

        // todo: solo mostrar resultados porque aun no hay menú específico para un escalador
        var view = new ClimbersView(terminal);
        view.selectClimber(results).ifPresent(climber -> view.listClimbers(List.of(climber)));
    }

    private void searchSchools() {
        var query = view.getSearchQuery("Buscar escuela: ");
        if (query.isEmpty()) return;

        var results = context.schoolDao.search(query.get());

        new SchoolsView(terminal).selectSchool(results)
                .ifPresent(school -> new SectorsController(context, terminal, school).showSubMenu());
    }

    private void searchSectors() {
        var query = view.getSearchQuery("Buscar sector: ");
        if (query.isEmpty()) return;

        var results = context.sectorDao.search(query.get());

        new SectorsView(terminal).selectSector(results)
                .ifPresent(sector -> new RoutesController(context, terminal, sector).showSubMenu());
    }

    private void searchRoutes() {
        var query = view.getSearchQuery("Buscar vía: ");
        if (query.isEmpty()) return;

        var results = context.routeDao.search(query.get());

        // todo: solo mostrar resultados porque aun no hay menú específico para una vía
        var view = new RoutesView(terminal);
        view.selectRoute(results).ifPresent(route -> view.listRoutes(List.of(route)));
    }
}
