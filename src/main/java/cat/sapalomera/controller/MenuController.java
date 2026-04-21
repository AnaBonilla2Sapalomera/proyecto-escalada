package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.view.MenuView;
import org.jdbi.v3.core.Jdbi;
import org.jline.terminal.Terminal;

public class MenuController {
    private final AppContext context;
    private final Terminal terminal;
    private final MenuView view;

    public MenuController(AppContext context, Terminal terminal) {
        this.context = context;
        this.terminal = terminal;
        this.view = new MenuView(terminal);
    }

    public void showMainMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showMainMenu();

            switch (option) {
                case "manage_schools": {
                    new MenuSchoolsController(context, terminal).showSubMenu();
                    break;
                }
                case "manage_sectors": {
                    new MenuSectorsController(context, terminal).showSubMenu();
                    break;
                }
                case "manage_routes": {
                    new MenuRoutesController(context, terminal).showSubMenu();
                    break;
                }
                case "manage_climbers": {
                    new MenuClimbersController(context, terminal).showSubMenu();
                    break;
                }

                case "exit": {
                    exit = true;
                    break;
                }
                default: {
                    throw new UnsupportedOperationException("No implementado: " + option);
                }
            }
        }
    }
}
