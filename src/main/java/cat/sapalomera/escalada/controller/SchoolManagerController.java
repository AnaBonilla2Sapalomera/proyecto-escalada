package cat.sapalomera.escalada.controller;

import cat.sapalomera.escalada.config.AppContext;
import cat.sapalomera.escalada.model.entity.School;
import cat.sapalomera.escalada.view.RoutesView;
import cat.sapalomera.escalada.view.SchoolsView;
import org.jline.reader.UserInterruptException;

import java.util.List;

public class SchoolManagerController {
    private final AppContext context;
    private final SchoolsView view;
    private School school;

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
                case "show_data" -> view.listSchools(List.of(school));
                case "manage_sectors" -> new SectorsController(context, school).showSubMenu();
                case "show_future_routes" -> {
                    var routes = context.routeDao.findAllFutureRoutes();
                    new RoutesView(context.getTerminal()).listRoutes(routes);
                }
                case "search_longest_routes" -> {
                    var results = context.routeDao.findLongestOfSchool(school.getId());
                    view.listRouteLengthSearchResults(results);
                }
                case "modify" -> {
                    try {
                        school = view.showModifySchoolForm(school);
                        context.schoolDao.update(school);
                    } catch (UserInterruptException e) {
                        view.showFormCancelledMessage();
                    }
                }
                case "delete" -> {
                    var sectors = context.sectorDao.findAllBySchool(school.getId());
                    var routes = sectors.stream()
                            .flatMap(s -> context.routeDao.findAllBySector(s.getId()).stream())
                            .toList();

                    var hasDependencies = !sectors.isEmpty() || !routes.isEmpty();
                    if (hasDependencies) {
                        view.showDeletionImpact(sectors, routes);
                    }

                    if (!view.askDeleteConfirmation(hasDependencies)) {
                        break;
                    }

                    context.schoolDao.delete(school);
                    exit = true;
                }
                case "back" -> exit = true;
            }
        }
    }
}
