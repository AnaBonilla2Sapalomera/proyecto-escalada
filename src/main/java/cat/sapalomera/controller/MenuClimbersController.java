package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.view.MenuClimbersView;
import org.jline.terminal.Terminal;

public class MenuClimbersController {
    private final AppContext context;
    private final MenuClimbersView view;

    public MenuClimbersController(AppContext context, Terminal terminal) {
        this.context = context;
        this.view = new MenuClimbersView(terminal);
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showSubMenu();

            switch (option) {
                case "create" -> {
                    var climber = view.showCreateClimberForm();
                    context.climberDao.save(climber);
                }
                case  "modify", "delete", "list" -> System.out.println("No implementado aaaun!");
                // TODO: podriamos gestionar la busqueda con el submenu o con otra funcion xd
                case "back" -> exit = true;
            }
        }
    }
}
