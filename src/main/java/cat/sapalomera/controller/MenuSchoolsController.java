package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.view.MenuSchoolsView;
import org.jline.terminal.Terminal;

public class MenuSchoolsController {
    private final MenuSchoolsView view;

    public MenuSchoolsController(AppContext context, Terminal terminal) {
        this.view = new MenuSchoolsView(terminal);
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showSubMenu();

            switch (option) {
                case "create" -> {
                    var school = view.showCreateSchoolForm();
                    System.out.println(school);
                }
                case "modify", "delete", "list" -> System.out.println("No implementado aaaun!");
                // TODO: podriamos gestionar la busqueda con el submenu o con otra funcion xd
                case "back" -> exit = true;
            }
        }
    }
}
