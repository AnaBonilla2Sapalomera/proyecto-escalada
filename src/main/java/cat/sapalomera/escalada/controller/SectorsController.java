package cat.sapalomera.escalada.controller;

import cat.sapalomera.escalada.config.AppContext;
import cat.sapalomera.escalada.model.entity.School;
import cat.sapalomera.escalada.view.SectorsView;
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
            var option = view.showSubMenu(school);

            switch (option) {
                case "create" -> {
                    try {
                        var sector = view.showCreateSectorForm(school.getId());
                        context.sectorDao.save(sector);
                    } catch (UserInterruptException e) {
                        view.showFormCancelledMessage();
                    }
                }
                case "select" -> {
                    var sectors = context.sectorDao.findAllBySchool(school.getId());
                    view.selectSector(sectors)
                            .ifPresent(sector -> new SectorManagerController(context, sector)
                                    .showSubMenu());
                }
                case "list" -> {
                    var sectors = context.sectorDao.findAllBySchool(school.getId());
                    view.listSectors(sectors);
                }
                case "back" -> exit = true;
            }
        }
    }
}
