package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.model.entity.Sector;
import cat.sapalomera.util.FormUtils;
import cat.sapalomera.view.SectorsView;

public class SectorManagerController {
    private final AppContext context;
    private final SectorsView view;
    private final Sector sector;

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
                case "manage_routes" -> new RoutesController(context, sector).showSubMenu();
                case "modify" -> System.out.println("No implementado aaaun!");
                case "delete" -> {
                    var confirmation = FormUtils.askYesNo(context.getTerminal(),
                            "Estás seguro de querer eliminar este sector?"
                                    + " Se borrarán todas las vías asociadas.");
                    if (!confirmation) {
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
