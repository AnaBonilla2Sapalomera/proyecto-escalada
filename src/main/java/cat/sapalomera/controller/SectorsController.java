package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.models.School;
import cat.sapalomera.view.FormUtils;
import cat.sapalomera.view.SectorsView;
import org.jline.reader.UserInterruptException;
import org.jline.terminal.Terminal;

public class SectorsController {
    private final AppContext context;
    private final Terminal terminal;
    private final SectorsView view;
    private final School school;

    public SectorsController(AppContext context, Terminal terminal, School school) {
        this.context = context;
        this.terminal = terminal;
        this.view = new SectorsView(terminal);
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
                        FormUtils.showMessage("Formulario cancelado.");
                    }
                }
                case "manage_routes" -> {
                    var sectors = context.sectorDao.findAllBySchool(school);
                    var sector = view.selectSector(sectors);
                    sector.ifPresentOrElse(
                            s -> new RoutesController(context, terminal, s).showSubMenu(),
                            () -> FormUtils.showMessage("No se han encontrado sectores.")
                    );
                }
                case "modify", "delete", "search" -> System.out.println("No implementado aaaun!");
                case "list" -> {
                    var sectors = context.sectorDao.findAll();
                    view.listSectors(sectors);
                }
                case "back" -> exit = true;
            }
        }
    }
}
