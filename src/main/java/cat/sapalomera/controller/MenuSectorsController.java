package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.view.MenuSectorsView;
import org.jline.terminal.Terminal;

public class MenuSectorsController {
    private final MenuSectorsView view;

    public MenuSectorsController(AppContext context, Terminal terminal) {
        this.view = new MenuSectorsView(terminal);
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
