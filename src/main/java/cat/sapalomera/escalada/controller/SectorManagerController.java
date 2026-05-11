package cat.sapalomera.escalada.controller;

import cat.sapalomera.escalada.config.AppContext;
import cat.sapalomera.escalada.model.entity.Sector;
import cat.sapalomera.escalada.view.SectorsView;
import org.jline.reader.UserInterruptException;

import java.util.List;

public class SectorManagerController {
    private final AppContext context;
    private final SectorsView view;
    private Sector sector;

    public SectorManagerController(AppContext context, Sector sector) {
        this.context = context;
        this.view = new SectorsView(context.getTerminal());
        this.sector = sector;
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showSectorSubMenu(sector);

            switch (option) {
                case "show_data" -> view.listSectors(List.of(sector));
                case "manage_routes" -> new RoutesController(context, sector).showSubMenu();
                case "view_restrictions" -> {
                    var restrictions = context.restrictionDao.findAllBySector(sector.getId());
                    view.listRestrictions(restrictions);
                }
                case "add_restriction" -> {
                    try {
                        var restriction = view.showCreateRestrictionForm(sector);
                        context.restrictionDao.save(restriction);
                    } catch (UserInterruptException e) {
                        view.showFormCancelledMessage();
                    }
                }
                case "delete_restriction" -> {
                    var restrictions = context.restrictionDao.findAllBySector(sector.getId());
                    var restriction = view.selectRestriction(restrictions);
                    if (restriction.isPresent() && view.askDeleteRestrictionConfirmation()) {
                        context.restrictionDao.delete(restriction.get());
                    }
                }
                case "modify" -> {
                    try {
                        sector = view.showModifySectorForm(sector.getSchoolId(), sector);
                        context.sectorDao.update(sector);
                    } catch (UserInterruptException e) {
                        view.showFormCancelledMessage();
                    }
                }
                case "delete" -> {
                    var routes = context.routeDao.findAllBySector(sector.getId());
                    var hasRoutes = !routes.isEmpty();

                    if (hasRoutes) {
                        view.showDeletionImpact(routes);
                    }

                    if (!view.askDeleteConfirmation(hasRoutes)) {
                        break;
                    }

                    context.sectorDao.delete(sector);

                    exit = true;
                }
                case "back" -> exit = true;
            }
        }
    }
}
