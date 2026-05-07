package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.model.entity.School;
import cat.sapalomera.util.FormUtils;
import cat.sapalomera.view.SectorsView;
import org.jline.reader.UserInterruptException;

public class SectorsController {
    private final AppContext context;
    private final SectorsView view;
    private final School school;

    public SectorsController(AppContext context, School school) {
        this.context = context;
        this.view = new SectorsView(context.getTerminal());
        this.school = school;
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showSubMenu(school.getName());

            switch (option) {
                case "create" -> {
                    try {
                        var sector = view.showCreateSectorForm(school.getId());
                        context.sectorDao.save(sector);
                    } catch (UserInterruptException e) {
                        FormUtils.showMessage(context.getTerminal(), "Formulario cancelado.");
                    }
                }
                case "manage_routes" -> {
                    var sectors = context.sectorDao.findAllBySchool(school);
                    view.selectSector(sectors)
                            .ifPresent(sector -> new RoutesController(context, sector).showSubMenu());
                }
                case "modify", "delete" -> System.out.println("No implementado aaaun!");
                case "list" -> {
                    var sectors = context.sectorDao.findAllBySchool(school);
                    view.listSectors(sectors);
                }
                case "back" -> exit = true;
            }
        }
    }
}
