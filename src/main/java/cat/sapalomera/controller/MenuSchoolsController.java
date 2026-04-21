package cat.sapalomera.controller;

import cat.sapalomera.view.MenuSchoolsView;
import org.jdbi.v3.core.Jdbi;
import org.jline.terminal.Terminal;

public class MenuSchoolsController {
    private final MenuSchoolsView view;

    public MenuSchoolsController(Jdbi jdbi, Terminal terminal) {
        this.view = new MenuSchoolsView(terminal);
    }

    public void showSubMenu() {
        var option = view.showSubMenu();

        switch (option) {
            case "create" -> {
                var school = view.showCreateSchoolForm();
                System.out.println(school);
            }
            case "modify", "delete", "list" -> {
                System.out.println("No implementado aaaun!");
                return;
            }
            // TODO: podriamos gestionar la busqueda con el submenu o con otra funcion xd
            case "back" -> {
                return;
            }
        }

        System.out.println("todo");
    }
}
