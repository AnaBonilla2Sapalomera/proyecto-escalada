package cat.sapalomera.escalada.controller;

import cat.sapalomera.escalada.config.AppContext;
import cat.sapalomera.escalada.view.MainView;

public class MainController {
    private final AppContext context;
    private final MainView view;

    public MainController(AppContext context) {
        this.context = context;
        this.view = new MainView(context.getTerminal());
    }

    public void showMainMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showMainMenu();

            switch (option) {
                case "manage_schools" -> new SchoolsController(context).showSubMenu();
                case "manage_climbers" -> new ClimbersController(context).showSubMenu();
                case "search_menu" -> new SearchController(context).showSearchMenu();
                case "exit" -> exit = true;
            }
        }
    }
}
