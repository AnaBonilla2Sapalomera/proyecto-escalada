package cat.sapalomera.controller;

import cat.sapalomera.view.MenuView;
import org.jdbi.v3.core.Jdbi;
import org.jline.terminal.Terminal;

public class MenuController {
    private final Jdbi jdbi;
    private final Terminal terminal;
    private final MenuView view;

    public MenuController(Jdbi jdbi, Terminal terminal) {
        this.jdbi = jdbi;
        this.terminal = terminal;
        this.view = new MenuView(terminal);
    }

    public void showMainMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showMainMenu();

            switch (option) {
                case "manage_schools": {
                    new MenuSchoolsController(jdbi, terminal).showSubMenu();
                    break;
                }
                case "manage_sectors": {
                    new MenuSectorsController(jdbi, terminal).showSubMenu();
                    break;
                }
                case "manage_routes": {
                    new MenuRoutesController(jdbi, terminal).showSubMenu();
                    break;
                }
                case "manage_climbers": {
                    new MenuClimbersController(jdbi, terminal).showSubMenu();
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
