package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.model.enums.RouteStatus;
import cat.sapalomera.model.entity.School;
import cat.sapalomera.util.FormUtils;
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
            var option = view.showSchoolSubMenu();

            switch (option) {
                case "manage_sectors" -> new SectorsController(context, school).showSubMenu();
                case "show_future_routes" -> {
                    var sectors = context.sectorDao.findAllBySchool(school);
                    sectors.forEach(sector -> {
                        var routes = context.routeDao.findAllBySector(sector)
                                .stream()
                                .filter(r -> r.getStatus() != RouteStatus.SUITABLE)
                                .filter(r -> {
                                    var reopeningDate = r.getReopeningDate();
                                    assert reopeningDate != null;
                                    return reopeningDate.isAfter(LocalDate.now());
                                })
                                .toList();

                        new RoutesView(context.getTerminal()).listRoutes(routes);
                    });
                }
                case "modify" -> System.out.println("No implementado aaaun!");
                case "delete" -> {
                    var confirmation = FormUtils.askYesNo(context.getTerminal(),
                            "Estás seguro de querer eliminar esta escuela?"
                                    + " Se eliminara todo lo relacionado con ella.");
                    if (!confirmation) {
                        break;
                    }

                    context.schoolDao.delete(school);
                    exit = true;
                }
                case "list" -> {
                    var schools = context.schoolDao.findAll();
                    view.listSchools(schools);
                }
                case "back" -> exit = true;
            }
        }
    }
}
