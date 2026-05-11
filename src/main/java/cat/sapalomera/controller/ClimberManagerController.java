package cat.sapalomera.controller;

import cat.sapalomera.config.AppContext;
import cat.sapalomera.model.entity.Climber;
import cat.sapalomera.view.ClimbersView;
import org.jline.reader.UserInterruptException;

import java.util.List;

public class ClimberManagerController {
    private final AppContext context;
    private final ClimbersView view;
    private final Climber climber;

    public ClimberManagerController(AppContext context, Climber climber) {
        this.context = context;
        this.view = new ClimbersView(context.getTerminal());
        this.climber = climber;
    }

    public void showSubMenu() {
        var exit = false;
        while (!exit) {
            var option = view.showClimberSubMenu(climber);

            switch (option) {
                case "show_data" -> view.listClimbers(List.of(climber));
                case "modify" -> {
                    try {
                        var climberModified = view.showModifyClimberForm(climber);
                        context.climberDao.update(climberModified);
                    } catch (UserInterruptException e) {
                        view.showFormCancelledMessage();
                    }
                }
                case "delete" -> {
                    var routes = context.routeDao.findAllByCreator(climber.getId());
                    var hasRoutes = !routes.isEmpty();

                    if (hasRoutes) {
                        view.showRoutesWarning(routes);
                    }

                    var confirmation = view.askDeleteConfirmation(hasRoutes);
                    if (!confirmation) {
                        break;
                    }

                    routes.forEach(context.routeDao::delete);
                    context.climberDao.delete(climber);

                    exit = true;
                }
                case "back" -> exit = true;
            }
        }
    }
}
