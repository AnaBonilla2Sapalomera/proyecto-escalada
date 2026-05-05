package cat.sapalomera.controller;

import cat.sapalomera.AppContext;
import cat.sapalomera.view.ClimbersView;
import org.jline.terminal.Terminal;

public class ClimbersController {
    private final AppContext context;
    private final ClimbersView view;

    public ClimbersController(AppContext context, Terminal terminal) {
        this.context = context;
        this.view = new ClimbersView(terminal);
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
                case "modify", "delete", "search" -> System.out.println("No implementado aaaun!");
                case "list" -> {
                    var climbers = context.climberDao.findAll();
                    view.listClimbers(climbers);
                }
                case "back" -> exit = true;
            }
        }
    }
}
