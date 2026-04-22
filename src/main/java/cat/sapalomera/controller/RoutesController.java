package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.view.RoutesView;
import org.jline.terminal.Terminal;

public class RoutesController {
    private final RoutesView view;

    public RoutesController(AppContext context, Terminal terminal) {
        this.view = new RoutesView(terminal);
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showSubMenu();

            switch (option) {
                case "create", "modify", "delete", "search", "list" -> System.out.println("No implementado aaaun!");
                // TODO: podriamos gestionar la busqueda con el submenu o con otra funcion xd
                case "back" -> exit = true;
            }
        }
    }
}
