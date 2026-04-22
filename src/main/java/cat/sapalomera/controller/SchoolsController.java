package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.view.SchoolsView;
import org.jline.terminal.Terminal;

public class SchoolsController {
    private final AppContext context;
    private final SchoolsView view;

    public SchoolsController(AppContext context, Terminal terminal) {
        this.context = context;
        this.view = new SchoolsView(terminal);
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showSubMenu();

            switch (option) {
                case "create" -> {
                    var school = view.showCreateSchoolForm();
                    context.schoolDao.save(school);
                }
                case "modify", "delete", "search", "list" -> System.out.println("No implementado aaaun!");
                // TODO: podriamos gestionar la busqueda con el submenu o con otra funcion xd
                case "back" -> exit = true;
            }
        }
    }
}
