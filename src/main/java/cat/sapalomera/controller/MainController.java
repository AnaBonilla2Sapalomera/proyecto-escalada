package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.view.MainView;
import org.jline.terminal.Terminal;

public class MainController {
    private final AppContext context;
    private final Terminal terminal;
    private final MainView view;

    public MainController(AppContext context, Terminal terminal) {
        this.context = context;
        this.terminal = terminal;
        this.view = new MainView(terminal);
    }

    public void showMainMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showMainMenu();

            switch (option) {
                case "manage_schools": {
                    new SchoolsController(context, terminal).showSubMenu();
                    break;
                }
                case "manage_sectors": {
                    new SectorsController(context, terminal).showSubMenu();
                    break;
                }
                case "manage_routes": {
                    new RoutesController(context, terminal).showSubMenu();
                    break;
                }
                case "manage_climbers": {
                    new ClimbersController(context, terminal).showSubMenu();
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
