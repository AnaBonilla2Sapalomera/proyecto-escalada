package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.view.ClimbersView;
import cat.sapalomera.util.FormUtils;
import org.jline.reader.UserInterruptException;

public class ClimbersController {
    private final AppContext context;
    private final ClimbersView view;

    public ClimbersController(AppContext context) {
        this.context = context;
        this.view = new ClimbersView(context.getTerminal());
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showSubMenu();

            switch (option) {
                case "create" -> {
                    try {
                        var climber = view.showCreateClimberForm();
                        context.climberDao.save(climber);
                    } catch (UserInterruptException e) {
                        FormUtils.showMessage(context.getTerminal(), "Formulario cancelado.");
                    }
                }
                case "modify", "delete" -> System.out.println("No implementado aaaun!");
                case "list" -> {
                    var climbers = context.climberDao.findAll();
                    view.listClimbers(climbers);
                }
                case "back" -> exit = true;
            }
        }
    }
}
