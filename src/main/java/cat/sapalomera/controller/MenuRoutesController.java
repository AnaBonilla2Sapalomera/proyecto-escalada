package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.view.MenuRoutesView;
import org.jline.terminal.Terminal;

public class MenuRoutesController {
    private final MenuRoutesView view;

    public MenuRoutesController(AppContext context, Terminal terminal) {
        this.view = new MenuRoutesView(terminal);
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showSubMenu();

            switch (option) {
                case "create", "modify", "delete", "list" -> System.out.println("No implementado aaaun!");
                // TODO: podriamos gestionar la busqueda con el submenu o con otra funcion xd
                case "back" -> exit = true;
            }
        }
    }
}
