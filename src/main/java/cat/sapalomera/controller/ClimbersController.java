package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.util.FormUtils;
import cat.sapalomera.view.ClimbersView;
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
                case "select" -> {
                    var climbers = context.climberDao.findAll();
                    view.selectClimber(climbers)
                            .ifPresent(
                                    climber -> new ClimberManagerController(context, climber).showSubMenu());
                }
                case "list" -> {
                    var climbers = context.climberDao.findAll();
                    view.listClimbers(climbers);
                }
                case "back" -> exit = true;
            }
        }
    }
}
