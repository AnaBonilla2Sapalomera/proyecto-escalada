package cat.sapalomera.controller;

import cat.sapalomera.view.MenuClimbersView;
import org.jdbi.v3.core.Jdbi;
import org.jline.terminal.Terminal;

public class MenuClimbersController {
    private final MenuClimbersView view;

    public MenuClimbersController(Jdbi jdbi, Terminal terminal) {
        this.view = new MenuClimbersView(terminal);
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
